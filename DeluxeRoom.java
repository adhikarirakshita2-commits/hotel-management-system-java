package hotel;

public class DeluxeRoom extends Room {
    public DeluxeRoom(int number, double price, String status) { super(number, price, status); }
    @Override public String getType() { return "Deluxe"; }
    @Override public String getFacilities() { return "King bed, AC, TV, mini-bar, balcony"; }
}
