package Ban2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║                        LỚP KHO (INVENTORY MODEL)                     ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 * - MÔ TẢ: Đóng vai trò là "Tổng kho trung gian" thuộc tầng Model. Chịu trách nhiệm
 * quản lý tập hợp toàn bộ danh sách thuốc trên RAM, điều phối việc tăng/giảm tồn kho
 * và tự động đứng ra làm đầu mối lập biên bản 'NhatKyKho' mỗi khi có biến động.
 * - NGƯỜI THỰC THI ĐIỀU HƯỚNG: Nhân viên kho, Dược sĩ, hoặc Hệ thống bán lẻ tự động.
 */
public class Warehouse {
	private final String inventoryId;
    private final List<Medicine> medicineList;
    private final List<WarehouseDiary> diary;
    private int logCounter = 0; // Bộ đếm tự động tăng để sinh mã Log không trùng lặp
    /**
	 * There are constructor used for initialize a Warehouse. This method consist of 2 parameters : inventoryId ,  medicineList
	 * @param inventoryId  : the id of the inventory
	 * @param medicinelist  : the list of the medicine
	 */
    public Warehouse(String inventoryId) {
        if (inventoryId == null || inventoryId.isBlank()) {
            throw new IllegalArgumentException("LỖI: Mã kho (inventoryId) không được trống.");
        }
        this.inventoryId = inventoryId;
        this.medicineList = new ArrayList<>();
        this.diary = new ArrayList<>();
    }
    

	
	/**
     * LUỒNG NGHIỆP VỤ 1: Thực hiện nghiệp vụ nhập kho (addStock).
     * Nếu thuốc đã có trong danh sách, hệ thống sẽ tự động cộng dồn số lượng.
     * Nếu là thuốc mới hoàn toàn, hệ thống sẽ nạp vào danh sách quản lý.
     *
     * @param thuoc Đối tượng thuốc cần nhập kho
     * @param nhaCungCap Tên đơn vị cung cấp (Bắt buộc phải điền thông tin)
     */
	/** Thêm thuốc mới vào kho. */
    public void addMedicine(Medicine medicine, String supplierName) {
        if (medicine == null) throw new IllegalArgumentException("Thuốc không được null.");
        medicineList.add(medicine);
        ghi(WarehouseDiary.LOAI_NHAP, medicine.getQuantity(), supplierName, medicine);
    }
	 /**
     * Xuất thuốc khỏi kho khi có đơn hàng.
     * @throws IllegalArgumentException nếu không đủ tồn kho
     */
    public void removeMedicine(Medicine medicine, int quantity) {
        if (medicine == null) throw new IllegalArgumentException("Thuốc không được null.");
        medicine.reduceQuantity(quantity);   // reduceQuantity tự validate
        ghi(WarehouseDiary.LOAI_XUAT, quantity, null, medicine);
    }
    /** 
     * Tìm kiếm một đối tượng thuốc dựa trên mã định danh.
     * Sử dụng Optional để tránh lỗi NullPointerException (lỗi crash app kinh điển).
     */
    public Optional<Medicine> findById(String medicineId) {
        return medicineList.stream()
                .filter(t -> t.getMedicineId().equals(medicineId))
                .findFirst();
    }

    /**
     * LUỒNG NGHIỆP VỤ 4: Kiểm tra nhanh năng lực đáp ứng của kho (checkStock).
     * Trả về true nếu thuốc tồn tại và số lượng còn lại lớn hơn hoặc bằng số lượng yêu cầu.
     */
    public boolean checkStock(String medicineId, int quantity) {
        return findById(medicineId)
                .map(t -> t.getQuantity() >= quantity)
                .orElse(false);
    }
    public  List<Medicine>    getMedicineList() { return Collections.unmodifiableList(medicineList); }
    public List<WarehouseDiary> getDiary()       { return Collections.unmodifiableList(diary); }
    public String          getInventoryId()  { return inventoryId; }
    /**
     * Generate and return a complete list of all pharmaceutical items currently managed in the warehouse.
     * @return
     */
	@Override
	public String toString() {
		return "inventoryId=" + inventoryId + ", medicineList=" + medicineList + "]";
	}
    private void ghi(String type, int qty, String thongTinLienQuan, Medicine medicine) {
        // Sinh mã Log tự động theo cấu trúc: [Mã Kho]-LOG-[Số Tăng Dần]
        String logId = this.inventoryId + "-LOG-" + (++logCounter);
        
        // Khởi tạo dòng nhật ký bất biến
        WarehouseDiary log = new WarehouseDiary(logId, type, qty, thongTinLienQuan, medicine);
        
        // Lưu vào bộ nhớ lịch sử của kho
        diary.add(log);
        
        // Kích hoạt hàm in/chốt sổ lịch sử
        log.record();
    }



}
