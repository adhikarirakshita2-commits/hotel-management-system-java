package hotel;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * File Handling: all records are stored as text files inside the "data" folder,
 * so nothing is lost when the program is closed.
 * (No access modifier on the methods = package-private: usable only inside package "hotel".)
 */
class FileManager {
    private static final String DIR = "data";
    private static final String ROOMS = DIR + File.separator + "rooms.txt";
    private static final String GUESTS = DIR + File.separator + "guests.txt";
    private static final String BOOKINGS = DIR + File.separator + "bookings.txt";
    private static final String BILLS = DIR + File.separator + "bills.txt";

    private static ArrayList<String> readLines(String path) {
        ArrayList<String> lines = new ArrayList<String>();
        File f = new File(path);
        if (!f.exists()) {
            return lines;                                   // first run: nothing saved yet
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Warning: could not read " + path + " (" + e.getMessage() + ")");
        }
        return lines;
    }

    private static void writeLines(String path, ArrayList<String> lines) {
        new File(DIR).mkdirs();
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            for (String l : lines) {
                pw.println(l);
            }
        } catch (IOException e) {
            System.out.println("Warning: could not save " + path + " (" + e.getMessage() + ")");
        }
    }

    static ArrayList<Room> loadRooms() {
        ArrayList<Room> list = new ArrayList<Room>();
        for (String line : readLines(ROOMS)) {
            try {
                list.add(Room.fromFileString(line));
            } catch (Exception e) {
                System.out.println("Skipped a damaged line in rooms.txt: " + line);
            }
        }
        return list;
    }

    static ArrayList<Guest> loadGuests() {
        ArrayList<Guest> list = new ArrayList<Guest>();
        for (String line : readLines(GUESTS)) {
            try {
                list.add(Guest.fromFileString(line));
            } catch (Exception e) {
                System.out.println("Skipped a damaged line in guests.txt: " + line);
            }
        }
        return list;
    }

    static ArrayList<Booking> loadBookings() {
        ArrayList<Booking> list = new ArrayList<Booking>();
        for (String line : readLines(BOOKINGS)) {
            try {
                list.add(Booking.fromFileString(line));
            } catch (Exception e) {
                System.out.println("Skipped a damaged line in bookings.txt: " + line);
            }
        }
        return list;
    }

    static void saveAll(ArrayList<Room> rooms, ArrayList<Guest> guests, ArrayList<Booking> bookings) {
        ArrayList<String> r = new ArrayList<String>();
        for (Room room : rooms) { r.add(room.toFileString()); }
        ArrayList<String> g = new ArrayList<String>();
        for (Guest guest : guests) { g.add(guest.toFileString()); }
        ArrayList<String> b = new ArrayList<String>();
        for (Booking booking : bookings) { b.add(booking.toFileString()); }
        writeLines(ROOMS, r);
        writeLines(GUESTS, g);
        writeLines(BOOKINGS, b);
    }

    /** Adds a generated bill to the end of data/bills.txt */
    static void appendBill(String bill) {
        new File(DIR).mkdirs();
        try (PrintWriter pw = new PrintWriter(new FileWriter(BILLS, true))) {
            pw.println(bill);
            pw.println();
        } catch (IOException e) {
            System.out.println("Warning: could not save bill (" + e.getMessage() + ")");
        }
    }
}
