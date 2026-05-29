package model;


public class Thuoc {
    // Các thuộc tính chính xác theo sơ đồ StarUML của bạn
    private String medicineId;
    private String medicineName;
    private String ingredients;
    private String usage;
    private String usageInstructions;
    private double price;

    // 1. Constructor không tham số
    public Thuoc() {}

    // 2. Constructor đầy đủ tham số
    public Thuoc(String medicineId, String medicineName, String ingredients, String usage, String usageInstructions, double price) {
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.ingredients = ingredients;
        this.usage = usage;
        this.usageInstructions = usageInstructions;
        this.price = price;
    }

    // 3. Các phương thức Getter và Setter
    public String getMedicineId() { return medicineId; }
    public void setMedicineId(String medicineId) { this.medicineId = medicineId; }

    public String getMedicineName() { return medicineName; }
    public void setMedicineName(String medicineName) { this.medicineName = medicineName; }

    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }

    public String getUsage() { return usage; }
    public void setUsage(String usage) { this.usage = usage; }

    public String getUsageInstructions() { return usageInstructions; }
    public void setUsageInstructions(String usageInstructions) { this.usageInstructions = usageInstructions; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    // 4. Các phương thức xử lý nghiệp vụ (Khai báo và mô tả chi tiết In/Out)

    /**
     * Hiển thị thông tin chi tiết của thuốc lên giao diện.
     * @return Chuỗi văn bản chứa toàn bộ thông tin định dạng đẹp của thuốc.
     */
    public String displayDetails() {
        // Miêu tả: Gộp các trường dữ liệu thành một chuỗi văn bản hoàn chỉnh để hiển thị trên View.
     
        return "Thuốc: " + medicineName + " - Hoạt chất: " + ingredients;
    }

    /**
     * Cập nhật số lượng của thuốc khi có biến động kho.
     * @param quantity Số lượng thay đổi (dương nếu nhập, âm nếu xuất).
     */
    public void updateQuantity(int quantity) {
        // Miêu tả: Nhận số lượng từ nghiệp vụ kho để thay đổi trực tiếp số lượng tồn trên hệ thống.

    }

    /**
     * Cập nhật giá bán mới cho thuốc.
     * @param price Giá tiền mới cần thay đổi.
     */
    public void updatePrice(double price) {
        // Miêu tả: Thay đổi thuộc tính giá bán nội tại của thuốc khi có chính sách điều chỉnh giá.

    }

    /**
     * Kiểm tra số lượng tồn kho của thuốc này.
     * @return Số lượng còn lại trong hệ thống.
     */
    public int getStockQuantity() {
        // Miêu tả: Truy vấn trực tiếp vào database hoặc danh sách kiểm kê để lấy số lượng tồn thực tế.
  
        return 0;
    }

    /**
     * Kiểm tra xem thuốc này còn hàng trong kho để bán/kê đơn hay không.
     * @return true nếu số lượng tồn > 0, ngược lại trả về false.
     */
    public boolean isInStock() {
        // Miêu tả: Đánh giá nhanh trạng thái còn hàng dựa trên số lượng tồn thực tế.
  
        return getStockQuantity() > 0;
    }
}