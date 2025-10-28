import java.util.ArrayList;
import java.util.Scanner;

class Destination {
    private String name;
    private double price;

    public Destination(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class Booking {
    private String customerName;
    private Destination destination;

    public Booking(String customerName, Destination destination) {
        this.customerName = customerName;
        this.destination = destination;
    }

    public void displayBooking() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Destination: " + destination.getName());
        System.out.println("Price: $" + destination.getPrice());
    }
}

public class TravelManagementSystem {
    private static ArrayList<Destination> destinations = new ArrayList<>();
    private static ArrayList<Booking> bookings = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        destinations.add(new Destination("Paris", 1200));
        destinations.add(new Destination("New York", 900));
        destinations.add(new Destination("Tokyo", 1500));
        destinations.add(new Destination("Sydney", 1300));

        int choice;
        do {
            System.out.println("\n--- Travel Management System ---");
            System.out.println("1. View Destinations");
            System.out.println("2. Book a Trip");
            System.out.println("3. View Bookings");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline

            switch (choice) {
                case 1:
                    viewDestinations();
                    break;
                case 2:
                    bookTrip();
                    break;
                case 3:
                    viewBookings();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 4);
    }

    public static void viewDestinations() {
        System.out.println("\nAvailable Destinations:");
        for (int i = 0; i < destinations.size(); i++) {
            Destination d = destinations.get(i);
            System.out.println((i + 1) + ". " + d.getName() + " - $" + d.getPrice());
        }
    }

    public static void bookTrip() {
        System.out.print("Enter your name: ");
        String customerName = scanner.nextLine();

        System.out.println("Choose a destination:");
        viewDestinations();
        System.out.print("Enter the destination number: ");
        int destinationIndex = scanner.nextInt() - 1;
        scanner.nextLine(); // Consume the newline

        if (destinationIndex >= 0 && destinationIndex < destinations.size()) {
            Destination chosenDestination = destinations.get(destinationIndex);
            bookings.add(new Booking(customerName, chosenDestination));
            System.out.println("Booking confirmed for " + customerName + " to " + chosenDestination.getName());
        } else {
            System.out.println("Invalid destination selection.");
        }
    }

    public static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings made yet.");
        } else {
            System.out.println("\nCurrent Bookings:");
            for (Booking booking : bookings) {
                booking.displayBooking();
                System.out.println("----------------------");
            }
        }
    }
}
