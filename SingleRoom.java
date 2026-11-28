package hotel;

public class SingleRoom extends Room {
    public SingleRoom(int number, double price, String status) { super(number, price, status); }
    @Override public String getType() { return "Single"; }
    @Override public String getFacilities() { return "1 single bed, fan, attached bath"; }
}
