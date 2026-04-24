public class SmartLamp extends SmartDevice implements Connectable {

    // Constructor
    public SmartLamp(String ipAddress) {
        super(ipAddress);
    }

    // Override method dari abstract class
    @Override
    public void turnOn() {
        System.out.println("Lampu menyala terang dengan IP " + ipAddress);
    }

    // Implement method dari interface
    @Override
    public void connectWifi() {
        System.out.println("Lampu terhubung ke WiFi rumah");
    }
}