import java.util.ArrayList;
public abstract class PaymentMethod implements Payable
{
	// Fields
	protected String accountHolder;
	protected double balance;
	
	// Static Member
	public static int totalTransactions = 0;	// Keeps track of how many payments have been processed across the entire system

	// Constructor
	public PaymentMethod(String accountHolder, double balance)
	{
		this.accountHolder = accountHolder;
		this.balance = balance;
	}
	
	// Abstract Method
	abstract void validateAccount();
	
	// Main method
	public static void main(String[] args) {
		ArrayList<Payable> paymentQueue = new ArrayList<>();
		
		paymentQueue.add(new CreditCard("Alice", 100.0, 200.0));
		paymentQueue.add(new MealPlan("Alice", 75.0));
		
		for (Payable p : paymentQueue) {
			p.processPayment(50.0);
		}
		
		System.out.println("Total Transaction: " + PaymentMethod.totalTransactions);
	}
}
