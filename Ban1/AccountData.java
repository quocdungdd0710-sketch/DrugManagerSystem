package Ban1;

import java.util.HashMap;
import java.util.Map;
// Các thư viện SQL được import sẵn, khi nào dùng database thật chỉ cần bỏ dấu chú thích (comment)
// import java.sql.Connection;
// import java.sql.PreparedStatement;
// import java.sql.ResultSet;
// import java.sql.SQLException;

/**
 * ═══════════════════════════════════════════════════════════════════════
 * AccountData – Tầng Truy xuất Dữ liệu (Data Access Object - DAO)
 * ═══════════════════════════════════════════════════════════════════════
 * VAI TRÒ TRONG MVC:
 * Nằm ở tầng Model, chịu trách nhiệm duy nhất là đọc/ghi dữ liệu từ kho lưu trữ.
 * Nó cô lập hoàn toàn Controller khỏi CSDL. Controller không cần biết dữ liệu
 * được lấy từ RAM, File text, hay Server MySQL.
 *
 * CHIẾN LƯỢC TÍCH HỢP SQL:
 * Hiện tại: Sử dụng cấu trúc HashMap (In-Memory) để chạy thử nghiệm (Stub).
 * Tương lai: Trong mỗi phương thức đều đã cấu trúc sẵn đoạn mã JDBC SQL. Sau này
 * khi kết nối CSDL thật, bạn chỉ cần xóa code HashMap và mở khóa đoạn code SQL ra.
 */
public class AccountData {
	// ------------------------------------------------------------------
    //  SINGLETON PATTERN – Đảm bảo chỉ có một cổng kết nối duy nhất
    // ------------------------------------------------------------------
    private static AccountData instance;

    // Kho lưu trữ tạm thời trong RAM (Sẽ loại bỏ khi dùng SQL thật)
    private final Map<String, Account> accountStore;
    private final Map<String, User> userStore;

    /**
     * Constructor private để ngăn việc tạo đối tượng bừa bãi từ bên ngoài.
     */
    private AccountData() {
        accountStore = new HashMap<>();
        userStore = new HashMap<>();
        seedDemoData(); // Nạp dữ liệu mẫu để chạy Console/Swing hiện tại
    }

    /**
     * Lấy thực thể duy nhất của lớp AccountData.
     */
    public static AccountData getInstance() {
        if (instance == null) {
            instance = new AccountData();
        }
        return instance;
    }

    // ------------------------------------------------------------------
    //  CÁC PHƯƠNG THỨC TRUY XUẤT DỮ LIỆU (DATABASE METHODS)
    // ------------------------------------------------------------------

    /**
     * Phương thức: findAccountByUsername
     * Mô tả: Tìm kiếm thông tin tài khoản dựa trên tên đăng nhập.
     * * @param username Tên đăng nhập nhận từ Controller (thô).
     * @return Đối tượng Account đầy đủ (chứa hash mật khẩu, role, status) hoặc null nếu không thấy.
     */
    public Account findAccountByUsername(String username) {
        if (username == null || username.isBlank()) return null;
        String cleanUsername = username.toLowerCase().trim();

        /* ========================================================================
        [KỊCH BẢN TƯƠNG LAI: KẾT NỐI SQL THẬT]
        Nhập đoạn code này vào khi bạn kết nối với MySQL/SQL Server:
        
        String sql = "SELECT username, password_hash, role, status FROM accounts WHERE LOWER(username) = ?";
        try (Connection conn = DatabaseConnection.getConnection(); // Hàm lấy kết nối CSDL của bạn
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cleanUsername);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Account(
                        rs.getString("username"),
                        rs.getString("password_hash"),
                        rs.getString("role"),
                        rs.getString("status")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("[LỖI SQL] Không thể truy vấn tài khoản: " + e.getMessage());
        }
        return null;
        ========================================================================
        */

        // HIỆN TẠI: Đọc tạm từ RAM (HashMap)
        return accountStore.get(cleanUsername);
    }

    /**
     * Phương thức: findUserByUsername
     * Mô tả: Tìm kiếm tên thật và thông tin định danh của người dùng liên kết với tài khoản.
     * Phục vụ cho việc hiển thị lời chào "Xin chào, [Tên thật]!" sau khi đăng nhập thành công.
     * * @param username Tên đăng nhập.
     * @return Đối tượng User (NguoiDung) hoặc null.
     */
    public User findUserByUsername(String username) {
        if (username == null || username.isBlank()) return null;
        String cleanUsername = username.toLowerCase().trim();

        /* ========================================================================
        [KỊCH BẢN TƯƠNG LAI: KẾT NỐI SQL THẬT]
        
        String sql = "SELECT full_name FROM users WHERE LOWER(username) = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cleanUsername);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getString("full_name"));
                }
            }
        } catch (SQLException e) {
            System.err.println("[LỖI SQL] Không thể lấy thông tin người dùng: " + e.getMessage());
        }
        return null;
        ========================================================================
        */

        // HIỆN TẠI: Đọc tạm từ RAM
        return userStore.get(cleanUsername);
    }

    /**
     * Phương thức: saveAccount
     * Mô tả: Thêm mới một tài khoản vào hệ thống (Dùng cho tính năng Đăng ký hoặc Tạo tài khoản nhân viên).
     * Có cơ chế chặn trùng lặp khóa chính (Username).
     * * @param account Đối tượng tài khoản mới cần lưu vào database.
     * @throws IllegalArgumentException Nếu tài khoản null hoặc tên đăng nhập đã bị trùng từ trước.
     */
    public void saveAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Dữ liệu tài khoản không được để trống (null).");
        }
        
        String cleanUsername = account.getUserName().toLowerCase().trim();

        /* ========================================================================
        [KỊCH BẢN TƯƠNG LAI: KẾT NỐI SQL THẬT]
        
        String sql = "INSERT INTO accounts (username, password_hash, role, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cleanUsername);
            stmt.setString(2, account.getPasswordHash()); // Lưu ý: Cần thêm getter package-private hoặc public cho passwordHash trong lớp Account
            stmt.setString(3, account.getRole());
            stmt.setString(4, account.getStatus());
            
            stmt.executeUpdate(); // Đẩy dữ liệu xuống SQL
            return; // Thoát hàm thành công
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) { // Mã lỗi trùng khóa chính (Duplicate Key) trong MySQL
                throw new IllegalArgumentException("Tên đăng nhập [" + account.getUsername() + "] đã tồn tại trên SQL.");
            }
            System.err.println("[LỖI SQL] Không thể lưu tài khoản: " + e.getMessage());
        }
        ========================================================================
        */

        // HIỆN TẠI: Kiểm tra và lưu vào RAM
        if (accountStore.containsKey(cleanUsername)) {
            throw new IllegalArgumentException("Tên đăng nhập [" + account.getUserName() + "] đã tồn tại.");
        }
        accountStore.put(cleanUsername, account);
    }

    /**
     * Phương thức: updateStatus
     * Mô tả: Cập nhật trạng thái hoạt động của tài khoản. 
     * Hàm này cực kỳ quan trọng cho tính năng bảo mật: Khi nhập sai quá 5 lần,
     * `AccountController` sẽ gọi hàm này để đổi trạng thái sang "LOCKED" (Khóa).
     * * @param username Tên đăng nhập của tài khoản cần xử lý.
     * @param newStatus Trạng thái mới cần áp đặt (ACTIVE, INACTIVE, LOCKED).
     * @return true nếu cập nhật thành công; false nếu không tìm thấy tài khoản.
     */
    public boolean updateStatus(String username, String newStatus) {
        if (username == null || username.isBlank()) return false;
        String cleanUsername = username.toLowerCase().trim();

        /* ========================================================================
        [KỊCH BẢN TƯƠNG LAI: KẾT NỐI SQL THẬT]
        
        String sql = "UPDATE accounts SET status = ? WHERE LOWER(username) = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, newStatus);
            stmt.setString(2, cleanUsername);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0; // Trả về true nếu có ít nhất 1 dòng trong SQL bị thay đổi
        } catch (SQLException e) {
            System.err.println("[LỖI SQL] Không thể cập nhật trạng thái: " + e.getMessage());
        }
        return false;
        ========================================================================
        */

        // HIỆN TẠI: Cập nhật trên RAM
        Account account = accountStore.get(cleanUsername);
        if (account == null) return false;
        
        account.setStatus(newStatus);
        return true;
    }

    // ------------------------------------------------------------------
    //  HÀM PHỤ TRỢ MÔ PHỎNG (MOCK DỮ LIỆU ĐỂ CHẠY THỬ)
    // ------------------------------------------------------------------

    /**
     * Tạo dữ liệu ảo để phục vụ kiểm thử hệ thống trước khi có SQL.
     */
    private void seedDemoData() {
        Account accCustomer   = buildAccount("customer01",   "password123", Account.ROLE_CUSTOMER);
        Account accPharmacist = buildAccount("pharmacist01", "password123", Account.ROLE_PHARMACIST);
        Account accAdmin      = buildAccount("admin01",      "admin@2026",  Account.ROLE_ADMINISTRATOR);

        // Lưu vào kho lưu trữ HashMap thông qua hàm cấy dữ liệu chuẩn hóa
        saveAccount(accCustomer);
        saveAccount(accPharmacist);
        saveAccount(accAdmin);

        // Liên kết thông tin người dùng đi kèm
        userStore.put(accCustomer.getUserName().toLowerCase().trim(),   
        		new Customer("KH001", "Nguyễn Văn Khách", "0901234567", "khach@email.com", accCustomer));
        userStore.put(accPharmacist.getUserName().toLowerCase().trim(),  
        		new Pharmacist("DS001", "Trần Thị Dược Sĩ", "0912345678", "duocsi@email.com", accPharmacist, "Trưởng ca trực"));
        userStore.put(accAdmin.getUserName().toLowerCase().trim(),      
        		new Administrator("QT001", "Lê Quản Trị Viên", "0923456789", "admin@email.com", accAdmin));
    }
    /**
     * Hàm phụ trợ băm mật khẩu thô và tạo nhanh thực thể Account phục vụ quá trình Seed dữ liệu.
     */
    private Account buildAccount(String user, String plainPass, String role) {
        try {
            var digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(plainPass.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            var sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            
            return new Account(user, sb.toString(), role, Account.STATUS_ACTIVE);
        } catch (Exception e) {
            throw new RuntimeException("Lỗi cấu trúc hạt giống dữ liệu", e);
        }
    }
}