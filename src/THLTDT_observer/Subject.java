package THLTDT_observer;

/*Interface Subject trong mẫu Observer Pattern.
 * Đại diện cho đối tượng được quan sát (DonHang sẽ implements interface này).
 * Khi trạng thái thay đổi (đơn hàng thanh toán thành công),
 * Subject thông báo cho tất cả Observer đã đăng ký.
 */
public interface Subject {

	/*
	 * Đăng ký một Observer vào danh sách lắng nghe. Input : observer - đối tượng
	 * Observer cần đăng ký (không null) Output: void - thêm observer vào danh sách
	 * nội bộ
	 */
	void dangKyObserver(Observer observer);

	/*
	 * Huỷ đăng ký một Observer khỏi danh sách lắng nghe. Input : observer - đối
	 * tượng Observer cần huỷ Output: void - xoá observer khỏi danh sách nội bộ (nếu
	 * tồn tại)
	 */
	void huyObserver(Observer observer);

	/*
	 * Thông báo cho tất cả Observer đã đăng ký về sự thay đổi trạng thái. Input :
	 * (không có) - lấy trạng thái hiện tại từ chính Subject Output: void - gọi
	 * update() trên từng observer trong danh sách
	 */
	void thongBao();
}
