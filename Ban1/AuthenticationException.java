package Ban1;

/**
 * Ngoại lệ xảy ra trong quá trình xác thực đăng nhập.
 *
 * Nguyên lý áp dụng:
 *  - Fail-fast & Explicit Error Handling: Sử dụng checked exception
 *    để buộc Controller phải xử lý lỗi xác thực một cách tường minh,
 *    thay vì trả về null hay boolean đơn thuần.
 *  - Single Responsibility: Chỉ đại diện cho lỗi xác thực, không
 *    kiêm nhiệm việc log hay hiển thị thông báo.
 */
public class AuthenticationException extends Exception {

    private final String errorCode;

    public AuthenticationException(String message) {
        super(message);
        this.errorCode = "AUTH_FAILED";
    }

    public AuthenticationException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public AuthenticationException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "AUTH_FAILED";
    }

    public String getErrorCode() { return errorCode; }
}
