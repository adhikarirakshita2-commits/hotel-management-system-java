package hotel;

public class DoubleRoom extends Room {
    public DoubleRoom(int number, double price, String status) { super(number, price, status); }
    @Override public String getType() { return "Double"; }
    @Override public String getFacilities() { return "1 double bed, AC, TV, attached bath"; }
}
