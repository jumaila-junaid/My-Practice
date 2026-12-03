// Each customer is a separate thread
public class Customer extends Thread {
    private String customerName;
    private Cab cab;

    // All customers share the same Cab object
    public Customer(String customerName, Cab cab) {
        this.customerName = customerName;
        this.cab = cab;
    }

    @Override
    // Runs automatically when the thread starts
    public void run() {
        cab.bookCab(customerName);
    }
}