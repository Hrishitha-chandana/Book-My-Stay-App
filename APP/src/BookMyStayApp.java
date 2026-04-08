import java.util.*;

public class BookMyStayApp {

    // -------- RESERVATION CLASS --------
    static class Reservation {
        String reservationId;
        String roomType;
        String roomId;

        Reservation(String reservationId, String roomType, String roomId) {
            this.reservationId = reservationId;
            this.roomType = roomType;
            this.roomId = roomId;
        }
    }

    // -------- INVENTORY --------
    static Map<String, Integer> inventory = new HashMap<>();

    // -------- BOOKINGS --------
    static Map<String, Reservation> bookings = new HashMap<>();

    // -------- STACK (ROLLBACK) --------
    static Stack<String> releasedRooms = new Stack<>();

    static {
        inventory.put("Standard", 1);
        inventory.put("Deluxe", 1);
        inventory.put("Suite", 1);
    }

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC10 - Booking Cancellation & Rollback");
        System.out.println("===================================\n");

        // Simulate booking
        Reservation r1 = new Reservation("RES101", "Deluxe", "D1");
        bookings.put(r1.reservationId, r1);
        inventory.put("Deluxe", inventory.get("Deluxe") - 1);

        System.out.println("Booking confirmed for: " + r1.reservationId);

        // -------- CANCEL --------
        String cancelId = "RES101";

        if (!bookings.containsKey(cancelId)) {
            System.out.println("Error: Reservation does not exist.");
        } else {

            Reservation res = bookings.get(cancelId);

            // Rollback tracking
            releasedRooms.push(res.roomId);

            // Restore inventory
            inventory.put(res.roomType, inventory.get(res.roomType) + 1);

            // Remove booking
            bookings.remove(cancelId);

            System.out.println("\nBooking cancelled: " + cancelId);
            System.out.println("Room released: " + res.roomId);
        }

        // Display inventory
        System.out.println("\nUpdated Inventory:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Show rollback stack
        System.out.println("\nRollback Stack (LIFO): " + releasedRooms);

        System.out.println("\nSystem state restored successfully.");
    }
}