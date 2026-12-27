//Jayden Baidoo | 22433427, Q2 - Inheritance
public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare *= 1.20;
        }

        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + airConditioned;
    }

    // @Override
    // public String getRegistrationNumber() {
    //     return "TAXI-123";
    //  }
}
