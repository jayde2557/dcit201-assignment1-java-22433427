package q2-inheritance;

public class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    private final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public double getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        if (km < 0) {
            throw new IllegalArgumentException("Distance cannot be negative.");
        }
        return baseFare + (RATE_PER_KM * km);
    }

    public void getDetails() {
        System.out.println("Reg: " + registrationNumber + "|" + "Capacity: " + capacity);
    }

}
