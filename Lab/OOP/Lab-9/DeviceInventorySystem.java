public class DeviceInventorySystem {

    static class Device {
        private String deviceId;
        private String deviceType;

        static int deviceCount;

        static {
            deviceCount = 100;
        }

        public Device(String deviceId, String deviceType) {
            this.deviceId = deviceId;
            this.deviceType = deviceType;
            deviceCount++;
        }

        public void displayDeviceInfo() {
            System.out.println("Device ID: " + deviceId);
            System.out.println("Device Type: " + deviceType);
        }

        public static void displayDeviceCount() {
            System.out.println("Current Device Count: " + deviceCount);
        }
    }

    public static void main(String[] args) {
        Device d1 = new Device("D001", "Laptop");
        Device d2 = new Device("D002", "Tablet");
        Device d3 = new Device("D003", "Smartphone");

        System.out.println("=== Device Details ===");
        d1.displayDeviceInfo();
        System.out.println();
        d2.displayDeviceInfo();
        System.out.println();
        d3.displayDeviceInfo();
        System.out.println();

        Device.displayDeviceCount();
    }
}