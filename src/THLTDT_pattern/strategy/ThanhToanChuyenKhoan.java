package THLTDT_pattern.strategy;

public class ThanhToanChuyenKhoan implements PhuongThucThanhToan {

	private String soTaiKhoan;

	private String tenNganHang;

	public ThanhToanChuyenKhoan(String soTaiKhoan, String tenNganHang) {
		this.soTaiKhoan = soTaiKhoan;
		this.tenNganHang = tenNganHang;
	}

	public String getSoTaiKhoan() {
		return soTaiKhoan;
	}

	public void setSoTaiKhoan(String soTaiKhoan) {
		this.soTaiKhoan = soTaiKhoan;
	}

	public String getTenNganHang() {
		return tenNganHang;
	}

	public void setTenNganHang(String tenNganHang) {
		this.tenNganHang = tenNganHang;
	}

	@Override
	public boolean thanhToan(double soTien) {
		System.out.printf("[Chuyển khoản] TK %s (%s) chuyển %.0f VNĐ. Xác nhận thành công.%n", soTaiKhoan, tenNganHang,
				soTien);
		return true;
	}

	@Override
	public String getTenPhuongThuc() {
		return "Chuyển khoản ngân hàng";
	}
}
