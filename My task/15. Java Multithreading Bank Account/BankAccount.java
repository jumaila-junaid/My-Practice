public class BankAccount {
    // Shared balance accessed by multiple threads
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    // synchronized: only one thread can deposit or withdraw at a time
    public synchronized void deposit(double amount, String threadName) {
        balance = balance + amount;
        System.out.println(threadName + " deposited " + amount + ". Balance: " + balance);
    }

    // synchronized: check and update happen together, so no race condition
    public synchronized void withdraw(double amount, String threadName) {
        // Withdraw only if enough balance, so it never goes negative
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(threadName + " withdraw " + amount + ". Balance: " + balance);
        } else {
            System.out.println(
                    threadName + " failed to withdraw " + amount + ". Insufficient balance. Balance: " + balance);
        }
    }

    public double getBalance() {
        return balance;
    }
}
