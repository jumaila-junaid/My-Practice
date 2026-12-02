import java.util.InputMismatchException;
import java.util.Scanner;

// Task 03 - Throw keyword (age validation)

public class ThrowKeyword {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Risky code goes here
        try {
            System.out.print("Enter student's age: ");
            int age = input.nextInt();

            if (age < 18) {
                // Explicitly throws an exception if age is below 18
                throw new IllegalArgumentException("Age must be 18 or above.");
            }

            System.out.println("Age accepted: " + age);

            // Handles the exception thrown above
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

            // Handles non-integer input
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number.");

        } finally {
            input.close();
        }

    }
}
