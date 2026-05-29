package Ban2;
/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║                 INTERFACE THANHTOANSTRATEGY (PAYMENT)                ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 * - MÔ TẢ: Khai báo các hành vi chung cho mọi phương thức thanh toán.
 * Áp dụng Strategy Pattern để cô lập thuật toán thanh toán ra khỏi lớp Đơn Hàng.
 * - Ý NGHĨA KHOA HỌC: Đạt chuẩn nguyên lý OCP (Open/Closed Principle) - 
 * Thoải mái thêm cổng thanh toán mới, cấm sửa code cũ.
 */
public interface IPaymentStrategy {
	/**
     * Xử lý giao dịch thanh toán tiền cho một đơn hàng cụ thể.
     * @param donHang Thực thể đơn hàng cần thanh toán
     * @return true nếu giao dịch thành công, false nếu thất bại (lỗi thẻ, thiếu tiền...)
     */	public boolean processPayment(Order order);
     /**
      * Xử lý hoàn tiền cho khách hàng khi đơn hàng bị hủy bỏ (cancelOrder).
      * @param donHang Thực thể đơn hàng cần hoàn tiền
      * @return true nếu hoàn tiền thành công
      */
    public boolean refund(Order order);

}
