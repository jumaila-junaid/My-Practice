public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Throws the custom exception if balance is not enough
    public void withdraw(double amount) throws InsufficientBalanceException {
        // Check whether the requested amount exceeds the balance
        if (amount > balance) {
            // Creates and throws the custom exception
            throw new InsufficientBalanceException("Insufficient balance. Available balance is " + balance);
        }
        balance = balance - amount;
        System.out.println("Withdrawal successful. Remaining balance is " + balance);
    }

    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
}
