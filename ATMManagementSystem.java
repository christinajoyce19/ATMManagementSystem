import java.util.Scanner;

/**
 * ==========================================================================
 *  ATM MANAGEMENT SYSTEM (Beginner-Friendly Version)
 * ==========================================================================
 *  A simple console-based ATM simulator built using basic OOP concepts.
 *
 *  OOP idea used here: ENCAPSULATION
 *  - The account balance ("balance") is a private field, meaning no other
 *    class can change it directly.
 *  - The only way to read or change the balance is through this class's
 *    own methods: checkBalance(), deposit(), and withdraw().
 *  - This protects the data from being modified in an unsafe or incorrect
 *    way from outside the class.
 * ==========================================================================
 */
public class ATMManagementSystem {

    // Private field: the current account balance.
    // "private" means it can only be accessed from inside this class.
    private double balance;

    // Scanner object used to read user input from the keyboard.
    private Scanner scanner;

    /**
     * Constructor: runs automatically when a new ATMManagementSystem
     * object is created. It sets a starting balance and prepares the
     * Scanner for reading input.
     */
    public ATMManagementSystem(double startingBalance) {
        this.balance = startingBalance;
        this.scanner = new Scanner(System.in);
    }

    /**
     * METHOD: displayMenu()
     * Prints the list of options the user can choose from.
     * This keeps the menu-printing code separate from the main logic,
     * making the program easier to read and maintain.
     */
    public void displayMenu() {
        System.out.println("\n===== ATM MENU =====");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.println("=====================");
        System.out.print("Enter your choice (1-4): ");
    }

    /**
     * METHOD: checkBalance()
     * Simply displays the current balance to the user.
     * It does not change any data, it only reads it.
     */
    public void checkBalance() {
        System.out.println("Your current balance is: $" + balance);
    }

    /**
     * METHOD: deposit()
     * Adds money to the balance, after checking that the amount
     * entered is valid (greater than zero).
     */
    public void deposit(double amount) {
        // Validation: reject negative or zero deposits.
        if (amount <= 0) {
            System.out.println("Invalid amount! Deposit must be greater than zero.");
            return; // stop the method here, do not change the balance
        }

        balance = balance + amount; // add the deposited amount to the balance
        System.out.println("Deposit successful! New balance is: $" + balance);
    }

    /**
     * METHOD: withdraw()
     * Removes money from the balance, after checking:
     *   1. The amount entered is greater than zero.
     *   2. The account has enough balance to cover the withdrawal.
     */
    public void withdraw(double amount) {
        // Validation 1: reject negative or zero withdrawal amounts.
        if (amount <= 0) {
            System.out.println("Invalid amount! Withdrawal must be greater than zero.");
            return;
        }

        // Validation 2: reject withdrawals larger than the current balance.
        if (amount > balance) {
            System.out.println("Insufficient balance! Your current balance is: $" + balance);
            return;
        }

        balance = balance - amount; // subtract the withdrawn amount from the balance
        System.out.println("Withdrawal successful! New balance is: $" + balance);
    }

    /**
     * METHOD: start()
     * Contains the main loop of the program. It keeps showing the menu,
     * reads the user's choice, and calls the matching method using a
     * switch statement, until the user chooses to exit.
     */
    public void start() {
        boolean running = true; // controls whether the loop keeps going

        System.out.println("Welcome to the Simple ATM Management System!");

        while (running) {
            displayMenu();

            // Read the user's menu choice.
            // In case the user types something that is not a number,
            // we catch the error so the program does not crash.
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 4.");
                continue; // skip the rest of this loop and show the menu again
            }

            switch (choice) {
                case 1:
                    checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: $");
                    double depositAmount = readAmount();
                    deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: $");
                    double withdrawAmount = readAmount();
                    withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    running = false; // this stops the while loop
                    break;

                default:
                    System.out.println("Invalid choice! Please select an option between 1 and 4.");
            }
        }

        scanner.close(); // release the Scanner resource when the program ends
    }

    /**
     * HELPER METHOD: readAmount()
     * Reads a money amount typed by the user and makes sure it is
     * a valid number. If the user types letters or symbols by mistake,
     * this returns -1, which deposit()/withdraw() will reject anyway.
     */
    private double readAmount() {
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("That doesn't look like a valid number.");
            return -1; // an invalid amount, will be rejected by validation checks
        }
    }

    /**
     * MAIN METHOD: program entry point.
     * Creates one ATMManagementSystem object with a starting balance
     * of $1000, then starts the menu loop.
     */
    public static void main(String[] args) {
        ATMManagementSystem atm = new ATMManagementSystem(1000.0);
        atm.start();
    }
}
