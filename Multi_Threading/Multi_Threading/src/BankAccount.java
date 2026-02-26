public class BankAccount {
	
	private int balance = 1000;
	
	public synchronized void withdraw(int amount) {
		
		if (balance >= amount) {
			System.out.println(Thread.currentThread().getName() + " is withdrawing $ " + amount);
			
			try {
				Thread.sleep(500); // Simulate ATM processing time
			} catch (InterruptedException e) {
				System.out.println("Transaction interrupted.");
			}
			
			balance -= amount;
			
			System.out.println(Thread.currentThread().getName() + "Completed withdrawal.");
			System.out.println("New balance: $" + balance);
		} else {
			System.out.println(Thread.currentThread().getName() + " Attempted withdraw but insufficient funds.");
		}
	}
	
	public int getBalance() {
		return balance;
	}
}
