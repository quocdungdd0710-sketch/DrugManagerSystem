package THLTDT_pattern.strategy;

public class ThanhToanViMoMo implements PhuongThucThanhToan {

	private String soDienThoai;

	private String maGiaoDich;

	public ThanhToanViMoMo(String soDienThoai) {
		this.soDienThoai = soDienThoai;
		this.maGiaoDich = "";
	}

	public String getSoDienThoai() {
		return soDienThoai;
	}

	public String getMaGiaoDich() {
		return maGiaoDich;
	}

	@Override
	public boolean thanhToan(double soTien) {

		maGiaoDich = "MM" + System.currentTimeMillis();
		System.out.printf("[Ví MoMo] SĐT %s – Thanh toán %.0f VNĐ – Mã GD: %s – Thành công.%n", soDienThoai, soTien,
				maGiaoDich);
		return true;
	}

	@Override
	public String getTenPhuongThuc() {
		return "Ví điện tử MoMo";
	}

	@Override
	public String getMoTa() {
		return String.format("MoMo – SĐT: %s | Mã GD: %s", soDienThoai,
				maGiaoDich.isEmpty() ? "chưa thanh toán" : maGiaoDich);
	}
}
