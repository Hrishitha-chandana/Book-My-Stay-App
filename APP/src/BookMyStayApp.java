import java.util.*;

public class BookMyStayApp {

    // -------- SERVICE CLASS --------
    static class Service {
        String name;
        double cost;

        Service(String name, double cost) {
            this.name = name;
            this.cost = cost;
        }

        @Override
        public String toString() {
            return name + " (₹" + cost + ")";
        }
    }

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC7 - Add-On Service Selection");
        System.out.println("===================================\n");

        // Reservation ID
        String reservationId = "RES101";

        // -------- MAP: Reservation → List of Services --------
        Map<String, List<Service>> serviceMap = new HashMap<>();

        // Create list of selected services
        List<Service> selectedServices = new ArrayList<>();

        // Guest selects services
        selectedServices.add(new Service("Breakfast", 500));
        selectedServices.add(new Service("Airport Pickup", 1200));
        selectedServices.add(new Service("Spa", 1500));

        // Map services to reservation
        serviceMap.put(reservationId, selectedServices);

        // Display services
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Selected Add-On Services:");

        double totalCost = 0;

        for (Service s : serviceMap.get(reservationId)) {
            System.out.println("- " + s);
            totalCost += s.cost;
        }

        // Display total cost
        System.out.println("\nTotal Add-On Cost: ₹" + totalCost);

        System.out.println("\nCore booking remains unchanged.");
        System.out.println("UC7 execution completed...");
    }
}