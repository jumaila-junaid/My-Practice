public class BankAccountMain {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount(500);

        DepositThread deposit1 = new DepositThread("Deposit-1", account, 200);
        DepositThread deposit2 = new DepositThread("Deposit-2", account, 300);
        WithdrawThread withdraw1 = new WithdrawThread("Withdraw-1", account, 400);
        WithdrawThread withdraw2 = new WithdrawThread("Withdraw-2", account, 600);
        WithdrawThread withdraw3 = new WithdrawThread("Withdraw-3", account, 500);

        // Starts the thread, which calls run()
        deposit1.start();
        deposit2.start();
        withdraw1.start();
        withdraw2.start();
        withdraw3.start();

        // Waits until the thread finishes
        deposit1.join();
        deposit2.join();
        withdraw1.join();
        withdraw2.join();
        withdraw3.join();

        System.out.println("Final Balance: " + account.getBalance());
    }
}
