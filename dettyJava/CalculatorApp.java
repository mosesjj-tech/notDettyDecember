import java.util.Scanner;

public class CalculatorApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Calculator calc = new Calculator();

        System.out.println("===== MY JAVA CALCULATOR =====");

        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        System.out.println("\nChoose an operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Division");

        System.out.print("Enter your choice: ");
        int choice = input.nextInt();

        if (choice == 1) {

            System.out.println("Result: " + calc.add(num1, num2));

        } else if (choice == 2) {

            System.out.println("Result: " + calc.subtract(num1, num2));

        } else if (choice == 3) {

            if (num2 == 0) {
                System.out.println("Error: Cannot divide by zero.");
            } else {
                System.out.println("Result: " + calc.divide(num1, num2));
            }

        } else {

            System.out.println("Invalid choice!");
        }

        input.close();
    }
}