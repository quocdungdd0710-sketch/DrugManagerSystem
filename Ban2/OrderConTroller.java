package Ban2;

import java.util.UUID;

/**
 *  This is a class implement on called OrderController . This class contain 2 attributes :  warehouse , payment
 */
public class OrderConTroller {
	// ── Singleton Instance ────────────────────────────────────────────── //
    private static OrderConTroller instance;

    // ── Các thành phần phụ thuộc (Dependencies) ───────────────────────── //
    private final BuyMedicineView view;
	private Warehouse warehouse; 
	// ── Trạng thái phiên làm việc (State) ──────────────────────────────── //
    private Customer customer;
    private Order orderNow;
    private IPaymentStrategy payment;
    /**
   	 * There are constructor used for initialize an OrderConTroller . This method consist of 2 parameters : warehouse , payment
   	 * @param warehouse  : the quantity of the medicine
   	 * @param  payment : the price of the medicine
   	 */
    public OrderConTroller(BuyMedicineView view, Warehouse warehouse) {
		super();
		this.view = view;
		this.warehouse = warehouse;
	}
    /**
     * Hàm toàn cục cấp phát Single Instance (Đảm bảo an toàn dữ liệu)
     */
    public static OrderConTroller getInstance(BuyMedicineView view, Warehouse warehouse) {
        if (instance == null) {
            instance = new OrderConTroller( view,  warehouse);
        }
        return instance;
    }

    public void setThanhToanStrategy(IPaymentStrategy strategy) {
        this.payment = strategy;
    }
    
	
	/**
     * Receive raw customer and order information from View, establish a link between the customer and the order, and trigger invoice creation on the system.
     * @param kh
     * @param dh
     * @return
     */
    public Order createNewDH(Customer kh, Order dh) {
        dh.calculateTotalAmount();
        System.out.println("Đã tạo đơn hàng mới cho khách hàng.");
        return dh;
    }
    /**
     * LUỒNG KÍCH HOẠT: Đăng ký các cổng hành động Runnable với View
     * và đổ dữ liệu kho thuốc lên màn hình lần đầu tiên.
     */
    public void init(Customer customer) {
        this.customer = customer;

        // Ép View bắt sự kiện nhưng giao trách nhiệm thực thi lại cho hàm của Controller
        view.onAddToCart(this::handleAddToCart);
        view.onConfirmOrder(this::handleConfirmOrder);

        // Khởi tạo giỏ hàng trống đầu tiên và hiển thị bảng thuốc
        createNewOrder();
        view.showMedicineList(warehouse.getMedicineList());
        view.show();
    }
    /**
     * LUỒNG NGHIỆP VỤ 1: Khởi tạo một mã hóa đơn độc nhất (8 ký tự ngẫu nhiên)
     */
    public void createNewOrder() {
        String orderId = "DH-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        orderNow = new Order(orderId);
        view.showNewOrder();
    }
    /**
     * LUỒNG NGHIỆP VỤ 2: Tiếp nhận yêu cầu chọn Thuốc bỏ vào Giỏ hàng tạm thời.
     * Áp dụng kỹ thuật kiểm tra phòng thủ nhiều lớp trước khi nạp dữ liệu.
     */
    private void handleAddToCart() {
        // 1. Trích xuất mã thuốc nhân viên click chọn trên JTable
        String medicineId = view.getSelectedMedicineId();
        if (medicineId == null) {
            view.showError("Hệ thống: Vui lòng chọn một dòng thuốc trên bảng dữ liệu.");
            return;
        }
     // 2. Trích xuất số lượng mua trong ô văn bản đầu vào
        int quantity = view.getSelectedQuantity();
        if (quantity <= 0) {
            view.showError("Hệ thống: Số lượng thuốc chọn mua không hợp lệ (Phải > 0).");
            return;
        }

        // 3. Gọi Model Kho kiểm tra xem năng lực kho còn đủ đáp ứng không
        if (!inventoryCheck(medicineId, quantity)) {
            view.showError("Hệ thống: Số lượng trong kho không đủ đáp ứng yêu cầu.");
            return;
        }

        // 4. Nếu vượt qua các màng lọc, tiến hành nạp thuốc vào giỏ hàng
        warehouse.findById(medicineId).ifPresent(medicine -> {
            try {
                // Tạo một dòng chi tiết hóa đơn (Tự động bọc tính đóng gói tài chính)
                OrderDetails chiTiet = new OrderDetails(medicine, quantity);
                
                // Đẩy vào giỏ hàng tổng
                orderNow.addOrderDetail(chiTiet);
                
                // CẬP NHẬT GIAO DIỆN: Đổ hóa đơn dạng chuỗi đẹp mắt sang ô TextArea bên phải
                view.showOrderDetails(orderNow);
                
                lblStatusUpdate("Đã thêm " + quantity + " đơn vị thuốc " + medicine.getMedicineName() + " vào giỏ hàng.");
            } catch (IllegalArgumentException e) {
                view.showError(e.getMessage());
            }
        });
    }
    /**
     * LUỒNG NGHIỆP VỤ 3: Thực hiện chốt sổ hóa đơn, kích hoạt thanh toán linh hoạt 
     * theo chiến lược (Strategy Pattern) và chính thức trừ kho vật lý hàng loạt.
     */
    private void handleConfirmOrder() {
        // 1. Kiểm tra phòng thủ giỏ hàng trống
        if (orderNow.getOrderDetails().isEmpty()) {
            view.showError("Hệ thống: Giỏ hàng đang trống. Không có sản phẩm để thanh toán.");
            return;
        }

        // 2. Đọc cấu hình nút chọn phương thức thanh toán trên giao diện View
        String method = view.getSelectedPaymentMethod();
        
        // ĐA HÌNH KHỞI TẠO CHIẾN LƯỢC: 
        payment = "Online".equals(method) ? new PayOnline() : new CashPayment();

        // 3. Kích hoạt thuật toán xử lý tiền tệ của Chiến Lược đó
        boolean paidSuccess = payment.processPayment(orderNow);
        if (!paidSuccess) {
            view.showError("Hệ thống: Cổng thanh toán báo lỗi. Giao dịch bị từ chối.");
            return;
        }

        try {
            // 4. Giao dịch tiền thành công -> Bắt đầu ép các thực thể Thuoc trừ số lượng tồn kho vật lý
            // Đồng thời tự sinh các phiếu nhật ký kho loại "XUAT" cho từng thuốc
            for (OrderDetails ct : orderNow.getOrderDetails()) {
                // Gọi tổng kho đứng ra điều phối xuất và sinh Log chốt sổ vĩnh viễn
                warehouse.removeMedicine(ct.getMedicine(), ct.getQuantity());
            }

            // 5. Nạp hóa đơn này vào hồ sơ Khách hàng để tiến hành tích lũy điểm thưởng CRM
            customer.purchaseMedicine(orderNow);

            // 6. Thông báo thành công và in biên lai
            view.showSuccess("THANH TOÁN THÀNH CÔNG!\nĐơn hàng " + orderNow.getOrderId() + " đã được chốt sổ.");
            
            // 7. RESET TOÀN CỤC HỆ THỐNG: Mở một đơn hàng mới, cập nhật lại số liệu tồn kho mới lên JTable
            createNewOrder();
            view.showMedicineList(warehouse.getMedicineList());
            
        } catch (Exception e) {
            view.showError("Lỗi hệ thống phát sinh khi trừ kho: " + e.getMessage());
        }
    }

    /**
     * LUỒNG NGHIỆP VỤ BỔ TRỢ: Gọi sang Model tổng kho để check dung lượng
     */
    public boolean inventoryCheck(String medicineId, int quantity) {
        return warehouse.checkStock(medicineId, quantity); // Đồng bộ gọi sang hàm checkStock của Kho
    }

    private void lblStatusUpdate(String msg) {
        // Phương thức bổ trợ ghi log trạng thái ứng dụng nếu cần
        System.out.println("LOG CONTROLLER: " + msg);
    }

    public Order getOrderNow() { return orderNow; }
}
