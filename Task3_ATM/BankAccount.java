/**
 * Represents the user's bank account connected to the ATM.
 * Stores account details, validates transactions, and maintains the balance.
 */
public class BankAccount {
    private final String accountNumber;
    private final String accountHolderName;
    private double balance;
    private String pin;

    /**
     * Constructs a BankAccount with an account number, holder's name, initial balance, and a secure PIN.
     *
     * @param accountNumber     Unique identifier for the bank account
     * @param accountHolderName Name of the account holder
     * @param initialBalance    Starting balance (must be non-negative)
     * @param pin               4-digit security PIN
     */
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance, String pin) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = Math.max(0.0, initialBalance);
        this.pin = pin;
    }

    /**
     * Checks if the entered PIN matches the account PIN.
     *
     * @param inputPin The PIN entered by the user
     * @return true if the PIN matches, false otherwise
     */
    public boolean verifyPIN(String inputPin) {
        return this.pin != null && this.pin.equals(inputPin);
    }

    /**
     * Gets the current balance of the account.
     *
     * @return current balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Gets the name of the account holder.
     *
     * @return account holder name
     */
    public String getAccountHolderName() {
        return accountHolderName;
    }

    /**
     * Gets the account number.
     *
     * @return account number
     */
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Deposits a positive amount into the account.
     *
     * @param amount The amount to deposit (must be greater than 0)
     * @return true if the deposit was successful, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    /**
     * Withdraws a valid amount from the account if sufficient funds exist.
     *
     * @param amount The amount to withdraw (must be greater than 0 and less than or equal to balance)
     * @return true if the withdrawal was successful, false otherwise
     */
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    /**
     * Allows updating the account PIN.
     *
     * @param oldPin Current PIN for validation
     * @param newPin New PIN to set
     * @return true if change succeeded, false if old PIN was incorrect or new PIN is invalid
     */
    public boolean changePIN(String oldPin, String newPin) {
        if (verifyPIN(oldPin) && newPin != null && newPin.length() == 4 && newPin.matches("\\d+")) {
            this.pin = newPin;
            return true;
        }
        return false;
    }
}
