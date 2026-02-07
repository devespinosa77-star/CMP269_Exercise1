public class MealPlan extends PaymentMethod
{
	public MealPlan(String accountHolder, double balance)
	{
		super(accountHolder, balance);
	}
	
	@Override
	public void validateAccount()
	{
		if (balance < 0) 
		{
			System.out.println("Invalid meal plan balance");
		}
	}
	
	@Override
	public String getPaymentStatus()
	{
		return accountHolder;
	}
	
	@Override
	public void processPayment(double amount) 
	{
		if (balance >= amount) {
			balance -= amount;
			totalTransactions++;
			System.out.println("Meal plan payment processed for $" + amount);
		} else {
			System.out.println("Insufficient meal plan balance");
		}
	}
}
