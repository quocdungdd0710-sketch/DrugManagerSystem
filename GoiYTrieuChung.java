package model;

public class TrieuChung {

    private String symptomId;
    private String nameSymptom;
    private String description;

    //  Constructor không tham số
    public TrieuChung() {}

    //  Constructor đầy đủ tham số
    public TrieuChung(String symptomId, String nameSymptom, String description) {
        this.symptomId = symptomId;
        this.nameSymptom = nameSymptom;
        this.description = description;
    }

    //  Các phương thức Getter và Setter
    public String getSymptomId() { return symptomId; }
    public void setSymptomId(String symptomId) { this.symptomId = symptomId; }

    public String getNameSymptom() { return nameSymptom; }
    public void setNameSymptom(String nameSymptom) { this.nameSymptom = nameSymptom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }


    /**
     * Lấy tên hiển thị của triệu chứng.
     * @return Tên của triệu chứng (Ví dụ: "Ho khan", "Sốt cao").
     */
    public String getNameSymptomMethod() {
        // Miêu tả: Trả về tên gọi chính thức của triệu chứng để hiển thị lên danh sách lựa chọn trên giao diện.
     
        return this.nameSymptom;
    }

    /**
     * Lấy mô tả chi tiết của triệu chứng để hỗ trợ dược sĩ nhận diện bệnh.
     * @return Chuỗi văn bản mô tả biểu hiện lâm sàng.
     */
    public String getDescriptionMethod() {
        // Miêu tả: Truy xuất nội dung hướng dẫn hoặc biểu hiện lâm sàng chi tiết đi kèm với mã triệu chứng này.
    
        return this.description;
    }
}
