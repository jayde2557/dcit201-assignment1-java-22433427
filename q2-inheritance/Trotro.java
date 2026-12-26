package q2-inheritance;

public class Trotro extends Vehicle {
    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override
    public void getDetails() {
        super.getDetails();
        System.out.println("Route: " + route);
    }
    
}
