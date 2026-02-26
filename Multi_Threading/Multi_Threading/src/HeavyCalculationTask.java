public class HeavyCalculationTask implements Runnable {
	private long result = 0;
	
	@Override
	public void run() {
		for (long i = 0; i < 1_000_000_000L; i++) {
			result += i;
		}
	}
	
	public long getResult() {
		return result;
	}
}
