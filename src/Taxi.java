import java.util.ArrayList;
import java.util.List;

public class Taxi {
    private int taxiId;
    private char currentSpot;
    private int freeTime;
    private int earning;

    private List<Booking>bookings;

    public Taxi(int taxiId) {this.taxiId = taxiId;this.currentSpot='A';this.freeTime=0;this.earning=0;bookings=new ArrayList<>();}

    public int getTaxiId() {
        return taxiId;
    }

    public char getCurrentSpot() {
        return currentSpot;
    }

    public void setFreeTime(int freeTime) {
        this.freeTime = freeTime;
    }

    public int getFreeTime() {
        return freeTime;
    }

    public int getEarning() {
        return earning;
    }

    public List<Booking> getBookings() {
        return bookings;
    }


    public boolean isFree(char pickup, int pickupTime){
        int traveltime = Math.abs(pickup - currentSpot);
        return freeTime + traveltime <= pickupTime;
    }

    public void assignBookings(Booking b){
        bookings.add(b);

    }
}
