public class Truck extends Vehicle {
    // Create a truck using the common vehicle properties.
    public Truck(String licensePlate, String colour, double pricePerDay) {
        super(licensePlate, colour, pricePerDay);
    }

    @Override
    // Identify this vehicle as a truck.
    public String getVehicleType() {
        return "Truck";
    }
}
