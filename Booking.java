package hotel;

import java.time.LocalDate;

/** One booking: links a guest to a room (Date handling with java.time). */
public class Booking {
    public static final String BOOKED = "BOOKED";
    public static final String CHECKED_IN = "CHECKED_IN";
    public static final String CHECKED_OUT = "CHECKED_OUT";

    private int bookingId;
    private int guestId;
    private int roomNumber;
    private LocalDate bookingDate;
    private LocalDate plannedCheckIn;
    private String status;
    private LocalDate checkInDate;      // actual, null until check-in
    private LocalDate checkOutDate;     // actual, null until check-out

    public Booking(int bookingId, int guestId, int roomNumber, LocalDate plannedCheckIn) {
        this(bookingId, guestId, roomNumber, LocalDate.now(), plannedCheckIn, BOOKED, null, null);
    }

    public Booking(int bookingId, int guestId, int roomNumber, LocalDate bookingDate,
                   LocalDate plannedCheckIn, String status, LocalDate checkInDate, LocalDate checkOutDate) {
        this.bookingId = bookingId;
        this.guestId = guestId;
        this.roomNumber = roomNumber;
        this.bookingDate = bookingDate;
        this.plannedCheckIn = plannedCheckIn;
        this.status = status;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public int getBookingId() { return bookingId; }
    public int getGuestId() { return guestId; }
    public int getRoomNumber() { return roomNumber; }
    public LocalDate getBookingDate() { return bookingDate; }
    public LocalDate getPlannedCheckIn() { return plannedCheckIn; }
    public String getStatus() { return status; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public void setStatus(String status) { this.status = status; }
    public void setCheckInDate(LocalDate d) { this.checkInDate = d; }
    public void setCheckOutDate(LocalDate d) { this.checkOutDate = d; }

    private static String dateText(LocalDate d) { return d == null ? "-" : d.toString(); }
    private static LocalDate parseDate(String s) { return "-".equals(s) ? null : LocalDate.parse(s); }

    /** Line stored in data/bookings.txt */
    public String toFileString() {
        return bookingId + "|" + guestId + "|" + roomNumber + "|" + bookingDate + "|" + plannedCheckIn
                + "|" + status + "|" + dateText(checkInDate) + "|" + dateText(checkOutDate);
    }

    public static Booking fromFileString(String line) {
        String[] p = line.split("\\|");
        return new Booking(Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]),
                LocalDate.parse(p[3]), LocalDate.parse(p[4]), p[5], parseDate(p[6]), parseDate(p[7]));
    }
}
