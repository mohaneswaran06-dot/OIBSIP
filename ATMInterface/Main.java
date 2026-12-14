
public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       WELCOME TO ATM SYSTEM");
        System.out.println("====================================");

        ATM atm = new ATM();

        // Login authentication
        boolean loginSuccess = atm.login();

        if (loginSuccess) {

            // Display ATM operations
            atm.showMenu();

        } else {

            System.out.println("\nThank you. Please try again later.");
        }

        System.out.println("\nATM Application Closed.");
    }
}
