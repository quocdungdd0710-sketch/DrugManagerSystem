package THLTDT_controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import THLTDT_model.ChiTietDonHang;
import THLTDT_model.DonHang;
import THLTDT_model.KhachHang;
import THLTDT_pattern.strategy.PhuongThucThanhToan;

public class DonHangController {

	private List<DonHang> danhSachDonHang;

	public DonHangController() {
		this.danhSachDonHang = new ArrayList<>();
	}

	public DonHang taoMoiDonHang(String maDonHang, KhachHang khachHang) {
		if (timDonHangTheoMa(maDonHang) != null)
			throw new IllegalArgumentException("Mã đơn hàng đã tồn tại: " + maDonHang);

		DonHang donHang = new DonHang(maDonHang);

		if (khachHang != null)
			donHang.dangKyObserver(khachHang);

		danhSachDonHang.add(donHang);
		System.out.println(
				"[DonHangCtrl] Tạo đơn " + maDonHang + (khachHang != null ? " cho " + khachHang.getHoTen() : ""));
		return donHang;
	}

	public DonHang timDonHangTheoMa(String maDonHang) {
		for (DonHang dh : danhSachDonHang) {
			if (dh.getMaDonHang().equals(maDonHang))
				return dh;
		}
		return null;
	}

	public List<DonHang> layTatCaDonHang() {
		return Collections.unmodifiableList(danhSachDonHang);
	}

	public List<DonHang> layDonHangTheoTrangThai(DonHang.TrangThai trangThai) {
		List<DonHang> ketQua = new ArrayList<>();
		for (DonHang dh : danhSachDonHang) {
			if (dh.getTrangThai() == trangThai)
				ketQua.add(dh);
		}
		return ketQua;
	}

	public double tinhTongDoanhThu() {
		double tong = 0;
		for (DonHang dh : danhSachDonHang) {
			if (dh.getTrangThai() == DonHang.TrangThai.DA_THANH_TOAN)
				tong += dh.tinhTongTien();
		}
		return tong;
	}

	/** In báo cáo tóm tắt tất cả đơn hàng. */
	public String taoBaoCaoDonHang() {
		StringBuilder sb = new StringBuilder();

		sb.append("     BÁO CÁO DANH SÁCH ĐƠN HÀNG    ");
		for (DonHang dh : danhSachDonHang) {
			sb.append("  ").append(dh).append("\n");
		}

		sb.append(String.format("  Tổng doanh thu đã thu: %.0f VNĐ%n", tinhTongDoanhThu()));

		return sb.toString();
	}

}
