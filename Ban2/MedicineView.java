package Ban2;
/**
 *  This is a class implement on called MedicineView . This class contain 1 attribute : controller
 */
public class MedicineView {
	private OrderConTroller controller;
	/**
	 * There are constructor used for initialize a WarehouseDiary . This method consist of 1 parameter : controller
	 * @param controller  : the controller of the order
	 */
    public MedicineView(OrderConTroller controller) {
        this.controller = controller;
    }
    @Override
	public String toString() {
		return "controller=" + controller ;
	}
	public OrderConTroller getController() {
		return controller;
	}

	public void setController(OrderConTroller controller) {
		this.controller = controller;
	}
	/**
	 *Display a list of medications from the inventory on the screen for customers or pharmacists to select and add to their shopping cart.
	 */
	public void showMedicineList() {
        System.out.println("--- LIST OF MEDICATIONS CURRENTLY AVAILABLE IN STORE ---");
    }
	/**
	 * Display a complete invoice interface including a list of medications, quantities, unit prices, total amount, and payment QR code (if applicable) for the user to view.
	 * @param order
	 */
    public void showInvoice(Order order) {
        System.out.println("=== PRESCRIPTION RECEIPT ===");
        System.out.println("ID Order " + order.orderId);
        System.out.println("Total: " + order.totalAmount + " VND");
    }
    /**
     * A notification will appear on the screen confirming that the order has been successfully purchased and paid for.
     */
    public void showSuccess() {
        System.out.println("[SUCCESS]: The medication purchase transaction is complete!");
    }

}
