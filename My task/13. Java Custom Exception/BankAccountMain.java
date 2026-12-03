import java.util.InputMismatchException;
import java.util.Scanner;

public class BankAccountMain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BankAccount account = new BankAccount("1001", "Kumar", 5000);

        account.displayAccountDetails();

        // Risky code: withdraw may throw the custom exception
        try {
            System.out.print("Enter amount to withdraw: ");
            double amount = input.nextDouble();

            account.withdraw(amount);

            // Handles the custom exception
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());

            // Handles non-numeric input
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid amount.");

        } finally {
            input.close();
        }

        System.out.println("Final account details: ");
        account.displayAccountDetails();
    }
}
