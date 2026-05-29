package THLTDT_observer;

/**
 * Interface Observer trong mẫu Observer Pattern.Các lớp muốn nhận thông báo từ
 * Subject phải implements interface này. KhachHang implements Observer để tự
 * động tích điểm khi đơn hàngđược thanh toán thành công.
 */
public interface Observer {

	/*
	 * Được gọi tự động khi Subject thay đổi trạng thái. Input : subject - đối tượng
	 * Subject vừa thay đổi (để lấy dữ liệu cập nhật) Output: void - thực hiện hành
	 * động phản ứng (tích điểm, ..)
	 */
	void capNhat(Subject subject);
}
