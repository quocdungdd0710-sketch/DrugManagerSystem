package THLTDT_controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import THLTDT_model.DonHang;
import THLTDT_model.KhachHang;
import THLTDT_model.LichSuMuaHang;

public class LichSuController {

	private List<KhachHang> danhSachKhachHang;

	public LichSuController() {
		this.danhSachKhachHang = new ArrayList<>();
	}

	public LichSuController(List<KhachHang> danhSachKhachHang) {
		this.danhSachKhachHang = danhSachKhachHang != null ? danhSachKhachHang : new ArrayList<>();
	}

	/*
	 * Lấy toàn bộ lịch sử mua hàng của một khách hàng. Input : maKhachHang - mã
	 * khách hàng cần truy vấn Output: LichSuMuaHang của khách đó; null nếu không
	 * tìm thấy khách
	 */
	public LichSuMuaHang layLichSuMuaHang(String maKhachHang) {
		KhachHang kh = timKhachHangTheoMa(maKhachHang);
		if (kh == null)
			return null;
		return kh.getLichSuMuaHang();
	}

	/**
	 * Lấy danh sách đơn hàng trong lịch sử của khách. Input : maKhachHang - mã
	 * khách hàng Output: List<DonHang> - danh sách đơn ; null nếu không tìm thấy
	 * khách
	 */
	public List<DonHang> layDanhSachDonHang(String maKhachHang) {
		LichSuMuaHang ls = layLichSuMuaHang(maKhachHang);
		if (ls == null)
			return null;
		return ls.getDanhSachDonHang();
	}

	/*
	 * Lấy thông tin điểm tích lũy và hạng thành viên của khách hàng. Input :
	 * maKhachHang - mã khách hàng Output: String - "Hạng: X | Điểm: Y" nếu tìm
	 * thấy; thông báo lỗi nếu không có
	 */
	public String layThongTinDiem(String maKhachHang) {
		KhachHang kh = timKhachHangTheoMa(maKhachHang);
		if (kh == null)
			return "Không tìm thấy khách hàng: " + maKhachHang;
		return kh.getTomTatDiem();
	}

	/*
	 * Lấy tổng số điểm tích lũy của khách hàng. Input : maKhachHang - mã khách hàng
	 * Output: int - tổng điểm hiện tại; -1 nếu không tìm thấy khách hàng
	 */
	public int layTongDiem(String maKhachHang) {
		KhachHang kh = timKhachHangTheoMa(maKhachHang);
		if (kh == null)
			return -1;
		return kh.getTongDiemTichLuy();
	}

	/**
	 * Lọc lịch sử đơn hàng theo khoảng thời gian. Input : maKhachHang - mã khách;
	 * tuNgay - từ ngày; denNgay - đến ngày Output: List<DonHang> trong khoảng thời
	 * gian; null nếu không tìm thấy khách
	 */
	public List<DonHang> locDonHangTheoNgay(String maKhachHang, LocalDateTime tuNgay, LocalDateTime denNgay) {
		LichSuMuaHang ls = layLichSuMuaHang(maKhachHang);
		if (ls == null)
			return null;
		return ls.locTheongayTao(tuNgay, denNgay);
	}

	/*
	 * Tính tổng chi tiêu của khách hàng. Input : maKhachHang - mã khách hàng
	 * Output: double - tổng chi tiêu (VNĐ); -1 nếu không tìm thấy khách
	 */
	public double tinhTongChiTieu(String maKhachHang) {
		LichSuMuaHang ls = layLichSuMuaHang(maKhachHang);
		if (ls == null)
			return -1;
		return ls.tinhTongChiTieu();
	}

	/*
	 * Đổi điểm tích lũy lấy giảm giá. Input : maKhachHang - mã khách; soDiem - số
	 * điểm muốn đổi (> 0) Output: boolean - true nếu đổi thành công (đủ điểm);
	 * false nếu không đủ hoặc không tìm thấy
	 */
	public boolean doiDiem(String maKhachHang, int soDiem) {
		KhachHang kh = timKhachHangTheoMa(maKhachHang);
		if (kh == null)
			return false;
		return kh.truDiem(soDiem);
	}

	/*
	 * Đăng ký khách hàng vào hệ thống (thêm vào danh sách quản lý). Input :
	 * khachHang - đối tượng KhachHang mới (không null, mã không trùng) Output:
	 * boolean - true nếu thêm thành công; false nếu mã đã tồn tại
	 */
	public boolean dangKyKhachHang(KhachHang khachHang) {
		if (khachHang == null)
			return false;
		if (timKhachHangTheoMa(khachHang.getMaKhachHang()) != null)
			return false;
		danhSachKhachHang.add(khachHang);
		return true;
	}

	/*
	 * Tìm kiếm khách hàng theo mã. Input : maKhachHang - mã cần tìm Output:
	 * KhachHang nếu tìm thấy; null nếu không có
	 */
	public KhachHang timKhachHangTheoMa(String maKhachHang) {
		for (KhachHang kh : danhSachKhachHang) {
			if (kh.getMaKhachHang().equals(maKhachHang))
				return kh;
		}
		return null;
	}

	/*
	 * Lấy danh sách tất cả khách hàng trong hệ thống. Input : (không có) Output:
	 * List<KhachHang>
	 */
	public List<KhachHang> layTatCaKhachHang() {
		return new ArrayList<>(danhSachKhachHang);
	}

	// Tạo báo cáo của một khách hàng.
	public String taoBaoCaoKhachHang(String maKhachHang) {
		KhachHang kh = timKhachHangTheoMa(maKhachHang);
		if (kh == null)
			return "Không tìm thấy khách hàng: " + maKhachHang;

		LichSuMuaHang ls = kh.getLichSuMuaHang();
		StringBuilder sb = new StringBuilder();
		sb.append("=== BÁO CÁO KHÁCH HÀNG ===\n");
		sb.append("Tên: ").append(kh.getHoTen()).append("\n");
		sb.append("SĐT: ").append(kh.getSoDienThoai()).append("\n");
		sb.append("Hạng: ").append(kh.getHangThanhVien()).append("\n");
		sb.append("Điểm tích lũy: ").append(kh.getTongDiemTichLuy()).append("\n");
		sb.append("Tổng đơn hàng: ").append(ls.getTongSoDon()).append("\n");
		sb.append(String.format("Tổng chi tiêu: %.0f VNĐ\n", ls.tinhTongChiTieu()));
		return sb.toString();
	}
}
