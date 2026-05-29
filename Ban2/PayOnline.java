package Ban2;
/**
 *  This is a class implement on called PayOnline
 */
public class PayOnline implements IPaymentStrategy {
	public String onlinePaymentMethod; 
	/**
	 * There are constructor used for initialize a Warehouse. This method consist of 2 parameters : inventoryId ,  medicineList
	 * @param inventoryId  : the id of the inventory
	 */
	public PayOnline() {
		this.onlinePaymentMethod = onlinePaymentMethod;
	}
	public String getOnlinePaymentMethod() {
		return onlinePaymentMethod;
	}

	public void setOnlinePaymentMethod(String onlinePaymentMethod) {
		this.onlinePaymentMethod = onlinePaymentMethod;
	}
	@Override
	public String toString() {
		return "onlinePaymentMethod=" + onlinePaymentMethod ;
	}
	@Override
	public boolean processPayment(Order order) {
		System.out.printf("[ONLINE] Thanh toán %.0f đ – Mã đơn: %s%n",
                order.getTotalAmount(), order.getOrderId());
        // TODO: kết nối cổng thanh toán thực tế
        return true;
	}
	@Override
	public boolean refund(Order order) {
		System.out.printf("[ONLINE] Hoàn tiền %.0f đ – Mã đơn: %s%n",
				order.getTotalAmount(), order.getOrderId());
	        return true;
	}

}
