package Ban2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
/**
 * ═══════════════════════════════════════════════════════════════════════
 * NhatKyKho – Thực thể ghi vết lịch sử biến động kho (MVC Model / Audit Log)
 * ═══════════════════════════════════════════════════════════════════════
 *
 * VAI TRÒ TRONG KIẾN TRÚC:
 * - Thuộc tầng Model, đóng vai trò như một biên bản kiểm toán (Audit Trail).
 * - Lưu trữ vĩnh viễn thông tin: Ai/Cái gì đã làm tăng/giảm số lượng thuốc trong kho.
 *
 * NGUYÊN LÝ OOP ÁP DỤNG:
 * - Immutable (Bất biến tuyệt đối): Tất cả các thuộc tính đều là 'final'. Một khi dòng nhật ký
 * đã được ghi xuống, cấm bất kỳ ai, bất kỳ hàm nào có thể sửa đổi dữ liệu quá khứ.
 * - Fail-fast (Chặn lỗi nghiệp vụ): Kiểm tra tính logic của loại phiếu nhập/xuất ngay khi tạo.
 */
public class WarehouseDiary {
	// ── Hằng số định nghĩa loại nghiệp vụ kho ─────────────────────────
    public static final String LOAI_NHAP = "NHAP";
    public static final String LOAI_XUAT = "XUAT";
    /** Định dạng ngày giờ hiển thị theo chuẩn Việt Nam */
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
 // ── Thuộc tính bất biến (final) ───────────────────────────────────
    private final String logId;
    private final String type;           // Chỉ nhận giá trị: "NHAP" hoặc "XUAT"
    private final LocalDateTime date;    // Thời điểm phát sinh giao dịch kho
    private final int quantity;          // Số lượng biến động (Phải > 0)
    private final String supplierName;     // Tên nhà cung cấp (Khi nhập) hoặc Lý do xuất (Khi xuất)
    private final Medicine medicine;        // Thực thể thuốc bị biến động 
    
	public WarehouseDiary(String logId, String type, int quantity, String supplierName,
			Medicine medicine) {
		if (logId == null || logId.isBlank())
            throw new IllegalArgumentException("LỖI: Mã nhật ký kho (logId) không được trống.");
        if (quantity <= 0)
            throw new IllegalArgumentException("LỖI: Số lượng biến động kho phải lớn hơn 0.");
        if (medicine == null)
            throw new IllegalArgumentException("LỖI: Thực thể thuốc liên kết không được phép null.");
        
        // Kiểm tra tính hợp lệ của loại nghiệp vụ kho 
        if (!LOAI_NHAP.equals(type) && !LOAI_XUAT.equals(type))
            throw new IllegalArgumentException("LỖI: Loại nghiệp vụ phải là NHAP hoặc XUAT.");

        // Chặt chẽ nghiệp vụ: Nếu nhập kho thì nên biết nhập từ ai
        if (LOAI_NHAP.equals(type) && (supplierName == null || supplierName.isBlank())) {
        	throw new IllegalArgumentException("LỖI: Nghiệp vụ NHẬP KHO yêu cầu phải có tên Nhà Cung Cấp.");
        }
		this.logId = logId;
		this.type = type;
		this.date = LocalDateTime.now();
		this.quantity = quantity;
		this.supplierName = supplierName;
		this.medicine = medicine;
	}
	
	public static String getLoaiNhap() {
		return LOAI_NHAP;
	}

	public static String getLoaiXuat() {
		return LOAI_XUAT;
	}

	public static DateTimeFormatter getFmt() {
		return FMT;
	}

	public String getLogId() {
		return logId;
	}

	public String getType() {
		return type;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public int getQuantity() {
		return quantity;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public Medicine getMedicine() {
		return medicine;
	}

	public void record() {
        String doiTuongLienQuan = (LOAI_NHAP.equals(type)) ? "Nhà cung cấp: " : "Lý do xuất: ";
        System.out.printf("[%s] %s | %s%s | SL: %d | Thuốc: %s%n",
                type, date.format(FMT), doiTuongLienQuan,
                supplierName != null ? supplierName : "—", quantity, medicine.getMedicineName());
    }

    // ═══════════════════════════════════════════════════════════════════
    //  2. HÀM HỆ THỐNG: toString() dùng để Lập trình viên Debug kiểm tra lỗi nhanh
    // ═══════════════════════════════════════════════════════════════════
    @Override
    public String toString() {
        return String.format("NhatKyKho{logId='%s', type='%s', date=%s, quantity=%d, medicine='%s'}",
                logId, type, date.format(FMT), quantity, medicine.getMedicineName());
    }
}