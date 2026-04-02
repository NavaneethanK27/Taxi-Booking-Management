import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    private List<Taxi> taxis;
    int bookingid;
    BookingSystem(int taxiCount){
        taxis=new ArrayList<>();
        for(int i=1;i<=taxiCount;i++){
            taxis.add(new Taxi(i));
        }
    }

    private int calculatecharges(char pickup,char drop){
        int distance = Math.abs(pickup-drop)*15;
        int charge=100;
        distance -=5;
        charge+=distance*10;
        return charge;
    }

    Taxi findTaxi(char pickup,int pickupTime){
        List<Taxi>freeTaxis=new ArrayList<>();
        for(Taxi t:taxis){
            if(t.isFree(pickup,pickupTime)){
                freeTaxis.add(t);
            }
        }

        if(freeTaxis.isEmpty()){
            return null;
        }

        int minDistance =Integer.MAX_VALUE;
        for(Taxi t:freeTaxis){
            int distance = Math.abs(pickup-t.getCurrentSpot());
            minDistance=Math.min(minDistance,distance);
        }

        //closest taxi
        List<Taxi>closest = new ArrayList<>();
        for(Taxi t:freeTaxis){
            int distance = Math.abs(pickup-t.getCurrentSpot());
            if(distance==minDistance){
                closest.add(t);
            }
        }

        //minimum earning
        Taxi selected = closest.get(0);

        for(Taxi t:closest){
            if(t.getEarning()<selected.getEarning()){
                selected=t;
            }
        }
       return selected;
    }

    void bookTaxi(Customer c){
        Taxi selected = findTaxi(c.getPickup(),c.getPicktime());

        if(selected==null){
            System.out.println("No Taxi is Available");
            return;
        }

        int travelTime=Math.abs(c.getPickup()-c.getDrop());
        int droptime = c.getPicktime()+travelTime;
        int charges =  calculatecharges(c.getPickup(),c.getDrop());

        Booking booking = new Booking(bookingid,droptime,charges,c);
        bookingid++;

        selected.assignBookings(booking);
        selected.setFreeTime(droptime);
        System.out.println("Taxi-"+selected.getTaxiId()+" is allocated");
    }
}
