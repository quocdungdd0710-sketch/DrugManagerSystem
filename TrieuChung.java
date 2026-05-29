package model;


import java.util.Date;

public class NhatKyKho implements KhoObserver {
    private String logId;
    private String type;
    private Date date;
    private int quantity;
    private NhanVien performedBy;
    private Thuoc medicine;

    @Override
    public void update(String event, Object data) {
        // [Miêu tả]: Nhận tín hiệu từ kho khi có biến động, tự động phân tích loại sự kiện để chuẩn bị ghi log.
    }

    @Override
    public void updateInventory(Object data) {
        // [Miêu tả]: Kích hoạt tiến trình đồng bộ dữ liệu biến động kho sang mô-đun báo cáo thống kê.
    }

    public void record() {
        // [Miêu tả]: Ghi trực tiếp một dòng nhật ký giao dịch (Nhập/Xuất) hoàn chỉnh vào cơ sở dữ liệu hệ thống.
        
    }

	public void setLogId(String logID) {
		this.logId = logId;
		
		
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public void setPerformedBy(NhanVien performedBy) {
		this.performedBy = performedBy;
	}

	public void setMedicine(Thuoc medicine) {
		this.medicine = medicine;
	}

	public String getLogId() {
		return logId;
	}

	public String getType() {
		return type;
	}

	public Date getDate() {
		return date;
	}

	public int getQuantity() {
		return quantity;
	}

	public NhanVien getPerformedBy() {
		return performedBy;
	}

	public Thuoc getMedicine() {
		return medicine;
	}
}
