public class SmartLight extends SmartDevice implements Adjustable {
	
	private int brightness; // 0-100
	
	public SmartLight(String deviceName) {
		super(deviceName);
		this.setBrightness(0);
	}
	
	// Getter method
	public int getBrightness()
	{
		return brightness;
	}
	
	// Setter method
	public void setBrightness(int brightness)
	{
		this.brightness = brightness;
	}
	
	@Override
	public void setLevel(int level) {
		if (!isOn) {
			System.out.println("Cannot adjust: Device is OFF");
			return;
		}
		
		if (level >= 0 && level <= 100) {
			setBrightness(level);
			System.out.println(deviceName + " brightness set to ");
		}
	}
	
	@Override
	public void performSelfDiagnostic() {
		System.out.println("Checking LED health ");
	}
}
