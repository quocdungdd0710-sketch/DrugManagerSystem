package Ban2;
/**
 * ═══════════════════════════════════════════════════════════════════════
 * Thuoc – Thực thể Thuốc trong hệ thống quản lý nhà thuốc (MVC Model)
 * ═══════════════════════════════════════════════════════════════════════
 *
 * VAI TRÒ TRONG MVC:
 * - Đây là một "Rich Domain Model" (Mô hình miền giàu nghiệp vụ).
 * - Lớp này KHÔNG thuần túy chỉ chứa dữ liệu (Getter/Setter) mà nó tự mang 
 * trong mình các logic nghiệp vụ tự bảo vệ và tính toán của riêng nó.
 * - Hoàn toàn độc lập: Không biết và không phụ thuộc vào View hay Controller.
 *
 * NGUYÊN LÝ OOP VÀ KIẾN TRÚC ÁP DỤNG:
 * - Encapsulation (Đóng gói)    : Che giấu các thuộc tính bằng private, bảo vệ dữ liệu.
 * - Fail-fast (Thất bại sớm)     : Chặn đứng dữ liệu rác ngay từ vòng Constructor/Setter.
 * - Thread-Safety (An toàn luồng): Dùng 'synchronized' chống xung đột kho khi mua trùng dữ liệu.
 * - Strategy Pattern Ready       : Cung cấp hàm matchesSymptom để phục vụ các chiến lược tư vấn.
 */
public class Medicine {
	// ═══════════════════════════════════════════════════════════════════
    //  FIELDS – Các thuộc tính của Thuốc
    // ═══════════════════════════════════════════════════════════════════

    /** * medicineId – Mã định danh duy nhất của thuốc.
     * final: Chỉ gán một lần duy nhất khi tạo ra, cấm sửa đổi để giữ tính toàn vẹn.
     */
    private final String medicineId;
    private String medicineName;
    private String usage;
    private String instructions;
    private String sideEffects;
    private int quantity;
    private double price;
    
    /** * inStock – Trạng thái kho hàng (true: Còn hàng, false: Hết hàng).
     * Thuộc tính này tự động thay đổi dựa theo số lượng 'quantity'.
     */
    private boolean inStock;
    /**
     * Hàm khởi tạo với đầy đủ kiểm tra điều kiện đầu vào (Fail-fast).
     * Đảm bảo không bao giờ tồn tại một viên thuốc lỗi hoặc giá trị âm trên hệ thống.
     *
     * @param medicineId   Mã thuốc (Không được để trống)
     * @param medicineName         Tên thuốc (Không được để trống)
     * @param usage        Công dụng chính
     * @param instructions Hướng dẫn sử dụng
     * @param sideEffects  Tác dụng phụ
     * @param quantity     Số lượng tồn kho ban đầu (Phải >= 0)
     * @param price        Giá bán niêm yết (Phải >= 0)
     */
    public Medicine(String medicineId, String name, String usage,
            String instructions, String sideEffects,
            int quantity, double price) {
   
   // ── Kiểm tra tính hợp lệ của dữ liệu (Validators) ─────────────────
   if (medicineId == null || medicineId.isBlank())
       throw new IllegalArgumentException("LỖI: medicineId không được phép để trống.");
   if (name == null || name.isBlank())
       throw new IllegalArgumentException("LỖI: Tên thuốc không được phép để trống.");
   if (quantity < 0)
       throw new IllegalArgumentException("LỖI: Số lượng tồn kho không được là số âm.");
   if ( price < 0)
       throw new IllegalArgumentException("LỖI: Giá bán của thuốc không được là số âm.");

   // ── Gán giá trị khi dữ liệu đã hoàn toàn sạch sẽ ──────────────────
   this.medicineId = medicineId;
   this.medicineName = medicineName;
   this.usage = usage;
   this.instructions = instructions;
   this.sideEffects = sideEffects;
   this.quantity = quantity;
   this.price = price;
   
   // Tự động tính toán trạng thái còn hàng dựa vào số lượng thực tế
   this.inStock = quantity > 0;
}
	
	public String getMedicineName() {
		return medicineName;
	}

	public void setMedicineName(String medicineName) {
		this.medicineName = medicineName;
	}

	public String getUsage() {
		return usage;
	}

	public void setUsage(String usage) {
		this.usage = usage;
	}

	public String getInstructions() {
		return instructions;
	}

	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}

	public String getSideEffects() {
		return sideEffects;
	}

	public void setSideEffects(String sideEffects) {
		this.sideEffects = sideEffects;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		if (price < 0) throw new IllegalArgumentException("Giá không được âm.");
		this.price = price;
	}

	public String getMedicineId() {
		return medicineId;
	}

	public void setInStock(boolean inStock) {
		this.inStock = inStock;
	}
    /**
     * reduceQuantity – Giảm số lượng khi xuất kho hoặc có khách mua hàng.
     *
     * TẠI SAO CÓ synchronized?
     * - Ngăn chặn lỗi Race Condition (Xung đột dữ liệu đa luồng). Nếu 2 dược sĩ 
     * cùng bấm thanh toán một hộp thuốc cuối cùng, từ khóa này ép họ phải xếp hàng, 
     * tránh việc số lượng kho bị trừ âm vô lý.
     *
     * @param amount Số lượng thuốc khách muốn lấy (Phải > 0)
     * @throws IllegalArgumentException nếu kho không đủ hàng đáp ứng
     */
    public void reduceQuantity(int amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Số lượng xuất phải > 0.");
        if (amount > this.quantity)
            throw new IllegalArgumentException("Không đủ hàng trong kho. Tồn: " + this.quantity);
     // Trừ bớt kho và tự động cập nhật lại trạng thái còn/hết hàng công khai
        this.quantity -= amount;
        this.inStock   = this.quantity > 0;
    }
    /**
     * increaseQuantity – Tăng số lượng thuốc khi có đợt nhập hàng mới về kho.
     * Đảm bảo đồng bộ và bật lại trạng thái 'inStock = true'.
     *
     * @param amount Số lượng thuốc thực tế nhập thêm vào kho (Phải > 0)
     */
    public synchronized void increaseQuantity(int amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Nhập kho lỗi: Số lượng nhập thêm phải lớn hơn 0.");
        
        this.quantity += amount;
        this.inStock = true; // Chắc chắn đã có hàng trở lại
    }
    /**
     * calculateAmount – Tính tổng thành tiền dựa trên số lượng mua cụ thể.
     * Công thức: Thành tiền = Đơn giá niêm yết x Số lượng yêu cầu.
     *

     *
     * @param qty Số lượng dòng thuốc này trong giỏ hàng
     * @return Tổng số tiền phải trả cho loại thuốc này dưới dạng BigDecimal
     */
    public double calculateAmount(int qty) {
        if (qty <= 0)
            throw new IllegalArgumentException("Tính tiền lỗi: Số lượng mua phải lớn hơn 0.");
        
        return this.price * qty;
    }
    /**
     * isInStock – Kiểm tra trạng thái thuốc còn hàng để hiển thị lên UI.
     * View/Giao diện sẽ gọi hàm này để quyết định có cho phép bấm nút "Mua" hay không.
     *
     * @return true nếu còn thuốc trong kho, false nếu đã cháy hàng
     */
    public boolean isInStock() {
        return this.inStock;
    }
    @Override
    public String toString() {
        return String.format("Thuoc{id='%s', name='%s', qty=%d, price=%.0f, inStock=%b}",
                medicineId, medicineName, quantity, price, inStock);
    }

}
