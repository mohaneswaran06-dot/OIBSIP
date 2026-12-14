
import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();

        // Default account
        accounts.add(new Account("ACC1001", "user123", 1234, 10000));
        accounts.add(new Account("ACC1002", "user456", 5678, 15000));
    }

    // Add new account
    public void addAccount(Account account) {
        accounts.add(account);
    }

    // Find account using User ID
    public Account findAccount(String userId) {

        for (Account account : accounts) {

            if (account.getUserId().equals(userId)) {
                return account;
            }
        }

        return null;
    }

    // Find account using Account ID
    public Account findAccountById(String accountId) {

        for (Account account : accounts) {

            if (account.getAccountId().equals(accountId)) {
                return account;
            }
        }

        return null;
    }

    // Display all accounts
    public void displayAccounts() {

        for (Account account : accounts) {
            System.out.println("Account ID: " + account.getAccountId());
            System.out.println("User ID: " + account.getUserId());
            System.out.println("-------------------------");
        }
    }
}
