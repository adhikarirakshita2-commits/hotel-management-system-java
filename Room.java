package hotel;

/**
 * Abstract base class for all room types (Classes, Inheritance, Polymorphism).
 * Subclasses: SingleRoom, DoubleRoom, DeluxeRoom.
 */
public abstract class Room {
    public static final String AVAILABLE = "AVAILABLE";
    public static final String BOOKED = "BOOKED";
    public static final String OCCUPIED = "OCCUPIED";

    private int roomNumber;
    private double pricePerNight;
    private String status;

    // Constructor overloading
    protected Room(int roomNumber, double pricePerNight) {
        this(roomNumber, pricePerNight, AVAILABLE);
    }

    protected Room(int roomNumber, double pricePerNight, String status) {
        this.roomNumber = roomNumber;
        this.pricePerNight = pricePerNight;
        this.status = status;
    }

    public abstract String getType();               // each subclass gives its own type
    public abstract String getFacilities();         // each subclass gives its own facilities

    public double calculateCharge(int nights) {
        return pricePerNight * nights;
    }

    public int getRoomNumber() { return roomNumber; }
    public double getPricePerNight() { return pricePerNight; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public boolean isAvailable() { return AVAILABLE.equals(status); }

    /** Line stored in data/rooms.txt */
    public String toFileString() {
        return getType() + "|" + roomNumber + "|" + pricePerNight + "|" + status;
    }

    public static Room fromFileString(String line) throws HotelException {
        String[] p = line.split("\\|");
        return create(p[0], Integer.parseInt(p[1]), Double.parseDouble(p[2]), p[3]);
    }

    /** Factory: builds the right subclass from the type name. */
    public static Room create(String type, int number, double price, String status) throws HotelException {
        switch (type.trim().toLowerCase()) {
            case "single": return new SingleRoom(number, price, status);
            case "double": return new DoubleRoom(number, price, status);
            case "deluxe": return new DeluxeRoom(number, price, status);
            default: throw new HotelException("Unknown room type: " + type);
        }
    }
}
