public class Car extends Vehicle {
    // Create a car using the common vehicle properties.
    public Car(String licensePlate, String colour, double pricePerDay) {
        super(licensePlate, colour, pricePerDay);
    }

    @Override
    // Identify this vehicle as a car.
    public String getVehicleType() {
        return "Car";
    }
}
