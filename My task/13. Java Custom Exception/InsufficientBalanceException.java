// Custom exception thrown when the withdrawal amount exceeds the balance

public class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        // Passes the message to the Exception class
        super(message);
    }
}
