
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

public class NumberGuessingGame {

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    static int round = 0;
    static ArrayList<String> scores = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       NUMBER GUESSING GAME");
        System.out.println("====================================");

        boolean playAgain = true;

        while (playAgain) {

            round++;

            System.out.println("\nSelect Difficulty:");
            System.out.println("1. Easy   (1-50, 10 attempts)");
            System.out.println("2. Medium (1-100, 7 attempts)");
            System.out.println("3. Hard   (1-200, 5 attempts)");

            int choice = readNumber("Enter your choice: ", 1, 3);

            int maxNumber;
            int maxAttempts;

            switch (choice) {
                case 1:
                    maxNumber = 50;
                    maxAttempts = 10;
                    break;

                case 2:
                    maxNumber = 100;
                    maxAttempts = 7;
                    break;

                default:
                    maxNumber = 200;
                    maxAttempts = 5;
                    break;
            }

            int secretNumber =
                    random.nextInt(maxNumber) + 1;

            int attempts = 0;
            boolean guessed = false;

            System.out.println("\n====================================");
            System.out.println("ROUND " + round);
            System.out.println("Guess a number between 1 and "
                    + maxNumber);
            System.out.println("Maximum Attempts: " + maxAttempts);
            System.out.println("====================================");

            while (attempts < maxAttempts) {

                int guess = readNumber(
                        "\nEnter your guess: ", 1, maxNumber);

                attempts++;

                System.out.println("Attempts: "
                        + attempts + "/" + maxAttempts);

                if (guess > secretNumber) {

                    System.out.println("Too High!");

                } else if (guess < secretNumber) {

                    System.out.println("Too Low!");

                } else {

                    System.out.println("Correct!");
                    System.out.println("You guessed it in "
                            + attempts + " attempts!");

                    guessed = true;
                    break;
                }
            }

            if (!guessed) {

                System.out.println("\nYOU LOST!");
                System.out.println("Correct number was: "
                        + secretNumber);
            }

            String result;

            if (guessed) {
                result = "Round " + round
                        + " - Guessed in " + attempts + " attempts";
            } else {
                result = "Round " + round + " - Lost";
            }

            scores.add(result);

            System.out.println("\n========== SCORE SUMMARY ==========");

            for (String score : scores) {
                System.out.println(score);
            }

            System.out.println("===================================");

            System.out.print("\nPlay Again? (yes/no): ");

            String answer = sc.nextLine().trim();

            if (!answer.equalsIgnoreCase("yes")
                    && !answer.equalsIgnoreCase("y")) {

                playAgain = false;
            }
        }

        System.out.println("\n====================================");
        System.out.println("       THANK YOU FOR PLAYING!");
        System.out.println("Total Rounds Played: " + round);
        System.out.println("====================================");

        sc.close();
    }

    static int readNumber(String message, int min, int max) {

        while (true) {

            System.out.print(message);

            try {

                int number = Integer.parseInt(sc.nextLine());

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println(
                        "Enter a number between " + min
                                + " and " + max);

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Enter numbers only.");
            }
        }
    }
}
