import java.util.*;

public class BookMyStayApp {

    // -------- CUSTOM EXCEPTION --------
    static class InvalidBookingException extends Exception {
        public InvalidBookingException(String message) {
            super(message);
        }
    }

    // -------- VALID ROOM TYPES --------
    static Set<String> validRooms = new HashSet<>(
            Arrays.asList("Standard", "Deluxe", "Suite")
    );

    // -------- ROOM INVENTORY --------
    static Map<String, Integer> inventory = new HashMap<>();

    static {
        inventory.put("Standard", 2);
        inventory.put("Deluxe", 1);
        inventory.put("Suite", 1);
    }

    // -------- VALIDATION METHOD --------
    static void validateBooking(String roomType) throws InvalidBookingException {

        // Validate room type
        if (!validRooms.contains(roomType)) {
            throw new InvalidBookingException("Invalid room type selected.");
        }

        // Validate availability
        if (inventory.get(roomType) <= 0) {
            throw new InvalidBookingException("No rooms available for " + roomType);
        }
    }

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC9 - Error Handling & Validation");
        System.out.println("===================================\n");

        String roomType = "Suite"; // try changing this to test

        try {
            System.out.println("Attempting booking for: " + roomType);

            // VALIDATE BEFORE PROCESSING
            validateBooking(roomType);

            // Update inventory (only if valid)
            inventory.put(roomType, inventory.get(roomType) - 1);

            System.out.println("Booking confirmed successfully!");

        } catch (InvalidBookingException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Show remaining inventory
        System.out.println("\nRemaining Inventory:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\nSystem continues running safely...");
    }
}