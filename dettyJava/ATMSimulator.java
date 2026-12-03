import java.util.Scanner;

public class ATMSimulator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double balance = 1000;
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Choose an option: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Enter deposit amount: ");
                double amount = input.nextDouble();

                if (amount > 0) {
                    balance += amount;
                    System.out.println("Deposit successful!");
                } else {
                    System.out.println("Invalid amount!");
                }

            } else if (choice == 2) {
                System.out.print("Enter withdrawal amount: ");
                double amount = input.nextDouble();

                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    System.out.println("Withdrawal successful!");
                } else {
                    System.out.println("Insufficient balance!");
                }

            } else if (choice == 3) {
                System.out.println("Balance: " + balance);

            } else if (choice == 4) {
                System.out.println("Thank you!");

            } else {
                System.out.println("Invalid option!");
            }
        }

        input.close();
    }
}