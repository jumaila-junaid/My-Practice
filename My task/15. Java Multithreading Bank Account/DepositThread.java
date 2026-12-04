// Thread that deposits money into the shared account

public class DepositThread extends Thread {
    private BankAccount account;
    private double amount;

    public DepositThread(String name, BankAccount account, double amount) {
        // Sets the thread name
        super(name);
        this.account = account;
        this.amount = amount;
    }

    @Override
    // Runs when the thread starts
    public void run() {
        account.deposit(amount, getName());
    }
}
