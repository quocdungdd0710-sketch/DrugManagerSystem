package THLTDT_model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LichSuMuaHang {
	private List<DonHang> danhSachDonHang;
	private String maKhachHang;

	public LichSuMuaHang(String maKhachHang) {
		super();
		this.maKhachHang = maKhachHang;
		this.danhSachDonHang = new ArrayList<>();
	}

	public String getMaKhachHang() {
		return maKhachHang;
	}

	public void setMaKhachHang(String maKhachHang) {
		this.maKhachHang = maKhachHang;
	}

	public List<DonHang> getDanhSachDonHang() {
		return Collections.unmodifiableList(danhSachDonHang);
	}

	// Thêm một đơn hàng vào lịch sử (chỉ nhận đơn DA_THANH_TOAN).
	public void themDonHang(DonHang donHang) {
		 if (donHang == null) {
		        throw new IllegalArgumentException("Đơn hàng không tồn tại!");
		    }

		    if (donHang.getTrangThai() != DonHang.TrangThai.DA_THANH_TOAN) {
		        throw new IllegalArgumentException("Đơn hàng chưa được thanh toán!");
		    }

		    if (danhSachDonHang.contains(donHang)) {
		        throw new IllegalArgumentException("Đơn hàng đã tồn tại trong lịch sử!");
		    }

		    danhSachDonHang.add(donHang);
	}

	public int getTongSoDon() {
		return danhSachDonHang.size();
	}

	/*
	 * Tính tổng chi tiêu của khách hàng qua tất cả các đơn. Input : Output: double
	 * - tổng tiền đã chi (>= 0)
	 */
	public double tinhTongChiTieu() {
		double tong = 0;
		for (DonHang dh : danhSachDonHang) {
			tong += dh.tinhTongTien();
		}
		return tong;
	}

	/**
	 * Tính tổng điểm tích lũy từ tất cả các đơn hàng. Input : Output:int - tổng số
	 * điểm đã tích lũy qua lịch sử (>= 0)
	 */
	public int tinhTongDiemLichSu() {
		int tong = 0;
		for (DonHang dh : danhSachDonHang) {
			tong += dh.getDiemTichLuy();
		}
		return tong;
	}

	/**
	 * Lọc lịch sử theo khoảng thời gian. Input : tuNgay - ngày bắt đầu , denNgay -
	 * ngày kết thúc Output: List<DonHang>
	 */
	public List<DonHang> locTheongayTao(LocalDateTime tuNgay, LocalDateTime denNgay) {
		List<DonHang> ketQua = new ArrayList<>();
		for (DonHang dh : danhSachDonHang) {
			LocalDateTime ngay = dh.getNgayTao();
			if (!ngay.isBefore(tuNgay) && !ngay.isAfter(denNgay)) {
				ketQua.add(dh);
			}
		}
		return ketQua;
	}

	/**
	 * Tìm đơn hàng theo mã đơn hàng. Input : maDonHang - chuỗi mã cần tìm Output:
	 * DonHang nếu tìm thấy
	 * 
	 * @return
	 */
	public DonHang timDonHangTheoMa(String maDonHang) {
		for (DonHang dh : danhSachDonHang) {
			if (dh.getMaDonHang().equals(maDonHang))
				return dh;
		}
		System.out.println("Không tìm thấy đơn hàng từ mã bạn cần!");
		return null;

	}

	/*
	 * Lấy đơn hàng gần nhất (mới nhất theo ngày tạo). Input : (không có) Output:
	 * DonHang mới nhất; null nếu lịch sử rỗng
	 */
	public DonHang getDonHangGanNhat() {
		if (danhSachDonHang.isEmpty())
			return null;
		DonHang gannhat = danhSachDonHang.get(0);
		for (DonHang dh : danhSachDonHang) {
			if (dh.getNgayTao().isAfter(gannhat.getNgayTao())) {
				gannhat = dh;
			}
		}
		return gannhat;
	}

	@Override
	public String toString() {
		return String.format("LịchSửMuaHàng[KH: %s | Tổng đơn: %d | Tổng chi tiêu: %.0f VNĐ]", maKhachHang,
				getTongSoDon(), tinhTongChiTieu());
	}
}
