package Ban1;
/**
 * This is a class implement on called Account . This class contain 4 attributes : user name , password , role , status
 */
public class Account {
	public static final String STATUS_ACTIVE   = "ACTIVE";
    public static final String STATUS_INACTIVE = "INACTIVE";
    public static final String STATUS_LOCKED   = "LOCKED";

    public static final String ROLE_CUSTOMER  = "Customer";
    public static final String ROLE_PHARMACIST     = "Pharmacist";
    public static final String ROLE_ADMINISTRATOR    = "Administrator";
	public String userName;
	public String passwordHash;
	public String role;
	public String status;
	/**
	 * There are constructor used for initialize an Account . This method consist of 4 parameters : user name , password , role , status
	 * @param user name : the name of the user
	 * @param password : the user-set password
	 * @param role : User functions include: administrator, pharmacist, customer.
	 * @param status : Account status: active or inactive
	 */
	public Account(String userName, String passwordHash, String role, String status) {
        if (userName == null || userName.isBlank())
            throw new IllegalArgumentException("Tên đăng nhập không được rỗng.");
        if (passwordHash == null || passwordHash.isBlank())
            throw new IllegalArgumentException("Mật khẩu băm không được rỗng.");
        if (!isValidRole(role))
            throw new IllegalArgumentException("Role không hợp lệ: " + role);

        this.userName     = userName;
        this.passwordHash = passwordHash;
        this.role         = role;
        this.status       = (status != null) ? status : STATUS_ACTIVE;
    }
	/**
     * ĐỒNG BỘ HÓA: Nhận mật khẩu dưới dạng char[] từ LoginDTO để đối soát bảo mật
     */
    public boolean authenticate(String inputUserName, String inputPassword)
            throws AuthenticationException {

        // Bước 1: Kiểm tra trạng thái hệ thống
        if (STATUS_LOCKED.equals(this.status)) {
            throw new AuthenticationException(
                "Tài khoản đã bị khoá. Vui lòng liên hệ quản trị viên.");
        }
        if (STATUS_INACTIVE.equals(this.status)) {
            throw new AuthenticationException(
                "Tài khoản chưa được kích hoạt.");
        }

        // Bước 2: Kiểm tra userName
        if (!this.userName.equals(inputUserName)) {
            return false;
        }

        // Bước 3: Kiểm tra password (Chuyển đổi an toàn từ String/char[] để băm)
        String inputHash = hashPassword(inputPassword);
        return this.passwordHash.equals(inputHash);
    }
    public void logout() {
        System.out.println("Tài khoản [" + userName + "] đã đăng xuất.");
    }

    public void changePassword(String oldPassword, String newPassword)
            throws AuthenticationException {

        if (!this.passwordHash.equals(hashPassword(oldPassword))) {
            throw new AuthenticationException("Mật khẩu cũ không đúng.");
        }

        if (newPassword == null || newPassword.length() < 8) {
            throw new IllegalArgumentException("Mật khẩu mới phải có ít nhất 8 ký tự.");
        }
        
        if (newPassword.equals(oldPassword)) {
            throw new IllegalArgumentException("Mật khẩu mới không được trùng mật khẩu cũ.");
        }

        this.passwordHash = hashPassword(newPassword);
        System.out.println("Đổi mật khẩu thành công.");
    }

    /**
     * Hàm băm mật khẩu chuẩn SHA-256 mã hóa nhị phân
     */
    private String hashPassword(String plainText) {
        if (plainText == null) return "";
        try {
            var digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(plainText.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            var sb = new StringBuilder();
            for (byte b : hash)
                sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new RuntimeException("Hash algorithm không khả dụng.", e);
        }
    }

    private boolean isValidRole(String role) {
        return ROLE_CUSTOMER.equals(role)
            || ROLE_PHARMACIST.equals(role)
            || ROLE_ADMINISTRATOR.equals(role);
    }

    public String getUserName()   { return userName; }
    public String getRole()       { return role; }
    public String getStatus()     { return status; }

    public void setStatus(String status) {
        if (!STATUS_ACTIVE.equals(status)
         && !STATUS_INACTIVE.equals(status)
         && !STATUS_LOCKED.equals(status))
            throw new IllegalArgumentException("Trạng thái không hợp lệ: " + status);
        this.status = status;
    }
}