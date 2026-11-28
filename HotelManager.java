package hotel;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

/**
 * Business logic for all six modules of the Hotel Management System:
 *  1 Room Management   2 Guest Management   3 Room Booking
 *  4 Check-In          5 Check-Out & Billing  6 Search / View Records
 */
public class HotelManager {
    public static final String[] ROOM_TYPES = {"Single", "Double", "Deluxe"};                 // array
    public static final String[] ID_TYPES = {"Aadhaar Card", "PAN Card", "Passport",
                                              "Driving License", "Voter ID"};

    private ArrayList<Room> rooms;
    private ArrayList<Guest> guests;
    private ArrayList<Booking> bookings;

    public HotelManager() {
        rooms = FileManager.loadRooms();
        guests = FileManager.loadGuests();
        bookings = FileManager.loadBookings();
        if (rooms.isEmpty()) {                       // first run: create some default rooms
            addDefaultRooms();
            save();
        }
    }

    private void addDefaultRooms() {
        try {
            for (int n = 101; n <= 105; n++) { rooms.add(Room.create("Single", n, 1500, Room.AVAILABLE)); }
            for (int n = 201; n <= 205; n++) { rooms.add(Room.create("Double", n, 2500, Room.AVAILABLE)); }
            for (int n = 301; n <= 303; n++) { rooms.add(Room.create("Deluxe", n, 4000, Room.AVAILABLE)); }
        } catch (HotelException e) {
            System.out.println("Could not create default rooms: " + e.getMessage());
        }
    }

    private void save() {
        FileManager.saveAll(rooms, guests, bookings);
    }

    private static String line(char c, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) { sb.append(c); }
        return sb.toString();
    }

    // =====================================================================
    // MODULE 1: ROOM MANAGEMENT
    // =====================================================================
    public Room findRoom(int roomNumber) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber) { return r; }
        }
        return null;
    }

    /** Method overloading: three ways to display rooms. */
    public void displayRooms() {
        displayRooms(null, null);
    }

    public void displayRooms(String status) {
        displayRooms(status, null);
    }

    public void displayRooms(String status, String type) {
        System.out.println();
        System.out.println(String.format("%-9s%-10s%-14s%-12s%s", "Room No", "Type", "Price/Night", "Status", "Facilities"));
        System.out.println(line('-', 72));
        int count = 0;
        for (Room r : rooms) {
            boolean statusOk = (status == null) || r.getStatus().equalsIgnoreCase(status);
            boolean typeOk = (type == null) || r.getType().equalsIgnoreCase(type);
            if (statusOk && typeOk) {
                System.out.println(String.format("%-9d%-10s%-14s%-12s%s", r.getRoomNumber(), r.getType(),
                        "Rs. " + (int) r.getPricePerNight(), r.getStatus(), r.getFacilities()));
                count++;
            }
        }
        if (count == 0) { System.out.println("  (no rooms to show)"); }
        System.out.println(line('-', 72));
        System.out.println("Rooms shown: " + count);
    }

    public int countRooms(String status) {
        int c = 0;
        for (Room r : rooms) {
            if (r.getStatus().equals(status)) { c++; }
        }
        return c;
    }

    public void addRoom(String type, int number, double price) throws HotelException {
        if (number <= 0) { throw new HotelException("Room number must be greater than 0."); }
        if (price <= 0) { throw new HotelException("Price must be greater than 0."); }
        if (findRoom(number) != null) { throw new HotelException("Room " + number + " already exists."); }
        rooms.add(Room.create(type, number, price, Room.AVAILABLE));
        save();
    }

    // =====================================================================
    // MODULE 2: GUEST MANAGEMENT
    // =====================================================================
    public Guest findGuest(int guestId) {
        for (Guest g : guests) {
            if (g.getGuestId() == guestId) { return g; }
        }
        return null;
    }

    private int nextGuestId() {
        int max = 0;
        for (Guest g : guests) { max = Math.max(max, g.getGuestId()); }
        return max + 1;
    }

    public Guest addGuest(String name, String contact, String idType, String idNumber) throws HotelException {
        name = name.trim();
        contact = contact.trim();
        idNumber = idNumber.trim();
        if (!name.matches("[A-Za-z][A-Za-z .]*")) {
            throw new HotelException("Name must contain only letters and spaces.");
        }
        if (!contact.matches("\\d{10}")) {
            throw new HotelException("Contact number must be exactly 10 digits.");
        }
        if (idNumber.length() < 4 || idNumber.contains("|")) {
            throw new HotelException("Please enter a valid identification number (minimum 4 characters).");
        }
        Guest g = new Guest(nextGuestId(), name, contact, idType, idNumber.toUpperCase());
        guests.add(g);
        save();
        return g;
    }

    public void viewGuests() {
        printGuests(guests);
    }

    private void printGuests(ArrayList<Guest> list) {
        System.out.println();
        System.out.println(String.format("%-5s%-22s%-14s%-18s%s", "ID", "Name", "Contact", "ID Type", "ID Number"));
        System.out.println(line('-', 72));
        for (Guest g : list) {
            System.out.println(String.format("%-5d%-22s%-14s%-18s%s", g.getGuestId(), g.getName(),
                    g.getContact(), g.getIdType(), g.getIdNumber()));
        }
        if (list.isEmpty()) { System.out.println("  (no guests found)"); }
        System.out.println(line('-', 72));
    }

    // =====================================================================
    // MODULE 3: ROOM BOOKING
    // =====================================================================
    public Booking findBooking(int bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) { return b; }
        }
        return null;
    }

    private int nextBookingId() {
        int max = 0;
        for (Booking b : bookings) { max = Math.max(max, b.getBookingId()); }
        return max + 1;
    }

    public Booking bookRoom(int guestId, int roomNumber, LocalDate checkIn) throws HotelException {
        if (findGuest(guestId) == null) {
            throw new HotelException("No guest with ID " + guestId + ". Please register the guest first.");
        }
        Room room = findRoom(roomNumber);
        if (room == null) { throw new HotelException("Room " + roomNumber + " does not exist."); }
        if (!room.isAvailable()) {
            throw new HotelException("Room " + roomNumber + " is not available (status: " + room.getStatus() + ").");
        }
        if (checkIn.isBefore(LocalDate.now())) {
            throw new HotelException("Check-in date cannot be in the past.");
        }
        Booking b = new Booking(nextBookingId(), guestId, roomNumber, checkIn);
        bookings.add(b);
        room.setStatus(Room.BOOKED);
        save();
        return b;
    }

    // =====================================================================
    // MODULE 4: CHECK-IN
    // =====================================================================
    public void checkIn(int bookingId) throws HotelException {
        Booking b = findBooking(bookingId);
        if (b == null) { throw new HotelException("Booking " + bookingId + " was not found."); }
        if (!Booking.BOOKED.equals(b.getStatus())) {
            throw new HotelException("Booking " + bookingId + " cannot be checked in (status: " + b.getStatus() + ").");
        }
        if (LocalDate.now().isBefore(b.getPlannedCheckIn())) {
            throw new HotelException("Too early: this booking is for " + b.getPlannedCheckIn() + ".");
        }
        Room room = findRoom(b.getRoomNumber());
        if (room == null) { throw new HotelException("Room record missing for this booking."); }
        room.setStatus(Room.OCCUPIED);
        b.setStatus(Booking.CHECKED_IN);
        b.setCheckInDate(LocalDate.now());
        save();
    }

    // =====================================================================
    // MODULE 5: CHECK-OUT AND BILLING
    // =====================================================================
    public String checkOut(int bookingId, LocalDate checkOutDate) throws HotelException {
        Booking b = findBooking(bookingId);
        if (b == null) { throw new HotelException("Booking " + bookingId + " was not found."); }
        if (!Booking.CHECKED_IN.equals(b.getStatus())) {
            throw new HotelException("Booking " + bookingId + " is not checked in (status: " + b.getStatus() + ").");
        }
        if (checkOutDate.isBefore(b.getCheckInDate())) {
            throw new HotelException("Check-out date cannot be before check-in date (" + b.getCheckInDate() + ").");
        }
        b.setCheckOutDate(checkOutDate);
        b.setStatus(Booking.CHECKED_OUT);
        Room room = findRoom(b.getRoomNumber());
        if (room != null) { room.setStatus(Room.AVAILABLE); }
        save();
        String bill = generateBill(b);
        FileManager.appendBill(bill);
        return bill;
    }

    /** Method overloading: bill from a booking ID, or from a Booking object. */
    public String generateBill(int bookingId) throws HotelException {
        Booking b = findBooking(bookingId);
        if (b == null) { throw new HotelException("Booking " + bookingId + " was not found."); }
        return generateBill(b);
    }

    public String generateBill(Booking b) throws HotelException {
        if (b.getCheckOutDate() == null) {
            throw new HotelException("Booking " + b.getBookingId() + " is not checked out yet, so no final bill exists.");
        }
        Guest g = findGuest(b.getGuestId());
        Room r = findRoom(b.getRoomNumber());
        if (g == null || r == null) { throw new HotelException("Guest or room record missing for this booking."); }

        long nights = ChronoUnit.DAYS.between(b.getCheckInDate(), b.getCheckOutDate());
        if (nights < 1) { nights = 1; }                                  // same-day stay = 1 night
        double total = r.calculateCharge((int) nights);
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        StringBuilder sb = new StringBuilder();
        sb.append(line('=', 50)).append("\n");
        sb.append("            HOTEL MANAGEMENT SYSTEM\n");
        sb.append("                 FINAL BILL\n");
        sb.append(line('=', 50)).append("\n");
        sb.append(String.format("%-15s: %s%n", "Bill Date", now));
        sb.append(String.format("%-15s: %d%n", "Booking ID", b.getBookingId()));
        sb.append(String.format("%-15s: %s%n", "Guest Name", g.getName()));
        sb.append(String.format("%-15s: %s%n", "Contact", g.getContact()));
        sb.append(String.format("%-15s: %d (%s)%n", "Room", r.getRoomNumber(), r.getType()));
        sb.append(String.format("%-15s: %s%n", "Check-In", b.getCheckInDate()));
        sb.append(String.format("%-15s: %s%n", "Check-Out", b.getCheckOutDate()));
        sb.append(String.format("%-15s: %d%n", "Nights", nights));
        sb.append(String.format("%-15s: Rs. %.2f%n", "Rate per night", r.getPricePerNight()));
        sb.append(line('-', 50)).append("\n");
        sb.append(String.format("%-15s: Rs. %.2f%n", "TOTAL AMOUNT", total));
        sb.append(line('=', 50)).append("\n");
        sb.append("        Thank you for staying with us!");
        return sb.toString();
    }

    // =====================================================================
    // MODULE 6: SEARCH / VIEW RECORDS
    // =====================================================================
    /** Method overloading: search guests by ID, or by name / contact number. */
    public void searchGuest(int guestId) {
        ArrayList<Guest> result = new ArrayList<Guest>();
        Guest g = findGuest(guestId);
        if (g != null) { result.add(g); }
        printGuests(result);
    }

    public void searchGuest(String keyword) {
        String k = keyword.trim().toLowerCase();
        ArrayList<Guest> result = new ArrayList<Guest>();
        for (Guest g : guests) {
            if (g.getName().toLowerCase().contains(k) || g.getContact().equals(k)) {
                result.add(g);
            }
        }
        printGuests(result);
    }

    public void displayBookings() {
        displayBookings(null);
    }

    public void displayBookings(String status) {
        System.out.println();
        System.out.println(String.format("%-6s%-20s%-7s%-13s%-13s%-13s%s", "ID", "Guest", "Room",
                "Status", "Planned In", "Checked In", "Checked Out"));
        System.out.println(line('-', 85));
        int count = 0;
        for (Booking b : bookings) {
            if (status == null || b.getStatus().equals(status)) {
                Guest g = findGuest(b.getGuestId());
                String name = (g == null) ? "(unknown)" : g.getName();
                System.out.println(String.format("%-6d%-20s%-7d%-13s%-13s%-13s%s", b.getBookingId(), name,
                        b.getRoomNumber(), b.getStatus(), b.getPlannedCheckIn(),
                        b.getCheckInDate() == null ? "-" : b.getCheckInDate().toString(),
                        b.getCheckOutDate() == null ? "-" : b.getCheckOutDate().toString()));
                count++;
            }
        }
        if (count == 0) { System.out.println("  (no bookings to show)"); }
        System.out.println(line('-', 85));
    }

    public void searchBooking(int bookingId) throws HotelException {
        Booking b = findBooking(bookingId);
        if (b == null) { throw new HotelException("Booking " + bookingId + " was not found."); }
        Guest g = findGuest(b.getGuestId());
        Room r = findRoom(b.getRoomNumber());
        System.out.println();
        System.out.println("Booking ID    : " + b.getBookingId());
        System.out.println("Guest         : " + (g == null ? "(unknown)" : g.getDetails()));
        System.out.println("Room          : " + b.getRoomNumber() + (r == null ? "" : " (" + r.getType() + ")"));
        System.out.println("Status        : " + b.getStatus());
        System.out.println("Booked on     : " + b.getBookingDate());
        System.out.println("Planned check-in : " + b.getPlannedCheckIn());
        System.out.println("Checked in    : " + (b.getCheckInDate() == null ? "-" : b.getCheckInDate()));
        System.out.println("Checked out   : " + (b.getCheckOutDate() == null ? "-" : b.getCheckOutDate()));
    }

    public void showRoomStatusSummary() {
        displayRooms();
        System.out.println("Available: " + countRooms(Room.AVAILABLE) + "   Booked: " + countRooms(Room.BOOKED)
                + "   Occupied: " + countRooms(Room.OCCUPIED) + "   Total: " + rooms.size());
    }
}
