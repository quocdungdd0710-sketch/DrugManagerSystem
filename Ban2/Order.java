package Ban2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║                     LỚP DONHANG (ORDER / INVOICE MODEL)              ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 * - MÔ TẢ: Đầu mối quản lý giỏ hàng tổng thể khi người dùng chọn mua 
 * nhiều loại thuốc cùng một lúc trên giao diện ứng dụng.
 * - NGƯỜI THỰC THI ĐIỀU HƯỚNG: Khách hàng (Tự mua), Nhân viên (Bán tại quầy).
 */
public class Order {
	public String orderId;
	public LocalDate releaseDate;
	public double totalAmount;
	public String status;
	public List<OrderDetails> orderDetails = new ArrayList<>();

	/**
	 * There are constructor used for initialize an Order . This method consist of 4
	 * parameters : orderId , createDate , totalAmount , status
	 * 
	 * @param orderId     : the id of the order
	 * @param createDate  : the order creation date
	 * @param totalAmount : total amount of the order
	 * @param status      : the order status
	 */
	public Order(String orderId) {
        if (orderId == null || orderId.isBlank())
            throw new IllegalArgumentException("LỖI: Mã đơn hàng không được trống.");
        this.orderId = orderId;
        this.releaseDate = LocalDate.now();
        this.totalAmount = totalAmount;
    }

	/**
	 * Iterate through the entire list of orderDetails Sum up the amounts of each
	 * item to calculate the final total of the invoice Update the totalAmount
	 * property.
	 * 
	 * @return
	 */
	public double calculateTotalAmount() {
		double total = 0;
		for (OrderDetails detail : orderDetails) {
			total += detail.calculateAmount();
		}

		this.totalAmount = total;
		return this.totalAmount;
	}

	/**
	 * Change the order status
	 * 
	 * @param status
	 */
	public void updateStatus(String status) {
		this.status = status;
	}
	/**
    * LUỒNG NGHIỆP VỤ 2: Trả về danh sách ở dạng unmodifiableList (Chỉ đọc).
    * Ngăn chặn hoàn toàn việc tầng UI tự ý can thiệp phá vỡ tính đóng gói của giỏ hàng.
    */
   public List<OrderDetails> getOrderDetails() {
       return Collections.unmodifiableList(orderDetails);
   }
   /**
    * LUỒNG NGHIỆP VỤ 3: Kích hoạt chốt đơn hàng loạt. Duyệt giỏ hàng và ép 
    * các thực thể Thuoc tự động khấu trừ kho vật lý đồng bộ.
    */
   public void checkout() {
       if (orderDetails.isEmpty()) {
           throw new IllegalStateException("LỖI: Không thể thanh toán hóa đơn trống.");
       }
       for (OrderDetails detail : orderDetails) {
           // Ra lệnh trừ kho trực tiếp trên từng thực thể thuốc trong giỏ
           detail.getMedicine().reduceQuantity(detail.getQuantity());
       }
   }

	/**
     * Thêm một dòng chi tiết vào đơn hàng và cộng dồn tổng tiền.
     */
    public void addOrderDetail(OrderDetails detail) {
        if (detail == null)
            throw new IllegalArgumentException("LỖI: Chi tiết dòng sản phẩm không được null.");
        orderDetails.add(detail);
        totalAmount += detail.getAmount();
    }
    /**
     * Nghiệp vụ thanh toán linh hoạt bằng cách truyền Chiến lược (Strategy) từ bên ngoài vào.
     * @param phuongThuc Giao diện chiến lược muốn sử dụng (TienMat hoặc Online)
     */
    public void executePayment(IPaymentStrategy phuongThuc) {
        // 1. Chạy thuật toán thanh toán của chiến lược đó
        boolean ketQua = phuongThuc.processPayment(this);
        
        if (ketQua) {
            // 2. Nếu thanh toán thành công thì tự động kích hoạt trừ kho hệ thống luôn!
            this.checkout();
            this.updateStatus("Paid");
        } else {
            throw new IllegalStateException("LỖI: Giao dịch thanh toán thất bại.");
        }
    }

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public LocalDate getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(LocalDate releaseDate) {
		this.releaseDate = releaseDate;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setOrderDetails(List<OrderDetails> orderDetails) {
		this.orderDetails = orderDetails;
	}
    
}
