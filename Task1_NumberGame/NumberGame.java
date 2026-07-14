import java.util.*;

public class NumberGame {

    private static final int MIN = 1;
    private static final int MAX = 100;
    private static final int MAX_ATTEMPTS = 10;

    private static Scanner sc = new Scanner(System.in);
    private static Random random = new Random();

    public static void main(String[] args) {
        int roundsWon = 0;
        int roundsPlayed = 0;

        boolean playAgain = true;

        while (playAgain) {
            roundsPlayed++;

            if (playGame()) {
                roundsWon++;
            }

            System.out.print("\nPlay again? (Y/N): ");
            String choice = sc.next().trim().toUpperCase();

            playAgain = choice.equals("Y");
        }

        System.out.println("\n===== FINAL SCORE =====");
        System.out.println("Rounds Played : " + roundsPlayed);
        System.out.println("Rounds Won    : " + roundsWon);

        System.out.println("\nThanks for playing!");
    }

    public static boolean playGame() {
        int secretNumber = random.nextInt(MAX - MIN + 1) + MIN;

        int attemptsLeft = MAX_ATTEMPTS;

        System.out.println("\n================================");
        System.out.println("Guess the Number (1 - 100)");
        System.out.println("Attempts : " + MAX_ATTEMPTS);
        System.out.println("================================");

        while (attemptsLeft > 0) {
            int guess = getValidGuess();

            if (guess == secretNumber) {
                System.out.println("\nCongratulations!");
                System.out.println("You guessed correctly.");

                return true;
            }

            if (guess > secretNumber) {
                System.out.println("Too High!");
            } else {
                System.out.println("Too Low!");
            }

            attemptsLeft--;

            System.out.println("Attempts Left : " + attemptsLeft);
        }

        System.out.println("\nGame Over!");
        System.out.println("Correct Number was : " + secretNumber);

        return false;
    }

    public static int getValidGuess() {
        while (true) {
            System.out.print("Enter your guess: ");

            if (sc.hasNextInt()) {
                int guess = sc.nextInt();

                if (guess >= MIN && guess <= MAX) {
                    return guess;
                }

                System.out.println("Please enter a number between 1 and 100.");
            } else {
                System.out.println("Invalid input! Numbers only.");
                sc.next();
            }
        }
    }
}
