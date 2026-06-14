import java.util.ArrayList;
import java.util.List;

/**
 * Represents the ATM machine.
 * Interacts with the BankAccount to execute operations like withdraw, deposit, and balance inquiry,
 * validating inputs and returning appropriate messages.
 */
public class ATM {
    private final BankAccount account;
    private final List<String> transactionHistory;

    /**
     * Constructs the ATM and links it with the user's bank account.
     *
     * @param account The linked BankAccount
     */
    public ATM(BankAccount account) {
        this.account = account;
        this.transactionHistory = new ArrayList<>();
        addTransaction("ATM initialized with balance: $" + String.format("%.2f", account.getBalance()));
    }

    /**
     * Checks if the entered PIN is valid for the associated bank account.
     *
     * @param pin The 4-digit PIN string
     * @return true if matches, false otherwise
     */
    public boolean authenticate(String pin) {
        return account.verifyPIN(pin);
    }

    /**
     * Retrieves the current balance from the linked bank account.
     *
     * @return Formatted string showing the current balance
     */
    public String checkBalance() {
        double balance = account.getBalance();
        addTransaction("Balance inquiry: $" + String.format("%.2f", balance));
        return "Your current balance is: $" + String.format("%.2f", balance);
    }

    /**
     * Deposits money into the linked account.
     *
     * @param amount The amount to deposit
     * @return Outcome message indicating success or failure reasons
     */
    public String deposit(double amount) {
        if (amount <= 0) {
            return "Transaction Failed: Deposit amount must be positive.";
        }
        
        boolean success = account.deposit(amount);
        if (success) {
            String msg = "Successfully deposited $" + String.format("%.2f", amount);
            addTransaction("Deposit: +$" + String.format("%.2f", amount));
            return msg;
        } else {
            return "Transaction Failed: Deposit could not be completed.";
        }
    }

    /**
     * Withdraws money from the linked account.
     *
     * @param amount The amount to withdraw
     * @return Outcome message indicating success or failure reasons
     */
    public String withdraw(double amount) {
        if (amount <= 0) {
            return "Transaction Failed: Withdrawal amount must be positive.";
        }
        
        if (amount > account.getBalance()) {
            return "Transaction Failed: Insufficient funds. Current balance: $" + String.format("%.2f", account.getBalance());
        }
        
        boolean success = account.withdraw(amount);
        if (success) {
            String msg = "Successfully withdrew $" + String.format("%.2f", amount);
            addTransaction("Withdrawal: -$" + String.format("%.2f", amount));
            return msg;
        } else {
            return "Transaction Failed: Withdrawal could not be completed.";
        }
    }

    /**
     * Gets the linked bank account details.
     *
     * @return BankAccount object
     */
    public BankAccount getBankAccount() {
        return account;
    }

    /**
     * Helper to log transactions.
     */
    private void addTransaction(String entry) {
        transactionHistory.add(entry);
    }

    /**
     * Gets the list of transactions performed in the current session.
     *
     * @return List of transaction descriptions
     */
    public List<String> getTransactionHistory() {
        return transactionHistory;
    }
}
