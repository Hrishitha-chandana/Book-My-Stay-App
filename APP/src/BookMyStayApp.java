import java.util.*;

public class BookMyStayApp {

    // -------- RESERVATION CLASS --------
    static class Reservation {
        String reservationId;
        String guestName;
        String roomType;

        Reservation(String reservationId, String guestName, String roomType) {
            this.reservationId = reservationId;
            this.guestName = guestName;
            this.roomType = roomType;
        }

        @Override
        public String toString() {
            return "Reservation ID: " + reservationId +
                    ", Guest: " + guestName +
                    ", Room: " + roomType;
        }
    }

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC8 - Booking History & Reporting");
        System.out.println("===================================\n");

        // -------- BOOKING HISTORY (List) --------
        List<Reservation> bookingHistory = new ArrayList<>();

        // Simulate confirmed bookings
        bookingHistory.add(new Reservation("RES101", "Diya", "Deluxe"));
        bookingHistory.add(new Reservation("RES102", "Rahul", "Suite"));
        bookingHistory.add(new Reservation("RES103", "Ananya", "Standard"));

        // -------- DISPLAY BOOKING HISTORY --------
        System.out.println("Booking History (Chronological Order):\n");

        for (Reservation r : bookingHistory) {
            System.out.println(r);
        }

        // -------- REPORT GENERATION --------
        System.out.println("\n========= Booking Summary Report =========");

        System.out.println("Total Bookings: " + bookingHistory.size());

        // Count by room type
        Map<String, Integer> roomCount = new HashMap<>();

        for (Reservation r : bookingHistory) {
            roomCount.put(r.roomType,
                    roomCount.getOrDefault(r.roomType, 0) + 1);
        }

        System.out.println("\nRoom Type Distribution:");
        for (Map.Entry<String, Integer> entry : roomCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\nReporting completed without modifying booking history.");
        System.out.println("UC8 execution completed...");
    }
}