//Jayden Baidoo | 22433427, Q2 - Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 5.00, "Accra-Kasoa"),
                new Taxi("GR-5678-25", 4.00, true),
                new IntercityBus("GT-2345-23", 45, 20.00, "STC"),
                new VipBus("GT-6789-24", 30, 50.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicle.calculateFare(20));
            System.out.println();
        }
    }
}
