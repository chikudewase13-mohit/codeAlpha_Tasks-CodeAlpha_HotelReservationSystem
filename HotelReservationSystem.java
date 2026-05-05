import java.io.*;
import java.util.*;
class Room {
    int roomNumber;
    String category;
    boolean isBooked;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.isBooked = false;
    }
}

class Reservation {
    String customerName;
    int roomNumber;
    String category;

    Reservation(String customerName, int roomNumber, String category) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
    }

    public String toString() {
        return customerName + "," + roomNumber + "," + category;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static final String FILE_NAME = "bookings.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        addRooms();
        loadFromFile();

        while (true) {
            System.out.println("\n--- HOTEL MENU ---");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: viewRooms(); break;
                case 2: bookRoom(sc); break;
                case 3: cancelRoom(sc); break;
                case 4: viewBookings(); break;
                case 5: saveToFile(); System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void addRooms() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
    }

    static void viewRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.println("Room " + r.roomNumber + " - " + r.category);
            }
        }
    }

    static void bookRoom(Scanner sc) {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter room number: ");
        int number = sc.nextInt();
        sc.nextLine();

        for (Room r : rooms) {
            if (r.roomNumber == number && !r.isBooked) {
                r.isBooked = true;
                reservations.add(new Reservation(name, number, r.category));
                System.out.println("Payment successful!");
                System.out.println("Room booked successfully.");
                return;
            }
        }
        System.out.println("Room not available.");
    }

    static void cancelRoom(Scanner sc) {
        System.out.print("Enter room number to cancel: ");
        int number = sc.nextInt();
        sc.nextLine();

        Iterator<Reservation> it = reservations.iterator();
        while (it.hasNext()) {
            Reservation res = it.next();
            if (res.roomNumber == number) {
                it.remove();
                for (Room r : rooms) {
                    if (r.roomNumber == number) {
                        r.isBooked = false;
                    }
                }
                System.out.println("Reservation cancelled.");
                return;
            }
        }
        System.out.println("Reservation not found.");
    }

    static void viewBookings() {
        System.out.println("\nBooking Details:");
        for (Reservation r : reservations) {
            System.out.println("Name: " + r.customerName +
                    " | Room: " + r.roomNumber +
                    " | Category: " + r.category);
        }
    }

    static void saveToFile() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME));
            for (Reservation r : reservations) {
                pw.println(r);
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    static void loadFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            Scanner fileSc = new Scanner(file);
            while (fileSc.hasNextLine()) {
                String line = fileSc.nextLine();
                String[] data = line.split(",");

                String name = data[0];
                int number = Integer.parseInt(data[1]);
                String category = data[2];

                reservations.add(new Reservation(name, number, category));

                for (Room r : rooms) {
                    if (r.roomNumber == number) {
                        r.isBooked = true;
                    }
                }
            }
            fileSc.close();
        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }
}