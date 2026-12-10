package rooms;

public class LuxurySuite extends Room{
    private boolean breakfast, airportPickup;

    public LuxurySuite(int roomNumber, String guestName, int numOfNights, boolean breakfast, boolean airportPickup){
        super(roomNumber, guestName, numOfNights);
        this.breakfast = breakfast;
        this.airportPickup = airportPickup;

    }

    public double calculateRoomCost(){
        return 150.00 * 100;
    }


}
