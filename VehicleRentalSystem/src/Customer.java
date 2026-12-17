public class Customer {
    // Store customer details; the name cannot change after creation.
    private final String name;
    private String address;
    private int age;

    // Create a customer and validate their name and minimum age.
    public Customer(String name, String address, int age) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required.");
        }
        if (age < 18) {
            throw new IllegalArgumentException("Customer must be at least 18 years old.");
        }
        this.name = name.trim();
        this.address = address == null ? "" : address.trim();
        this.age = age;
    }

    // Provide access to the customer's stored details.
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getAge() {
        return age;
    }

    @Override
    // Format customer details for display in the console.
    public String toString() {
        return name + " | Address: " + address + " | Age: " + age;
    }
}
