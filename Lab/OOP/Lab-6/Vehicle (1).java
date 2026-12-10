public class Vehicle {
    protected String vehicleName;

    public Vehicle(String vehicleName) {

        this.vehicleName = vehicleName;

    }

    public void displayVehicleDetails() {

        System.out.println("Vehicle Name: " + vehicleName);
    }

    public double calculateSpeed() {
        return 0.0;
    }

    public double calculateSpeed(double factor) {
        return calculateSpeed() * factor;
    }


    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }
}


class Car extends Vehicle {
    private int engineCapacity;
    private double topSpeed;


    public Car() {
        super("Default Car");
        this.engineCapacity = 0;
        this.topSpeed = 0.0;
    }

    public Car(String vehicleName, int engineCapacity, double topSpeed) {       // Parameterized constructor
        super(vehicleName);
        this.engineCapacity = engineCapacity;
        this.topSpeed = topSpeed;
    }


    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    public double getTopSpeed() {
        return topSpeed;
    }

    public void setTopSpeed(double topSpeed) {
        this.topSpeed = topSpeed;
    }


    public double calculateSpeed() {        //override
        return topSpeed;
    }


    public void displayVehicleDetails() {       //override
        super.displayVehicleDetails();
        System.out.println("Top Speed: " + topSpeed + " km/h");
        System.out.println("Engine Capacity: " + engineCapacity + " CC");
    }
}


class Bicycle extends Vehicle {
    private int gearCount;
    private double maxPedalSpeed;

    public Bicycle(String vehicleName, int gearCount, double maxPedalSpeed) {
        super(vehicleName);
        this.gearCount = gearCount;
        this.maxPedalSpeed = maxPedalSpeed;
    }


    public int getGearCount() {
        return gearCount;
    }

    public void setGearCount(int gearCount) {
        this.gearCount = gearCount;
    }

    public double getMaxPedalSpeed() {      //override
        return maxPedalSpeed;
    }

    public void setMaxPedalSpeed(double maxPedalSpeed) {        //override
        this.maxPedalSpeed = maxPedalSpeed;
    }


    public double calculateSpeed() {
        return maxPedalSpeed;
    }


    public void displayVehicleDetails() {
        super.displayVehicleDetails();
        System.out.println("Maximum Pedaling Speed: " + maxPedalSpeed + " km/h");
        System.out.println("Gear Count: " + gearCount);
    }
}