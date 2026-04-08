import java.io.*;
import java.util.*;

public class BookMyStayApp {

    // -------- RESERVATION CLASS --------
    static class Reservation implements Serializable {
        String reservationId;
        String roomType;

        Reservation(String reservationId, String roomType) {
            this.reservationId = reservationId;
            this.roomType = roomType;
        }

        @Override
        public String toString() {
            return reservationId + " (" + roomType + ")";
        }
    }

    // -------- SYSTEM STATE CLASS --------
    static class SystemState implements Serializable {
        Map<String, Integer> inventory;
        List<Reservation> bookings;

        SystemState(Map<String, Integer> inventory, List<Reservation> bookings) {
            this.inventory = inventory;
            this.bookings = bookings;
        }
    }

    static final String FILE_NAME = "system_state.ser";

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC12 - Data Persistence & Recovery");
        System.out.println("===================================\n");

        Map<String, Integer> inventory = new HashMap<>();
        List<Reservation> bookings = new ArrayList<>();

        // -------- TRY TO LOAD EXISTING DATA --------
        SystemState state = loadState();

        if (state != null) {
            inventory = state.inventory;
            bookings = state.bookings;
            System.out.println("System state restored from file.\n");
        } else {
            // Initialize default data
            inventory.put("Standard", 2);
            inventory.put("Deluxe", 1);

            bookings.add(new Reservation("RES101", "Deluxe"));
            inventory.put("Deluxe", inventory.get("Deluxe") - 1);

            System.out.println("No previous data found. Initialized new system.\n");
        }

        // -------- DISPLAY CURRENT STATE --------
        System.out.println("Current Bookings:");
        for (Reservation r : bookings) {
            System.out.println(r);
        }

        System.out.println("\nCurrent Inventory:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // -------- SAVE STATE BEFORE EXIT --------
        saveState(new SystemState(inventory, bookings));

        System.out.println("\nSystem state saved successfully.");
    }

    // -------- SAVE METHOD --------
    static void saveState(SystemState state) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(state);

        } catch (IOException e) {
            System.out.println("Error saving system state.");
        }
    }

    // -------- LOAD METHOD --------
    static SystemState loadState() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            return (SystemState) ois.readObject();

        } catch (Exception e) {
            // Handles missing or corrupted file
            return null;
        }
    }
}