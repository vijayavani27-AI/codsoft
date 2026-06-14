import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * CODSOFT Java Development Internship - Task 3: ATM INTERFACE
 *
 * Console-based ATM application that wires together the {@link ATM} machine and a
 * {@link BankAccount}. It authenticates the user with a PIN, then offers options to
 * withdraw, deposit, check balance, view a transaction history, change the PIN and exit.
 *
 * Demo credentials:
 *   PIN: 1234
 */
public class ATMApp {

    private static final int MAX_PIN_ATTEMPTS = 3;

    private final Scanner scanner;
    private final ATM atm;

    public ATMApp(ATM atm) {
        this.scanner = new Scanner(System.in);
        this.atm = atm;
    }

    public static void main(String[] args) {
        // Set up a sample account linked to the ATM.
        BankAccount account = new BankAccount("ACC1001", "Jane Doe", 1000.0, "1234");
        ATM atm = new ATM(account);
        new ATMApp(atm).run();
    }

    public void run() {
        System.out.println("==============================================");
        System.out.println("            WELCOME TO CODSOFT ATM            ");
        System.out.println("==============================================");

        if (!authenticate()) {
            System.out.println("Too many incorrect attempts. Card blocked. Goodbye.");
            return;
        }

        System.out.println("\nHello, " + atm.getBankAccount().getAccountHolderName() + "!");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    System.out.println(atm.checkBalance());
                    break;
                case 2:
                    handleDeposit();
                    break;
                case 3:
                    handleWithdraw();
                    break;
                case 4:
                    printHistory();
                    break;
                case 5:
                    handleChangePin();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using CODSOFT ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-6.");
            }
        }
    }

    private boolean authenticate() {
        for (int attempt = 1; attempt <= MAX_PIN_ATTEMPTS; attempt++) {
            System.out.print("Enter your 4-digit PIN: ");
            String pin = scanner.next().trim();
            if (atm.authenticate(pin)) {
                return true;
            }
            int left = MAX_PIN_ATTEMPTS - attempt;
            System.out.println("Incorrect PIN." + (left > 0 ? " Attempts left: " + left : ""));
        }
        return false;
    }

    private void printMenu() {
        System.out.println("\n---------------- MAIN MENU ----------------");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transaction History");
        System.out.println("5. Change PIN");
        System.out.println("6. Exit");
        System.out.println("-------------------------------------------");
    }

    private void handleDeposit() {
        double amount = readPositiveDouble("Enter amount to deposit: $");
        System.out.println(atm.deposit(amount));
    }

    private void handleWithdraw() {
        double amount = readPositiveDouble("Enter amount to withdraw: $");
        System.out.println(atm.withdraw(amount));
    }

    private void handleChangePin() {
        System.out.print("Enter current PIN: ");
        String oldPin = scanner.next().trim();
        System.out.print("Enter new 4-digit PIN: ");
        String newPin = scanner.next().trim();
        boolean changed = atm.getBankAccount().changePIN(oldPin, newPin);
        System.out.println(changed
                ? "PIN changed successfully."
                : "Failed to change PIN. Check your current PIN and ensure the new PIN is 4 digits.");
    }

    private void printHistory() {
        List<String> history = atm.getTransactionHistory();
        System.out.println("\n--------- TRANSACTION HISTORY ---------");
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            int i = 1;
            for (String entry : history) {
                System.out.println(i++ + ". " + entry);
            }
        }
        System.out.println("--------------------------------------");
    }

    // ---------- Input helpers with validation ----------

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                scanner.next();
            }
        }
    }

    private double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                if (value > 0) {
                    return value;
                }
                System.out.println("Amount must be greater than 0.");
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid amount.");
                scanner.next();
            }
        }
    }
}
