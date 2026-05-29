package THLTDT_model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import THLTDT_observer.Observer;
import THLTDT_observer.Subject;
import THLTDT_pattern.strategy.PhuongThucThanhToan;

public class DonHang implements Subject {

	public enum TrangThai {
		CHO_XAC_NHAN, // Đơn mới tạo, chờ xác nhận
		DANG_XU_LY, // Đang được xử lý
		DA_THANH_TOAN, // Đã thanh toán thành công
		DA_HUY // Đã bị huỷ
	}

	private String maDonHang;

	private LocalDateTime ngayTao;

	private TrangThai trangThai;

	private List<ChiTietDonHang> danhSachChiTiet;

	private int diemTichLuy;

	/** Phương thức thanh toán đã sử dụng ("TIENMAT", "CHUYENKHOAN", "CARD", ...) */
	private String phuongThucThanhToan;

	private String ghiChu;

	private List<Observer> danhSachObserver;

	public DonHang(String maDonHang) {
		this.maDonHang = maDonHang;
		this.ngayTao = LocalDateTime.now();
		this.trangThai = TrangThai.CHO_XAC_NHAN;
		this.danhSachChiTiet = new ArrayList<>();
		this.danhSachObserver = new ArrayList<>();
		this.diemTichLuy = 0;
		this.ghiChu = "";
	}

	public String getMaDonHang() {
		return maDonHang;
	}

	public void setMaDonHang(String maDonHang) {
		this.maDonHang = maDonHang;
	}

	public LocalDateTime getNgayTao() {
		return ngayTao;
	}

	public void setNgayTao(LocalDateTime ngayTao) {
		this.ngayTao = ngayTao;
	}

	public TrangThai getTrangThai() {
		return trangThai;
	}

	public int getDiemTichLuy() {
		return diemTichLuy;
	}

	public void setDiemTichLuy(int diemTichLuy) {
		this.diemTichLuy = diemTichLuy;
	}

	public String getGhiChu() {
		return ghiChu;
	}

	public void setGhiChu(String ghiChu) {
		this.ghiChu = ghiChu;
	}

	public List<ChiTietDonHang> getDanhSachChiTiet() {
		return danhSachChiTiet;
	}

	public void setPhuongThucThanhToan(String string) {
		this.phuongThucThanhToan = string;
	}

	public String getPhuongThucThanhToan() {
		return phuongThucThanhToan;
	}

	/*
	 * Thêm sản phẩm vào đơn hàng. thêm khi đơn hàng đang ở trạng thái CHO_XAC_NHAN
	 * hoặc DANG_XU_LY. Input : chiTiet - đối tượng ChiTietDonHang hợp lệ Output:
	 * void - thêm vào danhSachChiTiet;
	 */
	public void themSanPham(ChiTietDonHang sanPham) {
		if (trangThai == TrangThai.DA_THANH_TOAN || trangThai == TrangThai.DA_HUY) {
			throw new IllegalStateException("Không thể thêm sản phẩm vào đơn hàng có trạng thái: " + trangThai);
		}
		if (sanPham == null)
			throw new IllegalArgumentException("Không có sản phẩm để thêm!");
		danhSachChiTiet.add(sanPham);
	}

	// Xoá một chi tiết sản phẩm khỏi đơn hàng

	public ChiTietDonHang xoaSanPham(int sanPham) {
		if (trangThai == TrangThai.DA_THANH_TOAN || trangThai == TrangThai.DA_HUY) {
			throw new IllegalStateException("Không thể xoá sản phẩm khỏi đơn hàng đã đóng.");
		}
		return danhSachChiTiet.remove(sanPham);
	}

	// Tính tổng tiền của đơn hàng (chưa trừ điểm).

	public double tinhTongTien() {
		double tong = 0;
		for (ChiTietDonHang ct : danhSachChiTiet) {
			tong += ct.tinhThanhTien();
		}
		return tong;
	}

	/*
	 * Tính điểm tích lũy được cộng từ đơn hàng này. Quy tắc: cứ mỗi 1000 VNĐ được 1
	 * điểm. Input : dùng tổng tiền của đơn Output: int - số điểm tính được (>= 0)
	 */
	public int tinhDiemTichLuy() {
		return (int) (tinhTongTien() / 1000);
	}

	/*
	 * Cập nhật trạng thái đơn hàng và thông báo Observer. Nếu chuyển sang
	 * DA_THANH_TOAN: tự động tính diemTichLuy rồi thông báo. Input :
	 * trangThaiMoi-trạng thái mới hợp lệ Output: void - cập nhật trangThai; nếu
	 * DA_THANH_TOAN thì thông báo Observer
	 */
	public void capNhatTrangThai(TrangThai trangThaiMoi) {
		if (trangThaiMoi == null)
			throw new IllegalArgumentException("Không thể tích điểm!");
		this.trangThai = trangThaiMoi;
		if (trangThaiMoi == TrangThai.DA_THANH_TOAN) {
			this.diemTichLuy = tinhDiemTichLuy();
			thongBao();// Observer Pattern - thông báo tích điểm & cập nhật kho
			System.out.println("Đã tích điểm thành công!");
		}
	}

	/*
	 * Huỷ đơn hàng nếu chưa thanh toán. Input : lyDo - lý do huỷ (có thể rỗng)
	 * Output: void - trangThai = DA_HUY;
	 */
	public void huyDonHang(String lyDo) {
		this.trangThai = TrangThai.DA_HUY;
		this.ghiChu = "ĐÃ HUỶ: " + lyDo;
		System.out.println(" Đơn hàng đã hủy!");
	}

	/*
	 * Kiểm tra đơn hàng có rỗng không - true nếu danhSachChiTiet rỗng
	 */
	public boolean isDonHangRong() {
		return danhSachChiTiet.isEmpty();
	}

	/*
	 * Trả về ngày tạo đơn hàng theo định dạng dd/MM/yyyy HH:mm. Output: String -
	 * chuỗi ngày giờ đã định dạng
	 */
	public String getNgayTaoFormatted() {
		return ngayTao.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
	}

	// ===== OBSERVER PATTERN - Subject =====

	@Override
	public void dangKyObserver(Observer observer) {
		if (observer != null && !danhSachObserver.contains(observer)) {
			danhSachObserver.add(observer);
		}
	}

	@Override
	public void huyObserver(Observer observer) {
		danhSachObserver.remove(observer);
	}

	@Override
	public void thongBao() {
		for (Observer obs : danhSachObserver) {
			obs.capNhat(this);
		}
	}

}
