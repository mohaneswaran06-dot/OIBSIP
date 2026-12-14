
public class Account {

    private String accountId;
    private String userId;
    private int pin;
    private double balance;

    public Account(String accountId, String userId, int pin, double balance) {
        this.accountId = accountId;
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }

    // Get account ID
    public String getAccountId() {
        return accountId;
    }

    // Get user ID
    public String getUserId() {
        return userId;
    }

    // Verify PIN
    public boolean verifyPin(int enteredPin) {
        return this.pin == enteredPin;
    }

    // Get balance
    public double getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Withdraw money
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // Update balance
    public void setBalance(double balance) {
        this.balance = balance;
    }
}
