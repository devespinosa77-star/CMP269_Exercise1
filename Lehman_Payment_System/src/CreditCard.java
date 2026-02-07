
public class CreditCard extends PaymentMethod
{
	// Additional Field
	private double creditLimit;
	
	// Constructor
	public CreditCard(String accountHolder, double balance, double creditLimit)
	{
		super(accountHolder, balance);
		this.creditLimit = creditLimit;
	}
	
	@Override
	public String getPaymentStatus()
	{
		return accountHolder; 
	}
	
	@Override
	public void validateAccount()
	{
		// Abstract method 
	}
	
	@Override
	public void processPayment(double amount)
	{
		if (amount > balance + creditLimit) 
		{
			System.out.println("Transaction Declined");
		} else {
			balance -= amount;
			totalTransactions++;
			System.out.println("Credit card processed for $" + amount);
		}
	}
}
