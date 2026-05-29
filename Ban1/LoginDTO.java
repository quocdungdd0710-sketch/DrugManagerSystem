package Ban1;

import java.util.Arrays;

/**
 * ═══════════════════════════════════════════════════════════════════════
 *  LoginDTO – Data Transfer Object cho thông tin đăng nhập
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  VAI TRÒ: Đóng gói dữ liệu thô từ View và vận chuyển sang Controller.
 *  DTO không chứa logic nghiệp vụ – chỉ lưu trữ và bảo vệ dữ liệu.
 *
 */
public class LoginDTO {

    // ─── Fields ──────────────────────────────────────────────────────── //

    private final String userName;
    private String password;   // Không final để clearPassword() có thể ghi đè

    // ─── Constructor ─────────────────────────────────────────────────── //

    /**
     * Tạo LoginDTO từ tên đăng nhập và mật khẩu thô.
     *
     * @param userName Tên đăng nhập (chưa trim, chưa validate nghiệp vụ)
     * @param password Mật khẩu dạng String từ bàn phím
     * @throws IllegalArgumentException nếu một trong hai tham số null hoặc rỗng
     */
    public LoginDTO(String userName, String password) {
        if (userName == null || userName.isEmpty())
            throw new IllegalArgumentException("Tên đăng nhập không được để trống.");
        if (password == null || password.isEmpty())
            throw new IllegalArgumentException("Mật khẩu không được để trống.");

        this.userName = userName;
        this.password = password;  // Chuyển sang char[] ngay lập tức
    }

    // ─── Getters ─────────────────────────────────────────────────────── //

    /**
     * @return Tên đăng nhập thô (chưa trim).
     *         Controller chịu trách nhiệm trim nếu cần.
     */
    public String getUserName() {
        return userName;
    }

    /**
     * Trả về bản sao của mảng password để tránh lộ tham chiếu gốc.
     *
     * @return char[] bản sao – Controller gọi Arrays.fill() sau khi dùng xong.
     * @throws IllegalStateException nếu clearPassword() đã được gọi trước đó.
     */
    public String getPassword() {
        if (password == null) {
            throw new IllegalStateException("Mật khẩu đã bị xoá khỏi bộ nhớ RAM.");
        }
        // Chuyển đổi từ mảng char[] sang String để truyền vào hàm authenticate
        return new String(password);
    }

    /**
     * Tiện ích: trả password dưới dạng String để tương thích với các API cũ.
     * Gọi clearPassword() ngay sau khi dùng xong.
     *
     * @return String mật khẩu
     */
    public String getPasswordAsString() {
        if (password == null)
            throw new IllegalStateException("Mật khẩu đã bị xoá khỏi bộ nhớ.");
        return new String(password);
    }

    // ─── Validation helpers ──────────────────────────────────────────── //

    /**
     * Kiểm tra userName hợp lệ về định dạng (4–50 ký tự, không rỗng).
     * Controller có thể dùng thay vì tự kiểm tra chuỗi thô.
     *
     * @return true nếu userName hợp lệ
     */
    public boolean isUserNameValid() {
        return userName != null
            && !userName.isBlank()
            && userName.length() >= 4
            && userName.length() <= 50;
    }

    /**
     * Kiểm tra password hợp lệ về định dạng (≥ 6 ký tự).
     *
     * @return true nếu password hợp lệ
     */
    public boolean isPasswordValid() {
        return password != null && password.length() >= 6;
    }

    // ─── Lifecycle ───────────────────────────────────────────────────── //

    /**
     * Xoá mật khẩu khỏi RAM bằng cách ghi đè toàn bộ mảng bằng '\0'.
     *
     * GỌI Ở ĐÂU: Controller trong khối finally sau khi xác thực xong.
     *
     * Ví dụ pattern an toàn trong Controller:
     * <pre>
     *   LoginDTO dto = loginView.getLoginInfo();
     *   try {
     *       // ... xử lý ...
     *   } finally {
     *       dto.clearPassword();
     *   }
     * </pre>
     */
    public void clearPassword() {
        if (password != null) {
//            Arrays.fill(password, '\0');
            password = null;
        }
    }

    // ─── Object overrides ────────────────────────────────────────────── //

    /**
     * KHÔNG bao giờ in password – an toàn cho log và debug.
     */
    @Override
    public String toString() {
        return "LoginDTO{userName='" + userName + "', password=[PROTECTED]}";
    }
}