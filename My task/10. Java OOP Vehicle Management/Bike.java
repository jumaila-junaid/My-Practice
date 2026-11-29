// Bike class, extends Vehicle and implements FuelEfficiency.

public class Bike extends Vehicle implements FuelEfficiency {

    // used to calculate the mileage
    private double distance;
    private double fuelUsed;

    public Bike(double distance, double fuelUsed) {
        this.distance = distance;
        this.fuelUsed = fuelUsed;
    }

    // own implementation of the abstract start()
    public void start() {
        System.out.println("Bike starts with a kick.");
    }

    // own implementation of the abstract stop()
    public void stop() {
        System.out.println("Bike stops.");
    }

    // implements the interface method, km per litre
    public double calculateMileage() {
        return distance / fuelUsed;
    }
}
