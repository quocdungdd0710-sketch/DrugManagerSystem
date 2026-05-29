package Ban2;

import java.util.Date;
/**
 *  This is a class implement on called Payment . This class contain 5 attributes :  paymentId , paymentMethod , amount , status , paymentDate
 */
public class Payment {
	public String paymentId;
	public String paymentMethod;
	public double amount;
	public String status;
	public Date paymentDate;
	/**
	 * There are constructor used for initialize a Payment . This method consist of 5 parameters : paymentId , paymentMethod , amount , status , paymentDate
	 * @param paymentId  : the id of the payment
	 * @param paymentMethod  : the method of the payment
	 * @param amount  : the amount to be paid
	 * @param status  : Payment status (already paid or not)
	 * @param paymentDate  : the date by the payment
	 */
	public Payment(String paymentId, String paymentMethod, double amount, String status, Date paymentDate) {
		super();
		this.paymentId = paymentId;
		this.paymentMethod = paymentMethod;
		this.amount = amount;
		this.status = status;
		this.paymentDate = paymentDate;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}

	@Override
	public String toString() {
		return "paymentId=" + paymentId + ", paymentMethod=" + paymentMethod + ", amount=" + amount
				+ ", status=" + status + ", paymentDate=" + paymentDate ;
	}
	/**
	 * Record payment transaction information (Transaction code, date and time, amount) in the accounting data system and return the status.
	 * @return
	 */
	public boolean processPayment() {
		this.status = "Success";
		this.paymentDate = new Date();
		return true;
	}
	/**
	 * Update the transaction status to "Refunded".
	 * @return
	 */
	public boolean refund() {
		this.status = "Refunded";
		return true;
	}

}
