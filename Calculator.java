
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        try {
            // Get two numbers
            System.out.print("Enter first number: ");
            double a = sc.nextDouble();

            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            // Display operations
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            // Perform calculation
            switch (choice) {

                case 1:
                    System.out.println("Result = " + (a + b));
                    break;

                case 2:
                    System.out.println("Result = " + (a - b));
                    break;

                case 3:
                    System.out.println("Result = " + (a * b));
                    break;

                case 4:
                    if (b == 0) {
                        throw new ArithmeticException(
                            "Cannot divide by zero");
                    }
                    System.out.println("Result = " + (a / b));
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Invalid input!");

        }

        sc.close();
    }
}
