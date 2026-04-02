public class Booking {
    private int bookingID;
    private int dropTime;
    private int amount;
    //Aggreation
    private Customer customer;


    public Booking(int id,int dropTime,int amount,Customer customer) {this.bookingID = id;this.dropTime=dropTime;this.amount=amount;this.customer=customer;}

    public int getBookingID(){return bookingID;}
    public int getDropTime() {return dropTime;}
    public int getAmount() {return amount;}
    public Customer getCustomer() {return customer;}


}
