package Ban2;

import java.util.List;

public interface IBuyMedicineView {
	void showMedicineList(List<Medicine> medicineList);
    void showNewOrder();
    void showOrderDetails(Order order);
    void showSuccess(String message);
    void showError(String message);
	void showView();
}
