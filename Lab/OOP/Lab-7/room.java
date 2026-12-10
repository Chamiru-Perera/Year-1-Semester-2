class Room {
    protected int roomNumber;
    protected String guestName;
    protected int numberOfNights;

    public Room() {
        this.roomNumber = 0;
        this.guestName = "Unknown";
        this.numberOfNights = 0;
    }

    public Room(int roomNumber, String guestName, int numberOfNights) {
        this.roomNumber = roomNumber;
        this.guestName = guestName;
        this.numberOfNights = numberOfNights;
    }

    public void displayRoomDetails() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Nights: " + numberOfNights);
    }

    public double calculateRoomCost() {
        return 250.00 * numberOfNights;
    }

    public double calculateRoomCost(int discount) {
        double baseCost = calculateRoomCost();
        return baseCost - (discount * numberOfNights);
    }
}

class StandardRoom extends Room {
    private boolean wifiIncluded;

    public StandardRoom() {
        super();
        this.wifiIncluded = false;
    }

    public StandardRoom(int roomNumber, String guestName, int numberOfNights, boolean wifiIncluded) {
        super(roomNumber, guestName, numberOfNights);
        this.wifiIncluded = wifiIncluded;
    }

    @Override
    public double calculateRoomCost() {
        return 200.00 * numberOfNights;
    }

    @Override
    public void displayRoomDetails() {
        super.displayRoomDetails();
        System.out.println("Wi-Fi Included: " + (wifiIncluded ? "Yes" : "No"));
        System.out.println("Total Cost: $" + calculateRoomCost());
    }
}

class LuxurySuite extends Room {
    private boolean breakfastandairportPickup;

    public LuxurySuite(int roomNumber, String guestName, int numberOfNights, boolean breakfastbreakfastandairportPickup) {
        super(roomNumber, guestName, numberOfNights);
        this.breakfastandairportPickup = breakfastandairportPickup;

    }

    @Override
    public double calculateRoomCost() {
        double totalCost = 225.00 * numberOfNights;
        if (breakfastandairportPickup) {
            totalCost += 75.00;
        }
        return totalCost;
    }

    @Override
    public void displayRoomDetails() {
        super.displayRoomDetails();
        System.out.println("Breakfast & Airport Pickup: " + (breakfastandairportPickup ? "Included" : "Included"));
        System.out.println("Total Cost: $" + calculateRoomCost());
    }
}

class HotelApp {
    public static void main(String[] args) {

        StandardRoom standardRoom = new StandardRoom(000, "Unknown", 0, false);

        LuxurySuite luxurySuite = new LuxurySuite(305, "Alice Green", 3, true);

        System.out.println("--- Standard Room ---:");
        standardRoom.displayRoomDetails();
        System.out.println("Discounted Cost per Night (per night $10 off): $" + standardRoom.calculateRoomCost(10));
        System.out.println();

        System.out.println("--- Luxury Suite ---:");
        luxurySuite.displayRoomDetails();
        System.out.println("Discounted Cost per Night (per night $15 off): $" + luxurySuite.calculateRoomCost(15));
        System.out.println();
    }
}