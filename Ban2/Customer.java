package Ban2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║                      LỚP KHACHHANG (CUSTOMER MODEL)                  ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 * - MÔ TẢ: Quản lý thông tin hồ sơ khách hàng, lịch sử mua hàng cá nhân
 * và hệ thống tích điểm thưởng chăm sóc khách hàng (CRM).
 * - NGƯỜI THỰC THI ĐIỀU HƯỚNG: Nhân viên bán hàng tại quầy (khi lưu thông tin),
 * Khách hàng (khi tra cứu hạng thành viên và điểm tích lũy).
 */
public class Customer {
	private final String customerId;
    private final String name;
	private int rewardPoints;// Điểm thưởng tích lũy
	private final List<Order> orderList;
	/**
	 * There are constructor used for initialize a Customer . 
	 * This method consist of 2 parameters : reward point , order list
	 * @param reward point : Customer reward points after purchase
	 * @param  order list : Customer order list
	 */

	public Customer(String customerId, String name) {
        if (customerId == null || customerId.isBlank())
            throw new IllegalArgumentException("LỖI: Mã khách hàng (customerId) không được trống.");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("LỖI: Tên khách hàng không được trống.");
            
        this.customerId = customerId;
        this.name = name;
        this.rewardPoints = 0;
        this.orderList = new ArrayList<>();
    }
	/**
     * LUỒNG NGHIỆP VỤ 1: Thực hiện ghi nhận đơn hàng mua thuốc thành công.
     * Hệ thống tự động lưu đơn vào lịch sử và kích hoạt công thức tính điểm thưởng 
     * chính xác theo chuẩn tài chính (Giá trị đơn hàng / 100 = Số điểm được cộng).
     *
     * @param donHang Thực thể đơn hàng vừa thanh toán thành công của khách
     */
    public void purchaseMedicine(Order order) {
    	if (order == null) throw new IllegalArgumentException("DonHang không được null.");
    	orderList.add(order);
        addPoint((int)(order.getTotalAmount() / 100));
    }
    public double getValue() {
        return orderList.stream().mapToDouble(Order::getTotalAmount).sum();
    }

    public void addPoint(int points) {
        if (points > 0) rewardPoints += points;
    }
    /**
    * LUỒNG NGHIỆP VỤ DỰ TOÁN (NÂNG CAO): Tự động phân hạng thành viên dựa trên số điểm thưởng.
    * Thể hiện tư duy phân tích nghiệp vụ CRM sâu sắc trong đồ án.
    *
    * @return Chuỗi danh hiệu: "KIM CƯƠNG", "VÀNG", "BẠC", hoặc "THÀNH VIÊN MỚI"
    */
   public String getRank() {
       if (this.rewardPoints >= 1000) return "KIM CƯƠNG";
       if (this.rewardPoints >= 500)  return "VÀNG";
       if (this.rewardPoints >= 200)  return "BẠC";
       return "THÀNH VIÊN MỚI";
   }
   /** Trả về danh sách đơn hàng ở trạng thái Read-Only bảo mật */
   public List<Order> getDanhSachDonHang() { 
       return Collections.unmodifiableList(orderList); 
   }

   @Override
   public String toString() {
       return String.format("Khách hàng: [%s] %s | Điểm: %d | Hạng: %s | Tổng chi: %,.0f đ",
               customerId, name, rewardPoints, getRank(), getValue());
   }
	

}
