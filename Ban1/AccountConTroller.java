package Ban1;

import Ban1.AuthenticationException;

/**
 * ═══════════════════════════════════════════════════════════════════════
 * TaiKhoanController – Lớp điều phối luồng đăng nhập (MVC Controller)
 * ═══════════════════════════════════════════════════════════════════════
 *
 * VAI TRÒ TRONG MVC:
 *  ┌──────────┐   input   ┌────────────┐   gọi    ┌─────────┐
 *  │LoginView │──────────>│ Controller │─────────>│ Model   │
 *  │  (View)  │<──────────│            │<─────────│TaiKhoan │
 *  └──────────┘  hiển thị └────────────┘  kết quả └─────────┘
 *
 *  Controller KHÔNG tự xác thực (việc của TaiKhoan).
 *  Controller KHÔNG tự hiển thị (việc của LoginView).
 *  Controller CHỈ điều phối: nhận – kiểm tra – chuyển – điều hướng.
 *
 *  NGUYÊN LÝ OOP ÁP DỤNG:
 *  - Singleton Pattern       : chỉ 1 instance trong toàn ứng dụng
 *  - Single Responsibility   : mỗi phương thức một việc duy nhất
 *  - Dependency Injection    : View và DAO được inject qua constructor
 *  - Tell Don't Ask          : ra lệnh cho đối tượng khác thực hiện
 *  - Fail-fast               : validate trước, gọi CSDL sau
 *
 * Luồng xử lý chuẩn MVC:
 *  1. handleLogin()       – nhận input thô từ View
 *  2. validate()          – kiểm tra định dạng (Controller)
 *  3. checkAccount()      – tra CSDL qua DAO
 *  4. authenticate()      – xác thực qua Model TaiKhoan
 *  5. handleLoginResult() – xác định View đích và ra lệnh cho LoginView
 *  6. determineView()     – ánh xạ role → tên màn hình
 */
public class AccountConTroller {

    // ═══════════════════════════════════════════════════════════════════
    //  FIELDS – Các thuộc tính của Controller
    // ═══════════════════════════════════════════════════════════════════

    /**
     * instance – biến lưu đối tượng Singleton duy nhất.
     * static: thuộc về lớp, không thuộc về đối tượng cụ thể nào.
     * Khởi tạo = null, sẽ được tạo lần đầu khi gọi getInstance().
     */
    private static AccountConTroller instance;

    /**
     * loginView – tham chiếu đến giao diện đăng nhập.
     * Controller dùng loginView để: hiển thị form, lấy input, show lỗi/thành công, điều hướng.
     * final: gán một lần qua constructor, không thay đổi sau đó.
     */
    private final ILoginView loginView;

    /**
     * duLieuTaiKhoan – Data Access Object (DAO) kết nối CSDL.
     * Controller dùng DAO để: tìm tài khoản, tìm thông tin người dùng.
     * Controller KHÔNG trực tiếp viết câu SQL – đó là việc của DAO.
     */
    private final AccountData accountData;

    /**
     * loginAttemptCount – đếm số lần đăng nhập sai liên tiếp.
     * Dùng để khoá tài khoản sau MAX_ATTEMPTS lần thất bại.
     */
    private int loginAttemptCount = 0;

    /** Số lần thử tối đa trước khi khoá tài khoản. */
    private static final int MAX_ATTEMPTS = 5;

    // ═══════════════════════════════════════════════════════════════════
    //  CONSTRUCTOR – private để ngăn tạo đối tượng từ bên ngoài
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Constructor private – chỉ được gọi từ bên trong lớp này.
     * Bên ngoài phải dùng getInstance() để lấy đối tượng.
     *
     * Dependency Injection: View và DAO được truyền vào từ ngoài,
     * không tự tạo bên trong. Lợi ích: dễ thay bằng mock khi test.
     *
     * @param view       Giao diện đăng nhập sẽ được Controller điều khiển
     * @param accountData  DAO để truy xuất dữ liệu tài khoản từ CSDL
     */
    private AccountConTroller(ILoginView view,AccountData accountData) {
        this.loginView = view;
        this.accountData = accountData;
    }

    // ═══════════════════════════════════════════════════════════════════
    //  getInstance() – Singleton Pattern
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Lấy instance duy nhất của Controller (dùng cho production).
     *
     * Cơ chế Singleton:
     *  - Lần đầu gọi  : instance == null → tạo mới, lưu vào instance
     *  - Lần sau      : instance != null → trả về instance cũ
     *
     * Kết quả: dù gọi bao nhiêu lần, luôn nhận được CÙNG một đối tượng.
     *
     * @return TaiKhoanController – instance duy nhất
     */
    public static AccountConTroller getInstance() {
        if (instance == null) {
            // Tạo mới với View và DAO mặc định của ứng dụng
            instance = new AccountConTroller(
                new LoginView(),
                AccountData.getInstance()
            );
        }
        return instance;
    }

    /**
     * Lấy instance với View và DAO tùy chỉnh – dùng khi test (Unit Test).
     *
     * Ví dụ khi test:
     *   LoginView mockView = new MockLoginView();
     *   DuLieuTaiKhoan mockDao = new MockDuLieuTaiKhoan();
     *   TaiKhoanController ctrl = TaiKhoanController.getInstance(mockView, mockDao);
     *
     * @param view  View tùy chỉnh (có thể là mock)
     * @param dao   DAO tùy chỉnh (có thể là mock)
     * @return TaiKhoanController – instance duy nhất với dependency được inject
     */
    public static AccountConTroller getInstance(ILoginView view,
    		AccountData dao) {
        if (instance == null) {
            instance = new AccountConTroller(view, dao);
        }
        return instance;
    }

    /**
     * Xoá instance hiện tại – CHỈ dùng trong unit test.
     * Cho phép mỗi test case bắt đầu với một instance mới.
     * Không dùng trong code production.
     */
    static void resetInstance() {
        instance = null;
    }

    // ═══════════════════════════════════════════════════════════════════
    //  handleLogin() – Phương thức điều phối chính
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Điều phối toàn bộ luồng đăng nhập từ đầu đến cuối.
     *
     * Đây là phương thức DUY NHẤT mà bên ngoài (ví dụ: nút "Đăng nhập"
     * trên giao diện) cần gọi. Tất cả các bước còn lại được xử lý nội bộ.
     *
     * LUỒNG XỬ LÝ:
     *
     *  [1] showForm()       → View hiển thị ô nhập liệu
     *  [2] getLoginInfo()   → View đọc input, đóng gói vào LoginDTO
     *  [3] validate(dto)    → Controller kiểm tra định dạng (không cần CSDL)
     *  [4] checkAccount()   → DAO tìm TaiKhoan trong CSDL
     *  [5] authenticate()   → TaiKhoan.hash(password) rồi so sánh
     *  [6] showSuccess()    → View hiển thị "Đăng nhập thành công"
     *  [7] handleLoginResult() → Lấy tên người dùng, xác định màn hình đích
     *  [8] navigateTo()     → View thực hiện chuyển trang
     *
     *  Nhánh lỗi tại bất kỳ bước nào:
     *  → showError(message) → handleLoginError() → dừng
     *
     *  finally (luôn chạy):
     *  → dto.clearPassword() → xoá mật khẩu khỏi RAM
     */
    public void handleLogin() {

        // ── Bước 1: Hiển thị giao diện đăng nhập ──────────────────────
        // Controller ra lệnh cho View vẽ form.
        // View không biết gì về tài khoản hay xác thực.
        loginView.showForm();

        // ── Bước 2: Thu thập input từ người dùng ──────────────────────
        // getLoginInfo() trả về LoginDTO – một "phong bì" chứa
        // userName và password thô (chưa hash, chưa xác thực).
        //
        // TẠI SAO KHÔNG DÙNG TaiKhoan Ở ĐÂY?
        // Vì TaiKhoan là domain model từ CSDL (có hash, role, status).
        // LoginDTO chỉ là container tạm cho dữ liệu người dùng vừa nhập.
        LoginDTO dto = loginView.getLoginInfo();

        // ── try/finally: đảm bảo clearPassword() LUÔN chạy ───────────
        // Dù thành công, thất bại, hay ném exception,
        // mật khẩu phải được xoá khỏi RAM sau khi dùng xong.
        try {

            // ── Bước 3: Kiểm tra định dạng input ──────────────────────
            // validate() chạy TRƯỚC khi gọi CSDL để tránh query thừa.
            // Ví dụ: userName 2 ký tự → từ chối ngay, không cần tra DB.
            String validationError = validate(dto);
            if (validationError != null) {
                // Có lỗi định dạng → hiển thị lỗi và dừng
                loginView.showError(validationError);
                return; // Thoát khỏi handleLogin(), finally vẫn chạy
            }

            // ── Bước 4: Tra cứu tài khoản trong CSDL ─────────────────
            // DAO.findAccountByUsername() nhận userName thô từ DTO,
            // tìm trong CSDL và trả về TaiKhoan thật (hoặc null).
            //
            // Lúc này mới có TaiKhoan thật – không phải trước đó.
            Account account = accountData.findAccountByUsername(dto.getUserName());

            if (account == null) {
                // Không tìm thấy tài khoản nào có userName này
                loginView.showError("Tài khoản không tồn tại.");
                handleLoginError();
                return;
            }

            // ── Bước 5: Xác thực mật khẩu ────────────────────────────
            // Controller KHÔNG tự hash hay so sánh mật khẩu.
            // Đó là trách nhiệm của TaiKhoan (Model).
            //
            // TaiKhoan.authenticate() sẽ:
            //   1. Hash password thô từ DTO bằng SHA-256
            //   2. So sánh với passwordHash đã lưu trong CSDL
            //   3. Trả về true nếu khớp, false nếu không
            //   4. Ném AuthenticationException nếu tài khoản bị khoá
            boolean authenticated = account.authenticate(
                dto.getUserName(),
                dto.getPassword()   // password thô – TaiKhoan tự hash
            );

            if (!authenticated) {
                // Mật khẩu sai → hiển thị lỗi và ghi nhận
                loginView.showError("Mật khẩu không đúng.");
                handleLoginError();
                return;
            }

            // ── Bước 6 & 7 & 8: Đăng nhập thành công ─────────────────
            // Thứ tự: hiển thị thành công → lấy người dùng → điều hướng
            loginView.showSuccess();
            handleLoginResult(account);

        } catch (AuthenticationException e) {
            // AuthenticationException được ném bởi TaiKhoan.authenticate()
            // cho các trường hợp đặc biệt: tài khoản bị KHOÁ, chưa KÍCH HOẠT.
            // Thông điệp lỗi cụ thể đã có sẵn trong exception.
            loginView.showError(e.getMessage());
            handleLoginError();

        } finally {
            // Luôn chạy: xoá mật khẩu khỏi RAM dù kết quả như thế nào.
            // char[] password trong LoginDTO bị ghi đè bằng '\0'.
            // Sau lệnh này, dto.getPassword() sẽ ném IllegalStateException.
            dto.clearPassword();
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  handleLoginResult() – Xử lý sau đăng nhập thành công
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Lấy thông tin người dùng, xác định màn hình đích, ra lệnh View điều hướng.
     *
     * Tách thành phương thức riêng (không gộp vào handleLogin) vì:
     *  1. Dễ test độc lập: gọi handleLoginResult(mockTaiKhoan) không cần chạy form
     *  2. Tuân thủ SRP: handleLogin() điều phối tổng, handleLoginResult() xử lý hậu đăng nhập
     *
     * @param taiKhoan Đối tượng TaiKhoan đã được xác thực thành công
     * @throws IllegalArgumentException nếu taiKhoan null (lập trình sai, không phải lỗi người dùng)
     */
    public void handleLoginResult(Account account) {
        // Guard clause: nếu ai đó vô tình gọi với null → báo lỗi lập trình ngay
        if (account == null)
            throw new IllegalArgumentException("TaiKhoan không được null.");

        // Lấy NguoiDung liên kết với tài khoản (để hiển thị tên chào)
        // Không bắt buộc phải có – nếu null vẫn tiếp tục điều hướng.
        User user = accountData.findUserByUsername(account.getUserName());

        if (user!= null) {
            // Chào người dùng bằng tên thật, không phải userName
            System.out.println("Xin chào, " + user.getName() + "!");
        }

        // Hỏi determineView() nên đi màn hình nào,
        // rồi ra lệnh cho View thực hiện – Controller không tự chuyển trang.
        String targetView = determineView(account.getRole());
        loginView.navigateTo(targetView);
    }

    // ═══════════════════════════════════════════════════════════════════
    //  determineView() – Ánh xạ role → tên màn hình đích
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Chuyển đổi role của tài khoản thành tên màn hình cần hiển thị.
     *
     * TẠI SAO TÁCH RIÊNG THÀNH PHƯƠNG THỨC?
     * - Dễ test: assertEquals("HOME_DUOC_SI", ctrl.determineView("DUOC_SI"))
     * - Dễ mở rộng: thêm role mới chỉ sửa một chỗ duy nhất
     * - Controller KHÔNG tự navigate – chỉ TRẢ VỀ tên màn hình,
     *   để View.navigateTo() thực thi (Tell Don't Ask)
     *
     * OPEN/CLOSED PRINCIPLE:
     * Khi có role mới (ví dụ: KeToan), chỉ thêm một case vào switch,
     * không cần sửa handleLoginResult() hay handleLogin().
     *
     * @param role Chuỗi role từ TaiKhoan.getRole()
     * @return Tên màn hình đích (hằng số chuỗi để View nhận dạng)
     */
    public String determineView(String role) {
        // Phòng trường hợp role null → mặc định về trang khách hàng
        if (role == null) {
            System.err.println("[WARN] Role null – mặc định HOME_CUSTOMER.");
            return "HOME_CUSTOMER";
        }

        // Switch expression (Java 14+): gọn hơn switch statement truyền thống,
        // tự động return, không cần break, an toàn hơn.
        return switch (role) {
            case Account.ROLE_CUSTOMER -> "HOME_CUSTOMER";
            case Account.ROLE_PHARMACIST    -> "HOME_PHARMACIST";
            case Account.ROLE_ADMINISTRATOR   -> "HOME_ADMINISTRATOR";
            default -> {
                // Role hợp lệ nhưng chưa có màn hình tương ứng
                // → log cảnh báo, fallback về trang khách hàng
                System.err.println("[WARN] Role không xác định: '"
                        + role + "' → mặc định HOME_CUSTOMER.");
                yield "HOME_CUSTOMER"; // yield dùng thay return trong switch expression
            }
        };
    }

    // ═══════════════════════════════════════════════════════════════════
    //  handleLoginError() – Ghi nhận và xử lý đăng nhập thất bại
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Được gọi mỗi khi đăng nhập thất bại (sai mật khẩu, tài khoản khoá, v.v.)
     *
     * TRÁCH NHIỆM HIỆN TẠI:
     *  - Ghi log sự kiện bảo mật
     *  - Tăng bộ đếm số lần thất bại
     *
     * TRÁCH NHIỆM TƯƠNG LAI (TODO):
     *  - Khoá tài khoản sau MAX_ATTEMPTS lần thất bại
     *  - Gửi cảnh báo email cho người dùng
     *  - Ghi audit trail với thời gian và IP
     *
     * Tách thành phương thức riêng để:
     *  1. Dễ override khi kế thừa Controller
     *  2. Dễ test: kiểm tra loginAttemptCount sau mỗi lần gọi
     */
    public void handleLoginError() {
        // Tăng bộ đếm lần thất bại
        loginAttemptCount++;

        // Ghi log để theo dõi hành vi đáng ngờ
        System.err.println("[SECURITY] Đăng nhập thất bại lần " + loginAttemptCount + ".");

        // Kiểm tra có nên khoá tài khoản không
        if (loginAttemptCount >= MAX_ATTEMPTS) {
            System.err.println("[SECURITY] Vượt " + MAX_ATTEMPTS
                    + " lần thất bại. Tài khoản sẽ bị khoá.");
            // TODO: duLieuTaiKhoan.updateStatus(lastUserName, TaiKhoan.STATUS_LOCKED);
            // TODO: loginView.showError("Tài khoản bị khoá. Liên hệ quản trị viên.");
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  validate() – Kiểm tra định dạng input (private)
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Kiểm tra định dạng dữ liệu trong LoginDTO trước khi truy vấn CSDL.
     *
     * TẠI SAO VALIDATE Ở CONTROLLER, KHÔNG PHẢI VIEW HAY MODEL?
     *  - View     : chỉ thu thập và hiển thị, không hiểu nghiệp vụ
     *  - Model    : chỉ xác thực sau khi có dữ liệu từ CSDL
     *  - Controller: đúng chỗ – biết luồng nghiệp vụ, chặn sớm trước CSDL
     *
     * TẠI SAO private?
     *  - Chỉ handleLogin() trong Controller này dùng
     *  - Không có lý do để lớp ngoài gọi trực tiếp
     *  - Ẩn chi tiết triển khai (Encapsulation)
     *
     * @param dto LoginDTO chứa input cần kiểm tra
     * @return null nếu hợp lệ; chuỗi thông báo lỗi nếu không hợp lệ
     */
    private String validate(LoginDTO dto) {
        // Dùng phương thức helper của DTO thay vì tự viết lại điều kiện
        // → tuân thủ DRY (Don't Repeat Yourself)
        if (!dto.isUserNameValid())
            return "Tên đăng nhập phải từ 4-50 ký tự, không chứa ký tự đặc biệt.";

        if (!dto.isPasswordValid())
            return "Mật khẩu phải có ít nhất 6 ký tự.";

        // null = không có lỗi = hợp lệ
        return null;
    }

    // ═══════════════════════════════════════════════════════════════════
    //  Getter hỗ trợ test
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Lấy số lần đăng nhập thất bại hiện tại.
     * Dùng trong unit test để kiểm tra handleLoginError() hoạt động đúng.
     *
     * @return Số lần thất bại tích lũy
     */
    public int getLoginAttemptCount() {
        return loginAttemptCount;
    }

    /**
     * Reset bộ đếm thất bại về 0.
     * Gọi sau khi đăng nhập thành công hoặc trong unit test.
     */
    public void resetLoginAttemptCount() {
        loginAttemptCount = 0;
    }
}
