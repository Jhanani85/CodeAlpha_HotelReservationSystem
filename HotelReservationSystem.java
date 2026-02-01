import java.util.ArrayList;
import java.util.Scanner;

// Room class
class Room {
    int roomNumber;
    String category;
    double price;
    boolean isBooked;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isBooked = false;
    }
}

// Reservation class
class Reservation {
    String customerName;
    Room room;

    Reservation(String customerName, Room room) {
        this.customerName = customerName;
        this.room = room;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Adding rooms
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Standard", 2000));
        rooms.add(new Room(201, "Deluxe", 3500));
        rooms.add(new Room(202, "Deluxe", 3500));
        rooms.add(new Room(301, "Suite", 5000));

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Reservations");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;

                case 2:
                    bookRoom(sc);
                    break;

                case 3:
                    cancelReservation(sc);
                    break;

                case 4:
                    viewReservations();
                    break;

                case 5:
                    System.out.println("Thank you for using Hotel Reservation System!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // View available rooms
    static void viewAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        boolean available = false;

        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.println("Room No: " + r.roomNumber +
                        " | Category: " + r.category +
                        " | Price: Rs." + r.price);
                available = true;
            }
        }

        if (!available) {
            System.out.println("No rooms available.");
        }
    }

    // Book room
    static void bookRoom(Scanner sc) {
        viewAvailableRooms();
        System.out.print("\nEnter room number to book: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        for (Room r : rooms) {
            if (r.roomNumber == roomNo && !r.isBooked) {
                System.out.print("Enter customer name: ");
                String name = sc.nextLine();

                System.out.println("Processing payment of Rs." + r.price + "...");
                System.out.println("Payment successful!");

                r.isBooked = true;
                reservations.add(new Reservation(name, r));

                System.out.println("Room booked successfully!");
                return;
            }
        }

        System.out.println("Invalid room number or room already booked.");
    }

    // Cancel reservation
    static void cancelReservation(Scanner sc) {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        viewReservations();
        System.out.print("\nEnter room number to cancel reservation: ");
        int roomNo = sc.nextInt();

        for (Reservation res : reservations) {
            if (res.room.roomNumber == roomNo) {
                res.room.isBooked = false;
                reservations.remove(res);
                System.out.println("Reservation cancelled successfully!");
                return;
            }
        }

        System.out.println("Reservation not found.");
    }

    // View reservations
    static void viewReservations() {
        System.out.println("\n--- Current Reservations ---");

        if (reservations.isEmpty()) {
            System.out.println("No active reservations.");
            return;
        }

        for (Reservation res : reservations) {
            System.out.println("Customer: " + res.customerName +
                    " | Room No: " + res.room.roomNumber +
                    " | Category: " + res.room.category);
        }
    }
}
