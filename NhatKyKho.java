package model;

import java.util.List;

public class Kho {
	private String inventoryId;
	private List<Thuoc> medicineList;
	public Kho() {}
	public Kho(String inventoryId, List<Thuoc> medicineList) {
		super();
		this.inventoryId = inventoryId;
		this.medicineList = medicineList;
	}
	public void addStock(Thuoc medicine, int quantity) {
        // [Miêu tả]: Tìm kiếm thuốc trong kho, cộng tăng số lượng tồn thực tế của thuốc theo số lượng nhập.
  
    }

    public void removeStock(Thuoc medicine, int quantity) {
        // [Miêu tả]: Kiểm tra hàng tồn, thực hiện trừ số lượng nếu đủ điều kiện xuất kho.
      
    }

    public int checkStock(String medicineId) {
        // [Miêu tả]: Kiểm tra nhanh số lượng còn lại của một mã thuốc cụ thể trong kho.
   
        return 0;
    }
    

    public String getInventoryId() { return inventoryId; }
    public List<Thuoc> getMedicineList() { return medicineList; }
}
	
	
	


