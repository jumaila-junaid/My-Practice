// Thread that withdraws money from the shared account

public class WithdrawThread extends Thread {
    private BankAccount account;
    private double amount;

    public WithdrawThread(String name, BankAccount account, double amount) {
        // Sets the thread name
        super(name);
        this.account = account;
        this.amount = amount;
    }

    @Override
    // Runs when the thread starts
    public void run() {
        account.withdraw(amount, getName());
    }
}
