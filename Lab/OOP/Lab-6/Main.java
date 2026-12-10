public class Main {
        public static void main(String[] args){
            Car c1 = new Car();
            c1.setVehicleName("Toyota");
            c1.setEngineCapacity(1500);
            c1.setTopSpeed(220.0);

            Bicycle b1 = new Bicycle("Dirt Bike", 5, 60.0);

            c1.displayVehicleDetails();
            System.out.println("Car Speed with factor: " + c1.calculateSpeed(1.3)+ " km/h");

            System.out.println();

            b1.displayVehicleDetails();
            System.out.println("Bicycle Speed with factor: " + b1.calculateSpeed(1.2)+ " km/h");
        }
    }

