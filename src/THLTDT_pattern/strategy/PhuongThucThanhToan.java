package THLTDT_pattern.strategy;

public interface PhuongThucThanhToan {

	boolean thanhToan(double soTien);

	String getTenPhuongThuc();

	default String getMoTa() {
		return getTenPhuongThuc();
	}
}
