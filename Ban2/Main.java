package Ban2;

import javax.swing.SwingUtilities;

public class Main {
	public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            // Khởi tạo kho với dữ liệu mẫu
            Warehouse kho = new Warehouse("KHO-01");
            kho.addMedicine(new Medicine("T001", "Paracetamol",
                    "Giảm đau, hạ sốt", "Uống 1 viên/lần",
                    "Buồn nôn nếu quá liều", 100, 5000), "Công ty Dược A");
            kho.addMedicine(new Medicine("T002", "Vitamin C",
                    "Tăng đề kháng", "Uống 1 viên/ngày",
                    "Không có", 200, 3000), "Công ty Dược B");
            kho.addMedicine(new Medicine("T003", "Amoxicillin",
                    "Kháng sinh", "Uống theo chỉ định bác sĩ",
                    "Dị ứng penicillin", 50, 15000), "Công ty Dược C");

            // Khởi tạo khách hàng
            Customer khachHang = new Customer("KH-001", "Nguyễn Văn A");

            // Khởi tạo View và Controller
            BuyMedicineView view = new BuyMedicineView();
            OrderConTroller controller = OrderConTroller.getInstance(view, kho);
            controller.init(khachHang);
        });
    }

}
