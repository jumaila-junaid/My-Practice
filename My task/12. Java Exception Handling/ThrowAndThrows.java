import java.util.InputMismatchException;
import java.util.Scanner;

// Task 04 - Throw and throws (positive number check)

public class ThrowAndThrows {
    // throws: this method may throw an exception to its caller
    static void checkPositive(int number) throws Exception {
        if (number < 0) {
            // Throws an exception when the number is negative
            throw new Exception("Negative number is not allowed.");
        }

        System.out.println(number + " is a positive number.");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int number = input.nextInt();

            // Exception from this method is handled in the catch below
            checkPositive(number);

            // Handles non-integer input
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid integer.");

            // Handles the exception thrown by checkPositive
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            input.close();
        }

        System.out.println("Program continues...");
    }
}
