package hotel;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Menu-driven console interface for the Hotel Management System. */
public class Main {
    private static final Scanner sc = new Scanner(System.in);                // User input using Scanner

    // ------------------------------------------------------------------ input helpers
    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) { return s; }
            System.out.println("  Input cannot be empty.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number.");
            }
        }
    }

    /** Reads a date as yyyy-MM-dd; pressing Enter gives today's date. */
    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt + " [yyyy-MM-dd, Enter = today]: ");
            String s = sc.nextLine().trim();
            if (s.isEmpty()) { return LocalDate.now(); }
            try {
                return LocalDate.parse(s);
            } catch (DateTimeParseException e) {
                System.out.println("  Invalid date. Example: 2026-12-25");
            }
        }
    }

    private static String choose(String title, String[] options) {
        System.out.println(title);
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ". " + options[i]);
        }
        while (true) {
            int c = readInt("Select (1-" + options.length + "): ");
            if (c >= 1 && c <= options.length) { return options[c - 1]; }
            System.out.println("  Invalid selection.");
        }
    }

    private static void title(String text) {
        System.out.println();
        System.out.println("=== " + text + " ===");
    }

    // ------------------------------------------------------------------ main menu
    public static void main(String[] args) {
        HotelManager hotel = new HotelManager();
        System.out.println("==================================================");
        System.out.println("            HOTEL MANAGEMENT SYSTEM");
        System.out.println("   JIIT Noida | MCA | OOPS Using Java Lab (24M11CA113)");
        System.out.println("==================================================");

        int choice = 0;
        try {
            do {
                System.out.println();
                System.out.println("-------------- MAIN MENU --------------");
                System.out.println(" 1. Room Management");
                System.out.println(" 2. Guest Management");
                System.out.println(" 3. Room Booking");
                System.out.println(" 4. Check-In");
                System.out.println(" 5. Check-Out & Billing");
                System.out.println(" 6. Search / View Records");
                System.out.println(" 7. Exit");
                choice = readInt("Enter your choice: ");
                switch (choice) {
                    case 1: roomManagement(hotel); break;
                    case 2: guestManagement(hotel); break;
                    case 3: roomBooking(hotel); break;
                    case 4: checkIn(hotel); break;
                    case 5: checkOut(hotel); break;
                    case 6: viewRecords(hotel); break;
                    case 7: System.out.println("\nThank you for using the Hotel Management System. Goodbye!"); break;
                    default: System.out.println("Invalid choice. Please select 1-7.");
                }
            } while (choice != 7);
        } catch (NoSuchElementException e) {
            System.out.println("\nInput closed. Exiting...");
        }
    }

    // ------------------------------------------------------------------ 1. room management
    private static void roomManagement(HotelManager hotel) {
        int c;
        do {
            title("ROOM MANAGEMENT");
            System.out.println(" 1. View all rooms\n 2. View available rooms\n 3. View occupied rooms\n"
                    + " 4. Add a new room\n 5. Back to main menu");
            c = readInt("Enter your choice: ");
            switch (c) {
                case 1: hotel.displayRooms(); break;
                case 2: hotel.displayRooms(Room.AVAILABLE); break;
                case 3: hotel.displayRooms(Room.OCCUPIED); break;
                case 4:
                    try {
                        String type = choose("Room type:", HotelManager.ROOM_TYPES);
                        int number = readInt("Room number: ");
                        double price = readDouble("Price per night (Rs.): ");
                        hotel.addRoom(type, number, price);
                        System.out.println("Room " + number + " (" + type + ") added successfully.");
                    } catch (HotelException e) {
                        System.out.println("  ERROR: " + e.getMessage());
                    }
                    break;
                case 5: break;
                default: System.out.println("Invalid choice.");
            }
        } while (c != 5);
    }

    // ------------------------------------------------------------------ 2. guest management
    private static void guestManagement(HotelManager hotel) {
        int c;
        do {
            title("GUEST MANAGEMENT");
            System.out.println(" 1. Add a new guest\n 2. View all guests\n 3. Back to main menu");
            c = readInt("Enter your choice: ");
            switch (c) {
                case 1:
                    try {
                        String name = readText("Guest name: ");
                        String contact = readText("Contact number (10 digits): ");
                        String idType = choose("Identification type:", HotelManager.ID_TYPES);
                        String idNumber = readText("Identification number: ");
                        Guest g = hotel.addGuest(name, contact, idType, idNumber);
                        System.out.println("Guest registered successfully. Guest ID = " + g.getGuestId());
                    } catch (HotelException e) {
                        System.out.println("  ERROR: " + e.getMessage());
                    }
                    break;
                case 2: hotel.viewGuests(); break;
                case 3: break;
                default: System.out.println("Invalid choice.");
            }
        } while (c != 3);
    }

    // ------------------------------------------------------------------ 3. room booking
    private static void roomBooking(HotelManager hotel) {
        int c;
        do {
            title("ROOM BOOKING");
            System.out.println(" 1. Check room availability\n 2. Book a room\n 3. Back to main menu");
            c = readInt("Enter your choice: ");
            switch (c) {
                case 1:
                    String type = choose("Check availability for room type:", HotelManager.ROOM_TYPES);
                    hotel.displayRooms(Room.AVAILABLE, type);
                    break;
                case 2:
                    try {
                        int guestId = readInt("Guest ID (register new guests in Guest Management): ");
                        if (hotel.findGuest(guestId) == null) {
                            throw new HotelException("No guest with ID " + guestId + ". Please register the guest first.");
                        }
                        hotel.displayRooms(Room.AVAILABLE);
                        int roomNo = readInt("Room number to book: ");
                        LocalDate date = readDate("Check-in date");
                        Booking b = hotel.bookRoom(guestId, roomNo, date);
                        System.out.println("\nBooking successful!  Booking ID = " + b.getBookingId()
                                + " | Room " + roomNo + " | Check-in " + b.getPlannedCheckIn());
                    } catch (HotelException e) {
                        System.out.println("  ERROR: " + e.getMessage());
                    }
                    break;
                case 3: break;
                default: System.out.println("Invalid choice.");
            }
        } while (c != 3);
    }

    // ------------------------------------------------------------------ 4. check-in
    private static void checkIn(HotelManager hotel) {
        title("CHECK-IN");
        System.out.println("Bookings waiting for check-in:");
        hotel.displayBookings(Booking.BOOKED);
        try {
            int id = readInt("Enter Booking ID to check in (0 to cancel): ");
            if (id == 0) { return; }
            hotel.checkIn(id);
            System.out.println("Check-in successful. Room is now OCCUPIED.");
        } catch (HotelException e) {
            System.out.println("  ERROR: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------ 5. check-out & billing
    private static void checkOut(HotelManager hotel) {
        title("CHECK-OUT & BILLING");
        System.out.println("Guests currently checked in:");
        hotel.displayBookings(Booking.CHECKED_IN);
        try {
            int id = readInt("Enter Booking ID to check out (0 to cancel): ");
            if (id == 0) { return; }
            LocalDate out = readDate("Check-out date");
            String bill = hotel.checkOut(id, out);
            System.out.println();
            System.out.println(bill);
            System.out.println("\n(Check-out complete. Room is now AVAILABLE. Bill saved in data/bills.txt)");
        } catch (HotelException e) {
            System.out.println("  ERROR: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------ 6. search / view records
    private static void viewRecords(HotelManager hotel) {
        int c;
        do {
            title("SEARCH / VIEW RECORDS");
            System.out.println(" 1. Search guest by name or contact number\n 2. Search guest by Guest ID\n"
                    + " 3. Search booking by Booking ID\n 4. View all bookings\n"
                    + " 5. View current room status\n 6. Reprint bill of a checked-out booking\n"
                    + " 7. Back to main menu");
            c = readInt("Enter your choice: ");
            try {
                switch (c) {
                    case 1: hotel.searchGuest(readText("Enter name or contact number: ")); break;
                    case 2: hotel.searchGuest(readInt("Enter Guest ID: ")); break;
                    case 3: hotel.searchBooking(readInt("Enter Booking ID: ")); break;
                    case 4: hotel.displayBookings(); break;
                    case 5: hotel.showRoomStatusSummary(); break;
                    case 6: System.out.println("\n" + hotel.generateBill(readInt("Enter Booking ID: "))); break;
                    case 7: break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (HotelException e) {
                System.out.println("  ERROR: " + e.getMessage());
            }
        } while (c != 7);
    }
}
