public class MultiThreadingDemo {

	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("=== Exercise 1 ===");
		exercise1();
		
		System.out.println("\n=== Exercise 2 ===");
		exercise2();
		
		System.out.println("\n=== Exercise 3 ===");
		exercise3();
		
		System.out.println("\n=== Exercise 4 ===");
		exercise4();
	}
	
	// Exercise 1
	public static void exercise1() throws InterruptedException {
		Thread t1 = new Thread(() -> {}, "Thread-1");
		Thread t2 = new Thread(() -> {}, "Thread-2");
		
		t1.start();
		t2.start();
		
		// Wait for both threads to finish
		t1.join();
		t2.join();
	}
	
	// Exercise 2: Visualizing Thread States
	public static void exercise2() throws InterruptedException {
		
		Thread thread = new Thread(() -> {
			try {
				Thread.sleep(2000); 
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		});
		
		System.out.println("State after creation: " + thread.getState());
		
		thread.start();
		System.out.println("State after start(): " + thread.getState());
		
		Thread.sleep(1000);
		System.out.println("State while sleeping: " + thread.getState());
		
		thread.join();
		System.out.println("State after completion: " + thread.getState());
	}
	
	// Exercise 3
	public static void exercise3() throws InterruptedException {
		
		BankAccount account = new BankAccount();
		
		Thread husband = new Thread(() -> account.withdraw(700), "Husband");
		Thread wife = new Thread(() -> account.withdraw(700), "Wife");
		
		husband.start();
		wife.start();
		
		husband.join();
		wife.join();
		
		System.out.println("Final Balance: $" + account.getBalance());
	}
	
	// Exercise 4
	public static void exercise4() throws InterruptedException {
		
		HeavyCalculationTask task = new HeavyCalculationTask();
		Thread thread = new Thread(); // Create and start the thread

		thread.start();
		thread.join(); 
		
		System.out.println("Calculation Finished: " + + task.getResult());
	}
}
