// Main class to test the Vehicle Management System.

public class VehicleMain {
    public static void main(String[] args) {

        // car object and its methods
        Car car = new Car(300, 20);
        car.start();
        car.stop();
        System.out.println("Car mileage: " + car.calculateMileage() + " km/l");

        // bike object and its methods, same method names but different output
        Bike bike = new Bike(200, 4);
        bike.start();
        bike.stop();
        System.out.println("Bike mileage: " + bike.calculateMileage() + " km/l");
    }
}
