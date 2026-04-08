import java.util.*;

public class BookMyStayApp {

    // -------- SHARED INVENTORY --------
    static Map<String, Integer> inventory = new HashMap<>();

    // -------- SHARED BOOKING QUEUE --------
    static Queue<String> bookingQueue = new LinkedList<>();

    static {
        inventory.put("Deluxe", 2); // only 2 rooms
    }

    // -------- SYNCHRONIZED BOOKING METHOD --------
    static synchronized void processBooking(String guestName) {

        System.out.println(guestName + " is trying to book...");

        int available = inventory.get("Deluxe");

        if (available > 0) {
            inventory.put("Deluxe", available - 1);
            System.out.println("Booking confirmed for " + guestName);
        } else {
            System.out.println("No rooms available for " + guestName);
        }
    }

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC11 - Concurrent Booking Simulation");
        System.out.println("===================================\n");

        // Add booking requests
        bookingQueue.add("Guest1");
        bookingQueue.add("Guest2");
        bookingQueue.add("Guest3");

        // -------- MULTIPLE THREADS --------
        List<Thread> threads = new ArrayList<>();

        while (!bookingQueue.isEmpty()) {
            String guest = bookingQueue.poll();

            Thread t = new Thread(() -> processBooking(guest));
            threads.add(t);
            t.start();
        }

        // Wait for all threads to finish
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }

        // Final inventory
        System.out.println("\nFinal Inventory:");
        System.out.println("Deluxe: " + inventory.get("Deluxe"));

        System.out.println("\nSystem handled concurrent bookings safely.");
    }
}