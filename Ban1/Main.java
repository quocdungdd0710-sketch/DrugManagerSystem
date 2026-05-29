package Ban1;

import javax.swing.SwingUtilities;

public class Main {
	public static void main(String[] args) {
		// Khởi chạy ứng dụng đồ họa an toàn trong luồng Event Dispatch Thread của Swing
		SwingUtilities.invokeLater(() -> {

			// 1. Tạo thực thể màn hình Swing đồ họa trực quan
			ILoginView swingView = new LoginView();

			// 2. Nạp swingView mới vào bộ điều phối Controller (Dữ liệu AccountData vẫn giữ
			// nguyên)
			AccountConTroller.getInstance(swingView, AccountData.getInstance());

			// 3. Gọi hàm mở form giao diện hiển thị lên màn hình
			swingView.showForm();
		});
	}
}
