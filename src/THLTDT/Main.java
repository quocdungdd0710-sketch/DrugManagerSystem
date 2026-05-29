package THLTDT;

import THLTDT_controller.LichSuController;
import THLTDT_model.*;
import THLTDT_view.LichSuView;

public class Main {

	public static void main(String[] args) {

		System.out.println("  MODULE: LỊCH SỬ MUA HÀNG & TÍCH ĐIỂM - DEMO TEST   ");

		System.out.println("TẠO KHÁCH HÀNG & THUỐC");
		// Khởi tạo Controller - trung tâm quản lý toàn bộ nghiệp vụ
		LichSuController controller = new LichSuController();

		// Tạo khách hàng mới, điểm ban đầu = 0, hạng = THUONG
		KhachHang kh1 = new KhachHang("KH001", "Phan Thanh Thiên", "0901234567", "Bến Tre", 0, null, "THUONG");
		KhachHang kh2 = new KhachHang("KH002", "Trần Quốc Dũng", "0987654321", "Bà Rịa - Vũng Tàu", 0, null, "THUONG");

		// Đăng ký khách hàng vào hệ thống (trả về true = thành công)
		System.out.println("Đăng ký KH001: " + controller.dangKyKhachHang(kh1)); // true
		System.out.println("Đăng ký KH002: " + controller.dangKyKhachHang(kh2)); // true
		System.out.println("Đã tạo: " + kh1);
		System.out.println("Đã tạo: " + kh2);

		// Tạo 4 loại thuốc (mã, tên, đơn vị, giá/viên, danh mục)
		Thuoc t1 = new Thuoc("T001", "Paracetamol 500mg", "viên", 2_000, "Giảm đau - hạ sốt");
		Thuoc t2 = new Thuoc("T002", "Amoxicillin 500mg", "viên", 5_000, "Kháng sinh");
		Thuoc t3 = new Thuoc("T003", "Vitamin C 1000mg", "viên", 3_000, "Vitamin C");
		Thuoc t4 = new Thuoc("T004", "Omeprazole 20mg", "viên", 4_500, "Dạ dày");
		System.out.println("\nDanh sách thuốc:");
		System.out.println("  " + t1);
		System.out.println("  " + t2);
		System.out.println("  " + t3);
		System.out.println("  " + t4);

		// SECTION 2: Đơn hàng 1 - Thanh toán tiền mặt
		// Kiểm tra: Observer tự động cộng điểm + lưu lịch sử khi DA_THANH_TOAN

		System.out.println("======================================");
		System.out.println("  ĐƠN HÀNG 1 - TIỀN MẶT (KH001)");

		DonHang dh1 = new DonHang("DH001");
		dh1.setPhuongThucThanhToan("TIENMAT");

		// Đăng ký kh1 làm Observer của dh1
		// → Khi dh1 thanh toán, kh1.capNhat() tự động được gọi
		dh1.dangKyObserver(kh1);

		// Thêm sản phẩm: 20 viên Paracetamol (20 × 2000 = 40.000đ)
		// 10 viên Vitamin C (10 × 3000 = 30.000đ)
		// Tổng = 70.000đ → điểm = 70.000 / 1000 = 70 điểm
		dh1.themSanPham(new ChiTietDonHang(t1, 20));
		dh1.themSanPham(new ChiTietDonHang(t3, 10));
		System.out.printf("Tổng tiền DH001: %.0f VNĐ ", dh1.tinhTongTien(), dh1.tinhDiemTichLuy());

		// Thanh toán → Observer Pattern kích hoạt → kh1 nhận điểm
		System.out.println("[ACTION] Thanh toán DH001...");
		dh1.capNhatTrangThai(DonHang.TrangThai.DA_THANH_TOAN);
		System.out.println("Điểm KH001 sau DH001: " + controller.layTongDiem("KH001")); // 70

		System.out.println("=============================================");
		System.out.println(" ĐƠN HÀNG 2 - CHUYỂN KHOẢN (KH001)");

		DonHang dh2 = new DonHang("DH002");
		dh2.setPhuongThucThanhToan("CHUYENKHOAN");
		dh2.dangKyObserver(kh1); // kh1 vẫn là Observer

		// 14 viên Amoxicillin (14 × 5000 = 70.000đ)
		// 30 viên Omeprazole (30 × 4500 = 135.000đ)
		// Tổng = 205.000đ → 205 điểm
		dh2.themSanPham(new ChiTietDonHang(t2, 14));
		dh2.themSanPham(new ChiTietDonHang(t4, 30));
		System.out.printf("Tổng tiền DH002: %.0f VNĐ", dh2.tinhTongTien(), dh2.tinhDiemTichLuy());

		System.out.println("[ACTION] Thanh toán DH002...");
		dh2.capNhatTrangThai(DonHang.TrangThai.DA_THANH_TOAN);
		// Sau 2 đơn: 70 + 205 = 275 điểm → hạng BAC (100-299)
		System.out.println("Điểm KH001 sau DH002: " + controller.layTongDiem("KH001")); // 275

		System.out.println("===================================");

		System.out.println(" BÁO CÁO QUA CONTROLLER");

		System.out.println("Tổng điểm KH001   : " + controller.layTongDiem("KH001"));
		System.out.println("Thông tin điểm    : " + controller.layThongTinDiem("KH001"));
		System.out.printf("Tổng chi tiêu     : %.0f VNĐ%n", controller.tinhTongChiTieu("KH001"));
		System.out.println("Tổng số đơn hàng  : " + kh1.getTongSoDonDaMua()); // 2
		System.out.println();
		System.out.println(controller.taoBaoCaoKhachHang("KH001"));

		System.out.println("===================================");
		System.out.println(" ĐỔI ĐIỂM HỢP LỆ");

		int diemTruoc = controller.layTongDiem("KH001");
		System.out.println("Điểm trước khi đổi: " + diemTruoc);

		boolean doiOk = controller.doiDiem("KH001", 100); // đổi 100 điểm
		System.out.println("Đổi 100 điểm: " + (doiOk ? "Thành công" : "Thất bại(không đủ điểm)"));
		System.out.println("Điểm sau khi đổi : " + controller.layTongDiem("KH001")); // giảm 100

		System.out.println("===================================");

		System.out.println(" NGOẠI LỆ - ĐỔI ĐIỂM QUÁ MỨC");

		int diemHienTai = controller.layTongDiem("KH001");
		boolean doiFail = controller.doiDiem("KH001", 99999); // vượt quá điểm hiện có
		System.out.println("Đổi 99999 điểm → " + (doiFail ? "Thành công" : "Thất bại(không đủ điểm)"));

		System.out.println("===================================");
		System.out.println("NGOẠI LỆ - THÊM SP VÀO ĐƠN ĐÃ THANH TOÁN");

		try {
			// dh1 đã ở trạng thái DA_THANH_TOAN → không thể thêm nữa
			dh1.themSanPham(new ChiTietDonHang(t2, 5));
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
		System.out.println("===================================");
		System.out.println(" NGOẠI LỆ - HUỶ ĐƠN HÀNG");

		DonHang dhHuy = new DonHang("DH_HUY");
		dhHuy.dangKyObserver(kh1);
		dhHuy.themSanPham(new ChiTietDonHang(t1, 10));

		int diemTruocHuy = controller.layTongDiem("KH001");
		dhHuy.huyDonHang("Khách đổi ý");

		System.out.println("===================================");
		System.out.println(" NGOẠI LỆ - ĐĂNG KÝ KH TRÙNG MÃ");

		// đăng ký lại KH001 (đã tồn tại)
		boolean trung = controller.dangKyKhachHang(kh1);
		System.out.println("Đăng ký lại KH001 " + (trung ? "BUG" : "Thất bại(Khach Hang đã tồn tại)"));

		System.out.println("===================================");

		System.out.println("ĐƠN HÀNG RỖNG (KHÔNG CÓ SP)");

		DonHang dhRong = new DonHang("DH_RONG");
		System.out.println("Đơn rỗng? " + dhRong.isDonHangRong()); // true
		System.out.println("Tổng tiền đơn rỗng: " + dhRong.tinhTongTien()); // 0.0
		System.out.println("Điểm tích lũy đơn rỗng: " + dhRong.tinhDiemTichLuy()); // 0

	}
}