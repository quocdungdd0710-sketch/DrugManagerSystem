package THLTDT_model;

public class ChiTietDonHang {
	private Thuoc thuoc;
	private int soLuong;
	private double donGia;

	public ChiTietDonHang(Thuoc thuoc, int soLuong, double donGia) {
		this.thuoc = thuoc;
		this.soLuong = soLuong;
		this.donGia = donGia;
	}

	public ChiTietDonHang(Thuoc thuoc, int soLuong) {
		this(thuoc, soLuong, thuoc.getGiaBan());
	}

	public Thuoc getThuoc() {
		return thuoc;
	}

	public void setThuoc(Thuoc thuoc) {
		this.thuoc = thuoc;
	}

	public int getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(int soLuong) {
		this.soLuong = soLuong;
	}

	public double getDonGia() {
		return donGia;
	}

	public void setDonGia(double donGia) {
		this.donGia = donGia;
	}

	public double tinhThanhTien() {
		return soLuong * donGia;
	}

	@Override
	public String toString() {
		return String.format("%s x%d = %.0f VNĐ", thuoc.getTenThuoc(), soLuong, tinhThanhTien());
	}

}
