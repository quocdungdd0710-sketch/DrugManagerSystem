package THLTDT_pattern.strategy;

public class ThanhToanThe implements PhuongThucThanhToan {

	private String soThe; // 4 chữ số cuối thẻ (bảo mật)
	private String loaiThe; // "VISA", "MASTERCARD", "ATM"
	private String tenChuThe;

	public ThanhToanThe(String soThe, String loaiThe, String tenChuThe) {
		this.soThe = soThe;
		this.loaiThe = loaiThe;
		this.tenChuThe = tenChuThe;
	}

	public String getSoThe() {
		return soThe;
	}

	public String getLoaiThe() {
		return loaiThe;
	}

	public String getTenChuThe() {
		return tenChuThe;
	}

	@Override
	public boolean thanhToan(double soTien) {

		System.out.printf("[Thẻ %s] **** **** **** %s | %s – Quẹt thẻ %.0f VNĐ – Xác nhận thành công.%n", loaiThe,
				soThe, tenChuThe, soTien);
		return true;
	}

	@Override
	public String getTenPhuongThuc() {
		return "Thẻ " + loaiThe;
	}

	@Override
	public String getMoTa() {
		return String.format("Thẻ %s – ****%s – %s", loaiThe, soThe, tenChuThe);
	}
}
