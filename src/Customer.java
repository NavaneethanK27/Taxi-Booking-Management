public class Customer {
    private int CustomerID;
    private char pickup;
    private char drop;
    private int picktime;

    public Customer(int customerID, char pickup, char drop, int picktime) {
        this.CustomerID = customerID;
        this.pickup=pickup;
        this.drop=drop;
        this.picktime=picktime;
    }

    public int getCustomerID(){return CustomerID;}

    public void setCustomerID(int customerID) {this.CustomerID = customerID;}

    public char getPickup() {
        return pickup;
    }

    public void setPickup(char pickup) {
        this.pickup = pickup;
    }

    public char getDrop() {
        return drop;
    }

    public void setDrop(char drop) {
        this.drop = drop;
    }

    public int getPicktime() {
        return picktime;
    }

    public void setPicktime(int picktime) {
        this.picktime = picktime;
    }
}
