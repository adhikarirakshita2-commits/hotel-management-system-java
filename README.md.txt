
HOW TO RUN
  Windows (easiest): extract the zip, open the HotelManagement folder,
                     double-click  run.bat
  Manual (any OS), from inside the HotelManagement folder:
      javac -d out src/hotel/*.java
      java -cp out hotel.Main
  Needs: Java JDK 8 or newer (javac must work).

MODULES (Main Menu)
  1 Room Management        view all / available / occupied rooms, add a room
  2 Guest Management       add guest (name, contact, ID details), view guests
  3 Room Booking           check availability by room type, book a room
  4 Check-In               verify booking, room becomes OCCUPIED
  5 Check-Out & Billing    nights x price, final bill, room becomes AVAILABLE
  6 Search / View Records  search guests/bookings, room status, reprint bill
  7 Exit

DATA FILES (created automatically in the "data" folder)
  rooms.txt  guests.txt  bookings.txt  bills.txt
  Delete the "data" folder to reset the system (13 default rooms are recreated).

SOURCE FILES (package "hotel", folder src/hotel)
  Main.java          menu, Scanner input, switch / loops
  HotelManager.java  logic of all 6 modules, method overloading, ArrayList, dates
  Person.java        base class                 (inheritance, encapsulation)
  Guest.java         extends Person             (inheritance, overriding)
  Room.java          abstract base class        (polymorphism, constructors)
  SingleRoom / DoubleRoom / DeluxeRoom          (inheritance, polymorphism)
  Booking.java       booking record, LocalDate  (date handling)
  FileManager.java   read/write text files      (file handling, try-catch)
  HotelException.java custom exception          (exception handling)

JAVA TOPICS FROM THE SYNOPSIS -> WHERE USED
  Classes/Objects, Encapsulation ... all classes (private fields + getters/setters)
  Inheritance ....................... Person>Guest, Room>Single/Double/Deluxe
  Polymorphism ...................... Room.getType()/getFacilities() overridden
  Constructors ...................... Room (overloaded), Booking (overloaded)
  Method overloading ................ displayRooms(), searchGuest(), generateBill()
  Arrays / ArrayList ................ ROOM_TYPES[], ID_TYPES[], ArrayList<Room/Guest/Booking>
  String handling ................... split, trim, matches, toUpperCase, format
  if-else / switch .................. validation and every menu
  for / while / do-while ............ listing, input loops, menus
  Exception handling ................ try-catch, HotelException, NumberFormatException
  File handling ..................... FileManager (BufferedReader / PrintWriter)
  Packages & access modifiers ....... package hotel; public/private/protected/package-private
  Scanner ........................... Main.java
  Date and time ..................... LocalDate, LocalDateTime, ChronoUnit
