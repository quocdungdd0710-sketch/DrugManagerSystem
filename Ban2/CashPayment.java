package Ban2;
/**
 *  This is a class implement on called CashPayment . 
 */
public class CashPayment implements IPaymentStrategy {

	@Override
	public boolean processPayment(Order order) {
		System.out.printf("[TIỀN MẶT] Thu %.0f đ – Mã đơn: %s%n",
                order.getTotalAmount(), order.getOrderId());
        return true;
	}
	@Override
	public boolean refund(Order order) {
		System.out.printf("[TIỀN MẶT] Hoàn %.0f đ – Mã đơn: %s%n",
                order.getTotalAmount(), order.getOrderId());
        return true;
	}

}
