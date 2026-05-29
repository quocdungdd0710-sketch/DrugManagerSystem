package model;

public class TuongTacThuoc {
    private Thuoc medicine1;
    private Thuoc medicine2;
    private String description;
    private int severityLevel;

    public TuongTacThuoc() {}

    public TuongTacThuoc(Thuoc medicine1, Thuoc medicine2, String description, int severityLevel) {
        this.medicine1 = medicine1;
        this.medicine2 = medicine2;
        this.description = description;
        this.severityLevel = severityLevel;
    }

    public boolean checkInteraction() {
        // Miêu tả: Kiểm tra xem medicine1 và medicine2 có kỵ nhau trong DB không
        return severityLevel > 3;
    }

    public String getWarning() {
        return "Cảnh báo nguy hiểm cấp độ " + severityLevel + ": " + description;
    }

    // Getters/Setters
    public Thuoc getMedicine1() { return medicine1; }
    public Thuoc getMedicine2() { return medicine2; }
    public String getDescription() { return description; }
    public int getSeverityLevel() { return severityLevel; }
}