package Ban2;
/**
 * ═══════════════════════════════════════════════════════════════════════
 * ChiTietDonHang – Một dòng thực thể trong đơn hàng (MVC Model)
 * ═══════════════════════════════════════════════════════════════════
 *
 * VAI TRÒ TRONG MVC:
 * - Thuộc tầng Model: Phản ánh cấu trúc của một dòng dữ liệu trên hóa đơn 
 * (Gồm đối tượng Thuốc, số lượng mua, và thành tiền của dòng đó).
 *
 * NGUYÊN LÝ OOP VÀ KIẾN TRÚC ÁP DỤNG:
 * - Immutable (Bất biến): Toàn bộ thuộc tính được khai báo là 'final' và không có các hàm Setter. 
 * Sau khi dòng chi tiết đơn hàng được tạo ra, dữ liệu đóng băng, không cho phép chỉnh sửa 
 * để bảo vệ lịch sử hóa đơn tài chính.
 * - Fail-fast (Thất bại sớm): Chặn đứng các lỗi logic như mua quá số lượng tồn kho 
 * ngay tại thời điểm khởi tạo Constructor.
 */
public class OrderDetails {
	public final int quantity;
    public final double amount; // = medicine.price × quantity tại thời điểm mua
    public final Medicine medicine; 
    /**
	 * There are constructor used for initialize an OrderDetails . This method consist of 3 parameters : quantity , unitPrice , medicine
	 * @param quantity   : the quantity of the medicine
	 * @param unitPrice : the price of the medicine
	 * @param  medicine  : the medicine
	 */
    public OrderDetails(Medicine medicine, int quantity) {
        if (medicine == null)
            throw new IllegalArgumentException("Thuốc không được null.");
        if (quantity <= 0)
            throw new IllegalArgumentException("Số lượng phải > 0.");
        if (!medicine.isInStock())
            throw new IllegalArgumentException("Thuốc '" + medicine.getMedicineName() + "' đã hết hàng.");
        if (quantity > medicine.getQuantity())
            throw new IllegalArgumentException("Bán hàng lỗi: Thuốc '" + medicine.getMedicineName() 
                    + "' không đủ số lượng cấp phát. Kho hiện chỉ còn: " + medicine.getQuantity());
        
        this.medicine = medicine;
        this.quantity = quantity;
        this.amount   = medicine.calculateAmount(quantity);
    }
   
	public int getQuantity() {
		return quantity;
	}

	public double getAmount() {
		return amount;
	}

	@Override
    public String toString() {
        return String.format("  %-20s x%d  =  %,.0f đ", medicine.getMedicineName(), quantity, amount);
    }
	/**
	 * Calculate the total price for this product line using the formula: quantity * unitPrice
	 * @return
	 */
	public double calculateAmount() {
        return this.medicine.calculateAmount(quantity);
    }
	/**
	 * Returns the Medicine object associated with this order details line.
	 * @return
	 */
    public Medicine getMedicine() {
        return this.medicine;
    }

}
