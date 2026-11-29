// Car class, extends Vehicle and implements FuelEfficiency.

public class Car extends Vehicle implements FuelEfficiency {

    // used to calculate the mileage
    private double distance;
    private double fuelUsed;

    public Car(double distance, double fuelUsed) {
        this.distance = distance;
        this.fuelUsed = fuelUsed;
    }

    // own implementation of the abstract start()
    public void start() {
        System.out.println("Car starts with a key.");
    }

    // own implementation of the abstract stop()
    public void stop() {
        System.out.println("Car stops.");
    }

    // implements the interface method, km per litre
    public double calculateMileage() {
        return distance / fuelUsed;
    }
}
