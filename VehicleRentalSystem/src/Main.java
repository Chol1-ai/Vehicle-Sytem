import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    // Shared input scanner and rental system used throughout the console menu.
    private static final Scanner scanner = new Scanner(System.in);
    private static final RentalSystem system = new RentalSystem();

    public static void main(String[] args) {
        // Start with sample vehicles and customers.
        seedData();

        boolean running = true;
        // Keep showing the menu until the user chooses Exit.
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            // Run the selected command and show a friendly error if it fails.
            try {
                switch (choice) {
                    case "1" -> addVehicle();
                    case "2" -> addCustomer();
                    case "3" -> rentVehicle();
                    case "4" -> returnVehicle();
                    case "5" -> checkAvailability();
                    case "6" -> calculateRentalPrice();
                    case "7" -> showLastFiveRentals();
                    case "8" -> listVehicles();
                    case "9" -> running = false;
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
        System.out.println("Goodbye.");
    }

    // Display the available program options.
    private static void printMenu() {
        System.out.println("\nVEHICLE RENTAL SYSTEM");
        System.out.println("1. Add vehicle");
        System.out.println("2. Add customer");
        System.out.println("3. Rent vehicle");
        System.out.println("4. Return vehicle");
        System.out.println("5. Check availability");
        System.out.println("6. Calculate rental price");
        System.out.println("7. Show last 5 rentals for a vehicle");
        System.out.println("8. List vehicles");
        System.out.println("9. Exit");
        System.out.print("Choose an option: ");
    }

    // Collect vehicle details and add the selected type to the system.
    private static void addVehicle() {
        System.out.print("Type (car/truck/motorcycle): ");
        String type = scanner.nextLine().trim().toLowerCase();
        System.out.print("License plate: ");
        String plate = scanner.nextLine().trim();
        System.out.print("Colour: ");
        String colour = scanner.nextLine().trim();
        System.out.print("Price per day: ");
        double price = Double.parseDouble(scanner.nextLine().trim());

        Vehicle vehicle = switch (type) {
            case "car" -> new Car(plate, colour, price);
            case "truck" -> new Truck(plate, colour, price);
            case "motorcycle" -> new Motorcycle(plate, colour, price);
            default -> throw new IllegalArgumentException("Unknown vehicle type.");
        };
        system.addVehicle(vehicle);
        System.out.println("Vehicle added.");
    }

    // Collect customer details and register the customer.
    private static void addCustomer() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Address: ");
        String address = scanner.nextLine().trim();
        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());
        system.addCustomer(new Customer(name, address, age));
        System.out.println("Customer added.");
    }

    // Find a customer and vehicle, then create a rental for the entered dates.
    private static void rentVehicle() {
        System.out.print("Customer name: ");
        Customer customer = system.findCustomer(scanner.nextLine().trim());
        System.out.print("License plate: ");
        Vehicle vehicle = system.findVehicle(scanner.nextLine().trim());
        System.out.print("Start date (YYYY-MM-DD): ");
        LocalDate start = LocalDate.parse(scanner.nextLine().trim());
        System.out.print("End date (YYYY-MM-DD): ");
        LocalDate end = LocalDate.parse(scanner.nextLine().trim());

        Rental rental = system.rentVehicle(customer, vehicle, start, end);
        System.out.println("Rental created: " + rental);
    }

    // Find a vehicle and record its return date.
    private static void returnVehicle() {
        System.out.print("License plate: ");
        Vehicle vehicle = system.findVehicle(scanner.nextLine().trim());
        System.out.print("Return date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine().trim());
        system.returnVehicle(vehicle, date);
        System.out.println("Vehicle returned.");
    }

    // Check whether a vehicle is rented or free on a specific date.
    private static void checkAvailability() {
        System.out.print("License plate: ");
        Vehicle vehicle = system.findVehicle(scanner.nextLine().trim());
        System.out.print("Date to check (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine().trim());
        System.out.println("The vehicle is "
                + (system.isVehicleRented(vehicle, date) ? "RENTED" : "FREE")
                + " on " + date);
    }

    // Calculate and display the estimated total for a date range.
    private static void calculateRentalPrice() {
        System.out.print("License plate: ");
        Vehicle vehicle = system.findVehicle(scanner.nextLine().trim());
        System.out.print("Start date (YYYY-MM-DD): ");
        LocalDate start = LocalDate.parse(scanner.nextLine().trim());
        System.out.print("End date (YYYY-MM-DD): ");
        LocalDate end = LocalDate.parse(scanner.nextLine().trim());
        double total = system.calculateRentalTotal(vehicle, start, end);
        System.out.printf("Total rental price: %.2f%n", total);
    }

    // Display the five newest rental records for a selected vehicle.
    private static void showLastFiveRentals() {
        System.out.print("License plate: ");
        Vehicle vehicle = system.findVehicle(scanner.nextLine().trim());
        var rentals = system.getLastFiveRentals(vehicle);
        if (rentals.isEmpty()) {
            System.out.println("No rentals found.");
        } else {
            rentals.forEach(System.out::println);
        }
    }

    // Print every vehicle and whether it is currently rented.
    private static void listVehicles() {
        if (system.getVehicles().isEmpty()) {
            System.out.println("No vehicles.");
            return;
        }
        for (Vehicle vehicle : system.getVehicles()) {
            String status = system.isVehicleRented(vehicle, LocalDate.now()) ? "RENTED" : "FREE";
            System.out.println(vehicle.getVehicleType() + " | " + vehicle.getLicensePlate()
                    + " | " + vehicle.getColour()
                    + " | " + vehicle.getPricePerDay() + " per day | " + status);
        }
    }

    // Load sample data when the application starts.
    private static void seedData() {
        system.addVehicle(new Car("KAA-001A", "Blue", 80.0));
        system.addVehicle(new Truck("KBB-002B", "White", 140.0));
        system.addVehicle(new Motorcycle("KCC-003C", "Black", 45.0));
        system.addCustomer(new Customer("John Doe", "Kampala", 30));
        system.addCustomer(new Customer("Jane Smith", "Entebbe", 27));
    }
}
