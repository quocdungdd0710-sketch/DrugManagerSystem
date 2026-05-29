package Ban1;
/**
 * Lớp QuanTriVien – kế thừa NhanVien.
 *
 * Nguyên lý áp dụng:
 *  - Principle of Least Privilege: Chỉ QuanTriVien mới được gọi
 *    các phương thức quản trị. Controller kiểm tra role trước khi cấp quyền.
 *  - Single Responsibility: Chỉ chứa nghiệp vụ quản trị hệ thống.
 */
public class Administrator extends Staff {
	/**
	 * There are constructor used for initialize an Administrator  . 
	 * This method consist of 5 parameters : id , name , phone , email , account
	 * @param id : the number of the user
	 * @param  name : the name of the user
	 * @param phone : the phone number of the user
	 * @param email : the user's email address
	 * @param account : the account of the user
	 */
	public Administrator(String id, String name, String phone, String email, Account account) {
		super(id, name, phone, email, account, "Quản trị viên");
		// TODO Auto-generated constructor stub
	}
	/**
	 * Open the database management interface for the pharmaceutical industry: allowing users to add new drug products, update drug prices, or hide drugs that have been discontinued.
	 */
	public void manageMedicine() {
		
	}
	/**
	 * Inventory management: Monitoring inventory levels for each drug category, creating restocking orders when drug levels reach minimum, and updating drug expiration dates.
	 */
	public void manageInventory() {
		
	}
	/**
	 * View, review, cancel, or export sales reports from all order invoices for all customers across all store locations.
	 */
	public void manageOrders() {
		
	}
	@Override
	public String getRole() {
		// TODO Auto-generated method stub
		return Account.ROLE_ADMINISTRATOR;
	}

}
