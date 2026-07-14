import java.util.Scanner;

public class ATM {

    private BankAccount account;
    private Scanner sc;

    // Constructor
    public ATM(BankAccount account) {
        this.account = account;
        this.sc = new Scanner(System.in);
    }

    // Start ATM
    public void start() {
        int choice;

        do {
            System.out.println("\n========== ATM ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input! Enter a number: ");
                sc.next();
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    System.out.println("Thank you for using our ATM!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    // Check Balance
    private void checkBalance() {
        System.out.printf("Current Balance: ₹%.2f%n", account.getBalance());
    }

    // Deposit
    private void deposit() {
        System.out.print("Enter amount to deposit: ₹");

        while (!sc.hasNextDouble()) {
            System.out.print("Invalid amount! Enter again: ₹");
            sc.next();
        }

        double amount = sc.nextDouble();

        account.deposit(amount);
    }

    // Withdraw
    private void withdraw() {
        System.out.print("Enter amount to withdraw: ₹");

        while (!sc.hasNextDouble()) {
            System.out.print("Invalid amount! Enter again: ₹");
            sc.next();
        }

        double amount = sc.nextDouble();

        account.withdraw(amount);
    }
}
