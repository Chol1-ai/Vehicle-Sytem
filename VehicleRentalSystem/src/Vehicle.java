public abstract class Vehicle {
    // Store the common details shared by every vehicle type.
    private final String licensePlate;
    private String colour;
    private double pricePerDay;

    // Initialize a vehicle with an identity, colour, and daily rental price.
    public Vehicle(String licensePlate, String colour, double pricePerDay) {
        this.licensePlate = licensePlate;
        this.colour = colour;
        this.pricePerDay = pricePerDay;
    }

    // Provide and update access to the vehicle's common properties.
    public String getLicensePlate() {
        return licensePlate;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    // Vehicle subclasses must provide their specific type name.
    public abstract String getVehicleType();
}