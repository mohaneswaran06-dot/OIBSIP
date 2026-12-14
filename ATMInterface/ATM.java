
import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner scanner;
    private Account currentAccount;
    private ArrayList<Transaction> transactions;

    // Constructor
    public ATM() {
        bank = new Bank();
        scanner = new Scanner(System.in);
        transactions = new ArrayList<>();
    }

    // User Login Authentication
    public boolean login() {

        System.out.println("\n================================");
        System.out.println("          ATM LOGIN");
        System.out.println("================================");

        int attempts = 3;

        while (attempts > 0) {

            System.out.print("Enter User ID: ");
            String userId = scanner.nextLine().trim();

            System.out.print("Enter PIN: ");
            String pinInput = scanner.nextLine().trim();

            int pin;

            try {
                pin = Integer.parseInt(pinInput);
            } catch (NumberFormatException e) {
                System.out.println("PIN must contain numbers.");
                attempts--;
                continue;
            }

            Account account = bank.findAccount(userId);

            if (account != null && account.verifyPin(pin)) {

                currentAccount = account;

                System.out.println("\nLogin Successful!");
                System.out.println("Welcome " + userId);

                return true;
            }

            attempts--;

            System.out.println("Invalid User ID or PIN.");
            System.out.println("Attempts remaining: " + attempts);
        }

        System.out.println("Account access denied.");

        return false;
    }

    // ATM Main Menu
    public void showMenu() {

        while (true) {

            System.out.println("\n================================");
            System.out.println("             ATM MENU");
            System.out.println("================================");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Quit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            String input = scanner.nextLine().trim();

            System.out.println("DEBUG: You entered = " + input);

            switch (input) {

                case "1":
                    transactionHistory();
                    break;

                case "2":
                    withdraw();
                    break;

                case "3":
                    deposit();
                    break;

                case "4":
                    transfer();
                    break;

                case "5":
                    checkBalance();
                    break;

                case "6":
                    System.out.println("Thank you for using ATM!");
                    return;

                default:
                    System.out.println("Invalid choice! Enter 1 to 6.");
            }
        }
    }

    // Get Amount
    private double getAmount() {

        try {

            String amountInput = scanner.nextLine().trim();

            return Double.parseDouble(amountInput);

        } catch (NumberFormatException e) {

            System.out.println("Please enter a valid number.");

            return -1;
        }
    }

    // Check Balance
    private void checkBalance() {

        System.out.println("\n================================");
        System.out.println("          CHECK BALANCE");
        System.out.println("================================");

        if (currentAccount == null) {

            System.out.println("No account logged in!");
            return;
        }

        System.out.println("Available Balance: Rs. "
                + currentAccount.getBalance());

        System.out.println("================================");
    }

    // Deposit Money
    private void deposit() {

        System.out.println("\n========== DEPOSIT ==========");

        System.out.print("Enter deposit amount: Rs. ");

        double amount = getAmount();

        if (amount <= 0) {

            System.out.println("Invalid deposit amount!");
            return;
        }

        currentAccount.deposit(amount);

        transactions.add(new Transaction(
                "Deposit",
                amount,
                "Money deposited"
        ));

        System.out.println("\nDeposit Successful!");

        checkBalance();
    }

    // Withdraw Money
    private void withdraw() {

        System.out.println("\n========== WITHDRAW ==========");

        System.out.print("Enter withdrawal amount: Rs. ");

        double amount = getAmount();

        if (amount <= 0) {

            System.out.println("Invalid withdrawal amount!");
            return;
        }

        if (currentAccount.withdraw(amount)) {

            transactions.add(new Transaction(
                    "Withdrawal",
                    amount,
                    "Money withdrawn"
            ));

            System.out.println("\nWithdrawal Successful!");

            checkBalance();

        } else {

            System.out.println("Insufficient balance!");
        }
    }

    // Transfer Money
    private void transfer() {

        System.out.println("\n========== MONEY TRANSFER ==========");

        System.out.print("Enter receiver Account ID: ");

        String receiverId = scanner.nextLine().trim();

        Account receiver = bank.findAccountById(receiverId);

        if (receiver == null) {

            System.out.println("Invalid receiver account!");
            return;
        }

        if (receiver == currentAccount) {

            System.out.println("Cannot transfer to your own account!");
            return;
        }

        System.out.print("Enter transfer amount: Rs. ");

        double amount = getAmount();

        if (amount <= 0) {

            System.out.println("Invalid transfer amount!");
            return;
        }

        if (currentAccount.withdraw(amount)) {

            receiver.deposit(amount);

            transactions.add(new Transaction(
                    "Transfer",
                    amount,
                    "Transferred to " + receiverId
            ));

            System.out.println("\nTransfer Successful!");

            checkBalance();

        } else {

            System.out.println("Insufficient balance!");
        }
    }

    // Transaction History
    private void transactionHistory() {

        System.out.println("\n================================");
        System.out.println("       TRANSACTION HISTORY");
        System.out.println("================================");

        if (transactions.isEmpty()) {

            System.out.println("No transactions available.");
            return;
        }

        for (Transaction transaction : transactions) {

            transaction.displayTransaction();
        }

        System.out.println("================================");
    }
}
