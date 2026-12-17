import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class RentalSystem {
    // Store all vehicles, customers, and rental records managed by the system.
    private final List<Vehicle> vehicles = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<Rental> rentals = new ArrayList<>();

    // Add a vehicle only when its license plate is not already registered.
    public void addVehicle(Vehicle vehicle) {
        vehicles.stream()
                .filter(v -> v.getLicensePlate().equalsIgnoreCase(vehicle.getLicensePlate()))
                .findFirst()
                .ifPresent(v -> {
                    throw new IllegalArgumentException("Vehicle already exists.");
                });
        vehicles.add(vehicle);
    }

    // Register a new customer in the system.
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    // Create a rental unless the vehicle is already booked for overlapping dates.
    public Rental rentVehicle(Customer customer, Vehicle vehicle,
                              LocalDate startDate, LocalDate endDate) {
        boolean overlaps = rentals.stream()
                .filter(r -> r.getVehicle().equals(vehicle))
                .filter(r -> !r.isReturned())
                .anyMatch(r -> !endDate.isBefore(r.getStartDate())
                        && !startDate.isAfter(r.getEndDate()));
        if (overlaps) {
            throw new IllegalArgumentException("Vehicle is already rented for those dates.");
        }
        Rental rental = new Rental(customer, vehicle, startDate, endDate);
        rentals.add(rental);
        return rental;
    }

    // Find and return the vehicle's active rental.
    public void returnVehicle(Vehicle vehicle, LocalDate returnDate) {
        Rental rental = rentals.stream()
                .filter(r -> r.getVehicle().equals(vehicle))
                .filter(r -> !r.isReturned())
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No active rental found."));
        rental.returnVehicle(returnDate);
    }

    // Check whether a vehicle has an active rental on the selected date.
    public boolean isVehicleRented(Vehicle vehicle, LocalDate date) {
        return rentals.stream().anyMatch(r ->
                r.getVehicle().equals(vehicle) && r.isActiveOn(date));
    }

    // Calculate a rental cost directly from the date range and daily price.
    public double calculateRentalTotal(Vehicle vehicle, LocalDate startDate, LocalDate endDate) {
        long days = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate) + 1;
        if (days < 1) {
            throw new IllegalArgumentException("End date cannot be before start date.");
        }
        return days * vehicle.getPricePerDay();
    }

    // Return up to five most recent rentals for a vehicle.
    public List<Rental> getLastFiveRentals(Vehicle vehicle) {
        return rentals.stream()
                .filter(r -> r.getVehicle().equals(vehicle))
                .sorted(Comparator.comparing(Rental::getStartDate).reversed())
                .limit(5)
                .collect(Collectors.toList());
    }

    // Provide access to the stored collections.
    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    // Search for a vehicle or customer using a plate number or name.
    public Vehicle findVehicle(String licensePlate) {
        return vehicles.stream()
                .filter(v -> v.getLicensePlate().equalsIgnoreCase(licensePlate))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found."));
    }

    public Customer findCustomer(String name) {
        return customers.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Customer not found."));
    }
}
