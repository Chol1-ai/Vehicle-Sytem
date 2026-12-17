import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {
    // The customer, vehicle and rental period stored for this rental.
    private final Customer customer;
    private final Vehicle vehicle;
    private final LocalDate startDate;
    private LocalDate endDate;
    private boolean returned;

    // Create a rental and validate that the end date is not before the start date.
    public Rental(Customer customer, Vehicle vehicle, LocalDate startDate, LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date.");
        }
        this.customer = customer;
        this.vehicle = vehicle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.returned = false;
    }

    // Provide read-only access to the rental details.
    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public boolean isReturned() {
        return returned;
    }

    // Count both the start date and end date as rental days.
    public long getNumberOfDays() {
        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        return Math.max(1, days);
    }

    // Calculate the rental cost using the number of days and the daily vehicle rate.
    public double calculateTotal() {
        return getNumberOfDays() * vehicle.getPricePerDay();
    }

    // Mark the vehicle as returned and update the rental's end date.
    public void returnVehicle(LocalDate returnDate) {
        if (returnDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Return date cannot be before rental start date.");
        }
        this.endDate = returnDate;
        this.returned = true;
    }

    // Check whether this rental is currently active on a specific date.
    public boolean isActiveOn(LocalDate date) {
        return !returned && !date.isBefore(startDate) && !date.isAfter(endDate);
    }

    @Override
    // Format all useful rental information for console display.
    public String toString() {
        return customer.getName()
                + " rented " + vehicle.getVehicleType() + " " + vehicle.getLicensePlate()
                + " from " + startDate + " to " + endDate
                + " | Total: " + String.format("%.2f", calculateTotal())
                + " | " + (returned ? "Returned" : "Active");
    }
}
