import java.util.ArrayList;
public abstract class SmartDevice implements Powerable {
	
	// Fields
	protected String deviceName;
	protected boolean isOn;
	
	// Static Member
	public static int activeDevicesCount = 0; // Tracks how many devices are currently "On" across the entire house
	
	// Constructor
	public SmartDevice(String deviceName) {
		this.deviceName = deviceName;
		this.isOn = false;
	}
	
	@Override
	public void turnOn() {
		if(!isOn) {
			isOn = true;
			activeDevicesCount++;
		}
	}
	
	@Override
	public void turnOff() {
		if(!isOn) {
			isOn = false;
			activeDevicesCount++;
		}
	}
	
	// Abstract Method
	public abstract void performSelfDiagnostic();
	
	// Main Method
	public static void main(String[] args) {
		
		ArrayList<SmartDevice> homeHub = new ArrayList<>();
		
		SmartLight livingRoom = new SmartLight("Living Room Light");
		SmartLight kitchen = new SmartLight("Kitchen Light");
		SmartThermostat hallway = new SmartThermostat("Hallway Thermostat");
		
		homeHub.add(livingRoom);
		homeHub.add(kitchen);
		homeHub.add(hallway);
		
		// Logic Test
		livingRoom.turnOn();
		hallway.turnOn();
		kitchen.setLevel(75);
		
		System.out.println("Active Devices: " + SmartDevice.activeDevicesCount);
		
		// Polymorphism in action
		for (SmartDevice device : homeHub) {
			device.performSelfDiagnostic();
		}
	}
}
