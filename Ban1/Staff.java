package Ban1;
/**
 * Lớp trừu tượng Staff – Lớp trung gian giữa User và các vị trí nhân viên cụ thể.
 *
 * Nguyên lý áp dụng:
 * - Inheritance: Kế thừa toàn bộ thuộc tính cơ bản (id, name, phone, email) từ User.
 * - Open/Closed: Dễ dàng mở rộng thêm các vị trí mới (ví dụ: Accountant - Kế toán) 
 * bằng cách kế thừa từ Employee mà không cần can thiệp vào code cũ.
 * - Abstraction: Giữ nguyên phương thức trừu tượng getRole() để ép các lớp con cụ thể định nghĩa.
 */
public abstract class Staff extends User {
	// Thuộc tính riêng biệt chỉ nhân viên mới có (Chức vụ/Vị trí công tác)
	protected String position;

    // ------------------------------------------------------------------ //
    //  Constructor (Được gọi từ các lớp con thông qua từ khóa super)
    // ------------------------------------------------------------------ //

	public Staff(String id, String name, String phone, String email, Account account, String position) {
		// Đẩy các thuộc tính cơ bản lên cho lớp cha User xử lý
				super(id, name, phone, email, account);
        
        if (position == null || position.isBlank())
            throw new IllegalArgumentException("Chức vụ của nhân viên không được để trống.");
        this.position = position;
    }

    // ------------------------------------------------------------------ //
    //  getRole() – Giữ nguyên tính trừu tượng để các lớp con tự triển khai
    // ------------------------------------------------------------------ //

    @Override
    public abstract String getRole();

    // ------------------------------------------------------------------ //
    //  Getters & Setters
    // ------------------------------------------------------------------ //

    public String getPosition() { 
        return position; 
    }

    public void setPosition(String position) {
        if (position == null || position.isBlank())
            throw new IllegalArgumentException("Chức vụ không được rỗng.");
        this.position = position;
    }
 
	
}
