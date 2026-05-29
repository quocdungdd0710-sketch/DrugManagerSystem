package Ban1;

import java.util.ArrayList;
import java.util.List;

/**
 * Lớp Pharmacist – Đại diện cho đối tượng Dược sĩ, kế thừa trực tiếp từ Employee.
 *
 * Nguyên lý áp dụng:
 * - Single Responsibility Principle: Chỉ tập trung giải quyết các nghiệp vụ liên quan 
 * đến chuyên môn ngành dược (tư vấn, gợi ý thuốc, kiểm tra tương tác thuốc).
 * - Polymorphism (Đa hình): getRole() trả về chính xác chuỗi định danh quyền Dược sĩ.
 */
public class Pharmacist extends Staff {
	/**
	 * There are constructor used for initialize a Pharmacist . 
	 * This method consist of 5 parameters : id , name , phone , email , account
	 * @param id : the number of the user
	 * @param  name : the name of the user
	 * @param phone : the phone number of the user
	 * @param email : the user's email address
	 * @param account : the account of the user
	 */
	public Pharmacist(String id, String name, String phone, String email, Account account, String position) {
        super(id, name, phone, email, account, position);
    }
	@Override
    public String getRole() {
        // Khớp với hằng số quyền ROLE_PHARMACIST tiếng Anh trong lớp Account
        return Account.ROLE_PHARMACIST;
    }
	
	

}
