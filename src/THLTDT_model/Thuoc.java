package THLTDT_model;

public class Thuoc {

	private String maThuoc;
	private String tenThuoc;
	private String donViTinh;// Đơn vị tính (viên, lọ, hộp, ...)
	private double giaBan;
	private String danhMuc;

	public Thuoc(String maThuoc, String tenThuoc, String donViTinh, double giaBan, String danhMuc) {
		this.maThuoc = maThuoc;
		this.tenThuoc = tenThuoc;
		this.donViTinh = donViTinh;
		this.giaBan = giaBan;
		this.danhMuc = danhMuc;
	}

	public String getMaThuoc() {
		return maThuoc;
	}

	public void setMaThuoc(String maThuoc) {
		this.maThuoc = maThuoc;
	}

	public String getTenThuoc() {
		return tenThuoc;
	}

	public void setTenThuoc(String tenThuoc) {
		this.tenThuoc = tenThuoc;
	}

	public String getDonViTinh() {
		return donViTinh;
	}

	public void setDonViTinh(String donViTinh) {
		this.donViTinh = donViTinh;
	}

	public double getGiaBan() {
		return giaBan;
	}

	public void setGiaBan(double giaBan) {
		this.giaBan = giaBan;
	}

	public String getDanhMuc() {
		return danhMuc;
	}

	public void setDanhMuc(String danhMuc) {
		this.danhMuc = danhMuc;
	}

	@Override
	public String toString() {
		return String.format("[%s] %s - %.0f VNĐ/%s", maThuoc, tenThuoc, giaBan, donViTinh);
	}
}
