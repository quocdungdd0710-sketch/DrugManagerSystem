package THLTDT_model;

import THLTDT_observer.Observer;
import THLTDT_observer.Subject;

public class KhachHang implements Observer {
	private String maKhachHang;
	private String hoTen;
	private String soDienThoai;
	private String diaChi;
	private int tongDiemTichLuy;
	private LichSuMuaHang lichSuMuaHang;
	private String hangThanhVien;// Hạng thành viên: "THUONG", "BAC", "VANG", "KIM_CUONG", "HUYEN_THOAI

	public KhachHang(String maKhachHang, String hoTen, String soDienThoai, String diaChi, int tongDiemTichLuy,
			LichSuMuaHang lichSuMuaHang, String hangThanhVien) {
		super();
		this.maKhachHang = maKhachHang;
		this.hoTen = hoTen;
		this.soDienThoai = soDienThoai;
		this.diaChi = diaChi;
		this.tongDiemTichLuy = tongDiemTichLuy;
		this.lichSuMuaHang = new LichSuMuaHang(maKhachHang);
		this.hangThanhVien = hangThanhVien;
	}

	public KhachHang() {
		this.lichSuMuaHang = new LichSuMuaHang(" ");
		this.tongDiemTichLuy = 0;
		this.hangThanhVien = "THUONG";
	}

	public String getMaKhachHang() {
		return maKhachHang;
	}

	public void setMaKhachHang(String maKhachHang) {
		this.maKhachHang = maKhachHang;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getSoDienThoai() {
		return soDienThoai;
	}

	public void setSoDienThoai(String soDienThoai) {
		this.soDienThoai = soDienThoai;
	}

	public String getDiaChi() {
		return diaChi;
	}

	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}

	public int getTongDiemTichLuy() {
		return tongDiemTichLuy;
	}

	public void setTongDiemTichLuy(int tongDiemTichLuy) {
		this.tongDiemTichLuy = tongDiemTichLuy;
	}

	public String getHangThanhVien() {
		return hangThanhVien;
	}

	public LichSuMuaHang getLichSuMuaHang() {
		return lichSuMuaHang;
	}

	// ===== PHƯƠNG THỨC =====

	/*
	 * Cộng điểm tích lũy cho khách hàng và cập nhật hạng thành viên. Input :
	 * soDiem:số điểm cần cộng (> 0) Output: void: tongDiemTichLuy tăng thêm soDiem;
	 * hangThanhVien được cập nhật
	 */
	public void congDiem(int soDiem) {
		if (soDiem <= 0)
			return;
		this.tongDiemTichLuy += soDiem;
		capNhatHangThanhVien();
	}

	/*
	 * Trừ điểm khi khách hàng đổi điểm lấy ưu đãi. Input : soDiem: số điểm cần trừ
	 * (> 0 và <= tongDiemTichLuy) Output: boolean true nếu trừ thành công && false
	 * - nếu không đủ điểm
	 */
	public boolean truDiem(int soDiem) {
		if (soDiem <= 0 || soDiem > this.tongDiemTichLuy)
			return false;
		this.tongDiemTichLuy -= soDiem;
		capNhatHangThanhVien();
		return true;
	}

	/*
	 * Cập nhật hạng thành viên 0-99: THUONG; 100-299: BAC; 300-599: VANG; 600-899:
	 * KIM_CUONG >=900: HUYEN_THOAI Input : dùng tongDiemTichLuy hiện tại Output:
	 * hangThanhVien được cập nhật tương ứng
	 */
	public void capNhatHangThanhVien() {
		if (tongDiemTichLuy >= 900) {
			hangThanhVien = "HUYEN_THOAI";
		} else if (tongDiemTichLuy >= 600) {
			hangThanhVien = "KIM_CUONG";
		} else if (tongDiemTichLuy >= 300) {
			hangThanhVien = "VANG";
		} else if (tongDiemTichLuy >= 100) {
			hangThanhVien = "BAC";
		} else {
			hangThanhVien = "THUONG";
		}
	}

	/*
	 * Thêm đơn hàng vào lịch sử của khách hàng Input :donHang - đơn hàng đã thanh
	 * toán Output: void - đơn hàng được lưu vào lichSuMuaHang
	 */
	public void themVaoLichSu(DonHang donHang) {
		lichSuMuaHang.themDonHang(donHang);
	}

	public int getTongSoDonDaMua() {
		return lichSuMuaHang.getTongSoDon();
	}

	public String getTomTatDiem() {
		return String.format("Hạng: %s | Điểm: %d", hangThanhVien, tongDiemTichLuy);
	}

	// ===== OBSERVER PATTERN =====

	/*
	 * Được gọi tự động bởi DonHang (Subject) khi đơn hàng chuyển sang
	 * DA_THANH_TOAN. Hành động: lấy điểm từ đơn hàng vừa thanh toán, cộng điểm và
	 * lưu lịch sử. Input : subject - đối tượng DonHang vừa thanh toán (phải là
	 * instance của DonHang) Output: void - tongDiemTichLuy tăng; đơn hàng được lưu
	 * vào lịch sử
	 */
	@Override
	public void capNhat(Subject subject) {
		if (subject instanceof DonHang) {
			DonHang donHang = (DonHang) subject;
			if (donHang.getTrangThai() == DonHang.TrangThai.DA_THANH_TOAN) {
				// Cộng điểm từ đơn hàng vừa thanh toán
				congDiem(donHang.getDiemTichLuy());
				// Lưu vào lịch sử mua hàng
				themVaoLichSu(donHang);
				System.out.println("[Observer] KhachHang [" + maKhachHang + "] " + hoTen + " nhận "
						+ donHang.getDiemTichLuy() + " điểm từ đơn " + donHang.getMaDonHang() + ". Tổng điểm hiện tại: "
						+ tongDiemTichLuy + ". Hạng: " + hangThanhVien);
			}
		}
	}

	@Override
	public String toString() {
		return String.format("KhachHang{%s | %s | %s | %s}", maKhachHang, hoTen, soDienThoai, getTomTatDiem());
	}
}
