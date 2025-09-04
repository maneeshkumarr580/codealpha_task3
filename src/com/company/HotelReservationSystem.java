import java.util.*;
class Room {
    int roomNumber;
    String category;
    boolean booked;
    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.booked = false;
    }
}
class Reservation {
    int reservationId;
    String customerName;
    Room room;
    Reservation(int reservationId, String customerName, Room room) {
        this.reservationId = reservationId;
        this.customerName = customerName;
        this.room = room;
    }
}
public class HotelReservationSystem {
    static List<Room> rooms = new ArrayList<>();
    static List<Reservation> reservations = new ArrayList<>();
    static int reservationCounter = 1;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        initializeRooms();
        while (true) {
            System.out.println("1. Search Rooms");
            System.out.println("2. Book suitable Room");
            System.out.println("3. Cancel the  Reservation");
            System.out.println("4. View Reservations");
            System.out.println("5. Exit");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) searchRooms();
            else if (choice == 2) bookRoom(sc);
            else if (choice == 3) cancelReservation(sc);
            else if (choice == 4) viewReservations();
            else if (choice == 5) break;
        }
        sc.close();
    }
    static void initializeRooms() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
    }
    static void searchRooms() {
        for (Room r : rooms) {
            if (!r.booked) System.out.println("Room " + r.roomNumber + " (" + r.category + ")");
        }
    }
    static void bookRoom(Scanner sc) {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter room number: ");
        int num = sc.nextInt();
        for (Room r : rooms) {
            if (r.roomNumber == num && !r.booked) {
                r.booked = true;
                reservations.add(new Reservation(reservationCounter++, name, r));
                System.out.println("Booking confirmed for Room " + num + ". Payment successful.");
                return;
            }
        }
        System.out.println("Room not available.");
    }
    static void cancelReservation(Scanner sc) {
        System.out.print("Enter reservation ID: ");
        int id = sc.nextInt();
        Iterator<Reservation> it = reservations.iterator();
        while (it.hasNext()) {
            Reservation res = it.next();
            if (res.reservationId == id) {
                res.room.booked = false;
                it.remove();
                System.out.println("Reservation cancelled.");
                return;
            }
        }
        System.out.println("Reservation not found.");
    }
    static void viewReservations() {
        for (Reservation res : reservations) {
            System.out.println("ID: " + res.reservationId + ", Name: " + res.customerName + ", Room: " + res.room.roomNumber + " (" + res.room.category + ")");
        }
    }
}