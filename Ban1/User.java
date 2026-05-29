package Ban1;
/**
 * Lớp trừu tượng đại diện cho người dùng trong hệ thống.
 *
 * Nguyên lý áp dụng:
 *  - Abstraction: Che giấu chi tiết cụ thể, chỉ lộ interface cần thiết.
 *  - Encapsulation: Các field là protected, chỉ truy cập qua getter/setter.
 *  - Template Method Pattern: showInformation() định nghĩa khung, các lớp
 *    con override getDisplayRole() để điền nội dung cụ thể.
 *  - Open/Closed Principle: Mở rộng bằng kế thừa, không sửa lớp này.
 */
public abstract class User {
	protected String id;
    protected String name;
    protected String phone;
    protected String email;
    protected Account account; // Liên kết với lớp Account tiếng Anh đã đồng bộ
	/**
	 * There are constructor used for initialize an User . 
	 * This method consist of 5 parameters : id , name , phone , email , account
	 * @param id : the number of the user
	 * @param  name : the name of the user
	 * @param phone : the phone number of the user
	 * @param email : the user's email address
	 * @param account : the account of the user
	 */
	protected User(String id, String name, String phone, String email, Account account) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID người dùng không được rỗng.");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Tên người dùng không được rỗng.");

        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.account = account;
    }
	// ------------------------------------------------------------------ //
    //  Abstract methods – Bắt buộc các lớp con (Concrete Class) phải triển khai
    // ------------------------------------------------------------------ //

    /**
     * Trả về chuỗi mô tả vai trò cụ thể của người dùng.
     * Mỗi lớp con (Customer, Pharmacist, Admin) sẽ trả về một chuỗi khác nhau.
     */
    public abstract String getRole();

    // ------------------------------------------------------------------ //
    //  Template Method – showInformation()
    //  Định nghĩa bộ khung hiển thị chung; phần khác biệt được nạp qua getRole().
    // ------------------------------------------------------------------ //

    /**
     * Hiển thị thông tin cơ bản của người dùng lên màn hình Console.
     */
    public void showInformation() {
        System.out.println("=== USER INFORMATION ===");
        System.out.println("ID       : " + id);
        System.out.println("Full Name: " + name);
        System.out.println("Phone    : " + phone);
        System.out.println("Email    : " + email);
        System.out.println("Role     : " + getRole());
        System.out.println("Account  : " + (account != null ? account.getUserName() : "Unlinked"));
    }
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		if (name == null || name.isBlank())
            throw new IllegalArgumentException("Tên không được rỗng.");
        this.name = name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Account getAccount() {
		return account;
	}
	public void setAccount(Account account) {
		if (account == null)
            throw new IllegalArgumentException("Tài khoản không được null.");
        this.account = account;
	}
	@Override
	public String toString() {
		return "id=" + id + ", name=" + name + ", phone=" + phone + ", email=" + email + ", account=" + account ;
	}
	
}
