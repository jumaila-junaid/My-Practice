import java.util.InputMismatchException;
import java.util.Scanner;

// Task 01 - Built-in exception handling (division)

public class BuiltInException {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Risky code goes here
        try {
            System.out.print("Enter first number: ");
            int a = input.nextInt();

            System.out.print("Enter second number: ");
            int b = input.nextInt();

            // Throws ArithmeticException if b is 0
            int result = a / b;
            System.out.println("Result: " + result);

            // Handles division by zero
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");

            // Handles non-integer input
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid integers only.");
        }

        // Program continues even after an exception
        System.out.println("Program continues...");

        input.close();
    }
}
