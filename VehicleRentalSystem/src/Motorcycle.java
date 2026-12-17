public class Motorcycle extends Vehicle {
    // Create a motorcycle using the common vehicle properties.
    public Motorcycle(String licensePlate, String colour, double pricePerDay) {
        super(licensePlate, colour, pricePerDay);
    }

    @Override
    // Identify this vehicle as a motorcycle.
    public String getVehicleType() {
        return "Motorcycle";
    }
}
