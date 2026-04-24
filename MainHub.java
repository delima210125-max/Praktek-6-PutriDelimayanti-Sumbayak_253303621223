public class MainHub {
    public static void main(String[] args) {

        // Upcasting
        SmartDevice device = new SmartLamp("192.168.1.10");

        // Panggil method
        device.turnOn();

        // Downcasting
        // Casting ini dilakukan untuk mengubah referensi SmartDevice kembali ke SmartLamp
        // agar bisa mengakses method connectWifi() yang tidak ada di class SmartDevice
        SmartLamp lamp = (SmartLamp) device;
        lamp.connectWifi();
    }
}
