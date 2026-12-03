public class CabBookingMain {
    public static void main(String[] args) throws InterruptedException {
        Cab cab = new Cab();

        Customer customer1 = new Customer("Customer 1", cab);
        Customer customer2 = new Customer("Customer 2", cab);
        Customer customer3 = new Customer("Customer 3", cab);

        // Starts the thread, which calls run()
        customer1.start();
        customer2.start();
        customer3.start();

        // Waits until the thread finishes
        customer1.join();
        customer2.join();
        customer3.join();

        System.out.println("Cab available: " + cab.isAvailable());
    }
}
