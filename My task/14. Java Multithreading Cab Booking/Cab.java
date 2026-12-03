public class Cab {
    // true = available, false = booked
    private boolean available = true;

    // synchronized: only one thread can run this method at a time
    // (prevents race condition)
    public synchronized void bookCab(String customerName) {
        // Check and update happen together, so no double booking
        if (available) {
            available = false;
            System.out.println(customerName + " successfully booked the cab.");
        } else {
            System.out.println(customerName + " failed to book the cab. Cab is already booked.");
        }

    }

    public boolean isAvailable() {
        return available;
    }
}