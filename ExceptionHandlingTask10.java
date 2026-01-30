import java.util.Scanner;

public class ExceptionHandlingTask10 {

    // Custom Exception defined inside the same program
    static class InvalidAgeException extends Exception {
        public InvalidAgeException(String message) {
            super(message);
        }
    }

    // Method using throws keyword
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Registration failed: Age must be 18 or above.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Runtime Exception Example
            System.out.print("Enter first number: ");
            int num1 = sc.nextInt();

            System.out.print("Enter second number: ");
            int num2 = sc.nextInt();

            int result = num1 / num2;   // ArithmeticException possible
            System.out.println("Division Result: " + result);

            // Custom Checked Exception Example
            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            validateAge(age);
            System.out.println("Registration successful.");

        }
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }
        catch (InvalidAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Unexpected Error: " + e);
        }
        finally {
            sc.close();
            System.out.println("Program ended safely.");
        }
    }
}
