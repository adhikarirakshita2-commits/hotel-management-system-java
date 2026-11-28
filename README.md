# Hotel Management System

A menu-driven hotel management application written in Java. It demonstrates object-oriented programming concepts and saves room, guest, booking, and billing records in local text files.

## Features

- **Room Management:** View rooms by status and add rooms.
- **Guest Management:** Add and view guest records.
- **Room Booking:** Check availability by room type and book a room.
- **Check-In:** Verify a booking and mark its room as occupied.
- **Check-Out and Billing:** Calculate the bill from the number of nights and room price, then mark the room as available.
- **Search and Records:** Search guest and booking records, check room status, and reprint bills.

The application starts with 13 default rooms. It recreates them if its data files are missing.

## Technologies and concepts

- Java
- Object-oriented programming: classes, encapsulation, inheritance, and polymorphism
- Collections with `ArrayList`
- Date handling with `LocalDate` and `LocalDateTime`
- File handling with text files
- Input validation and custom exceptions

## Requirements

- Java Development Kit (JDK) 8 or later
- `javac` and `java` available on your system PATH, or `JAVA_HOME` set

## Run on Windows

From the project folder, double-click `run.bat`. It compiles the Java source files and starts the program.

## Run manually

Open a terminal in the project folder and run:

```bash
javac -encoding UTF-8 -d out src/hotel/*.java
java -cp out hotel.Main
```

## Project structure

```text
HotelManagement/
├── README.md
├── run.bat
└── src/
    └── hotel/
        ├── Main.java
        ├── HotelManager.java
        ├── FileManager.java
        ├── HotelException.java
        ├── Person.java
        ├── Guest.java
        ├── Room.java
        ├── SingleRoom.java
        ├── DoubleRoom.java
        ├── DeluxeRoom.java
        └── Booking.java
```

## Data storage

When the program runs, it creates a `data` folder containing:

- `rooms.txt`
- `guests.txt`
- `bookings.txt`
- `bills.txt`

These files store records locally. The program uses guest contact and ID details, so do not commit real or private guest records to GitHub. Add the `data/` folder to `.gitignore` if it appears in your project.

Delete the `data` folder to reset the application; the default rooms will be recreated on the next run.
