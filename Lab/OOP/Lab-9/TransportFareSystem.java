public class TransportFareSystem {

    static abstract class Transport {
        protected String vehicleNumber;
        protected int distanceTravelled;

        public Transport(String vehicleNumber, int distanceTravelled) {
            this.vehicleNumber = vehicleNumber;
            this.distanceTravelled = distanceTravelled;
        }

        public abstract double calculateFare();

        public void displayDetails() {
            System.out.println("Vehicle Number: " + vehicleNumber);
            System.out.println("Distance Travelled: " + distanceTravelled + " km");
        }
    }

    static class Bus extends Transport {

        public Bus(String vehicleNumber, int distanceTravelled) {
            super(vehicleNumber, distanceTravelled);
        }

        @Override
        public double calculateFare() {
            return 10 * distanceTravelled;
        }

        @Override
        public void displayDetails() {
            super.displayDetails();
            System.out.println("Bus Fare: $" + calculateFare());
        }
    }

    static class Taxi extends Transport {

        public Taxi(String vehicleNumber, int distanceTravelled) {
            super(vehicleNumber, distanceTravelled);
        }

        @Override
        public double calculateFare() {
            return 20 * distanceTravelled + 50;
        }

        @Override
        public void displayDetails() {
            super.displayDetails();
            System.out.println("Taxi Fare: $" + calculateFare());
        }
    }

    public static void main(String[] args) {
        Bus bus = new Bus("BUS123", 15);
        Taxi taxi = new Taxi("TAXI456", 10);

        System.out.println("=== Bus Details ===");
        bus.displayDetails();

        System.out.println("\n=== Taxi Details ===");
        taxi.displayDetails();
    }
}