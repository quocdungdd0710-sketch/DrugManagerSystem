package Ban1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Lớp Customer – Đại diện cho đối tượng khách hàng, kế thừa trực tiếp từ User.
 *
 * Nguyên lý áp dụng:
 * - Liskov Substitution Principle: Customer có thể thay thế User ở bất kỳ phương thức
 * nào trong hệ thống mà không làm thay đổi tính đúng đắn của chương trình.
 * - Encapsulation (Đóng gói nâng cao): Danh sách đơn hàng orderList được bảo vệ nghiêm ngặt,
 * chỉ cho phép xem thông qua một bản sao bất biến (Read-only list).
 */
public class Customer extends User {
	private int rewardPoints;
    private final List<String> orderList; // Sử dụng chuỗi String làm đại diện tạm (Stub) cho thực thể Order sau này

    // ------------------------------------------------------------------ //
    //  Constructor
    // ------------------------------------------------------------------ //

    public Customer(String id, String name, String phone, String email, Account account) {
        // Gửi toàn bộ thông tin định danh lên lớp cha User xử lý
        super(id, name, phone, email, account);
        this.rewardPoints = 0;
        this.orderList = new ArrayList<>();
    }

    // ------------------------------------------------------------------ //
    //  getRole() – Triển khai phương thức trừu tượng của lớp cha User
    // ------------------------------------------------------------------ //

    @Override
    public String getRole() {
        // Trả về hằng số quyền khách hàng đã được cấu hình trong lớp Account tiếng Anh
        return Account.ROLE_CUSTOMER;
    }

    // ------------------------------------------------------------------ //
    //  Các phương thức nghiệp vụ (Business Methods)
    // ------------------------------------------------------------------ //

    /**
     * Khách hàng thực hiện mua thuốc/đặt hàng theo thời gian.
     * * @param time Thời gian đặt mua thuốc (Chuỗi định dạng, ví dụ: "2026-05-25 15:30")
     * @return Mã đơn hàng ngẫu nhiên vừa được sinh ra (Order ID Stub)
     */
    public String purchaseMedicine(String time) {
        if (time == null || time.isBlank()) {
            throw new IllegalArgumentException("Thời gian mua hàng không được để trống.");
        }

        // Tạo mã đơn hàng tự động dựa vào ID khách hàng và thời gian hệ thống tại thời điểm chạy
        String orderId = "ORD-" + id + "-" + System.currentTimeMillis();
        orderList.add(orderId);
        
        System.out.println("Khách hàng tạo đơn hàng: " + orderId + " vào lúc " + time);
        return orderId;
    }

    /**
     * Xem lịch sử giao dịch – Trả về một danh sách bọc bất biến (Unmodifiable List).
     * Ngăn chặn hoàn toàn việc các lớp bên ngoài gọi hàm .add() hoặc .remove() làm hỏng dữ liệu gốc.
     */
    public List<String> viewOrderHistory() {
        return Collections.unmodifiableList(orderList);
    }

    /**
     * Tích lũy điểm thưởng cho khách hàng sau mỗi lần thanh toán.
     * * @param amount Số điểm thưởng được cộng thêm (Phải là số dương > 0)
     */
    public void addRewardPoints(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số điểm thưởng tích lũy thêm phải lớn hơn 0.");
        }
        this.rewardPoints += (int) amount;
        System.out.println("Đã tích " + (int) amount + " điểm thưởng. Tổng điểm hiện tại: " + rewardPoints);
    }

    /**
     * Xem tổng số điểm thưởng hiện có của khách hàng.
     */
    public int viewTotalRewardPoints() {
        return rewardPoints;
    }

    // ------------------------------------------------------------------ //
    //  Getters (Không viết Setter cho rewardPoints để tránh hack sửa điểm)
    // ------------------------------------------------------------------ //

    public int getRewardPoints() { 
        return rewardPoints; 
    }
}
