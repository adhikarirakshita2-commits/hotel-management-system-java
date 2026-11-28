package hotel;

/** A hotel guest. Guest IS-A Person (Inheritance). */
public class Guest extends Person {
    private int guestId;
    private String idType;
    private String idNumber;

    public Guest(int guestId, String name, String contact, String idType, String idNumber) {
        super(name, contact);                       // call parent constructor
        this.guestId = guestId;
        this.idType = idType;
        this.idNumber = idNumber;
    }

    public int getGuestId() { return guestId; }
    public String getIdType() { return idType; }
    public String getIdNumber() { return idNumber; }

    @Override
    public String getDetails() {                    // method overriding (Polymorphism)
        return "Guest #" + guestId + ": " + super.getDetails() + ", " + idType + " " + idNumber;
    }

    /** Line stored in data/guests.txt */
    public String toFileString() {
        return guestId + "|" + getName() + "|" + getContact() + "|" + idType + "|" + idNumber;
    }

    public static Guest fromFileString(String line) {
        String[] p = line.split("\\|");             // String handling
        return new Guest(Integer.parseInt(p[0]), p[1], p[2], p[3], p[4]);
    }
}
