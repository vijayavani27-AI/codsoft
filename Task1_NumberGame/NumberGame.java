import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * CODSOFT Java Development Internship - Task 1: NUMBER GAME
 *
 * A console-based number guessing game.
 *  - Generates a random number within a configurable range (default 1 to 100).
 *  - Prompts the user to guess and gives "too high" / "too low" feedback.
 *  - Limits the number of attempts per round.
 *  - Supports multiple rounds (play again).
 *  - Tracks and displays the player's score across rounds.
 */
public class NumberGame {

    private static final int LOWER_BOUND = 1;
    private static final int UPPER_BOUND = 100;
    private static final int MAX_ATTEMPTS = 7;

    private final Scanner scanner;
    private final Random random;

    public NumberGame() {
        this.scanner = new Scanner(System.in);
        this.random = new Random();
    }

    public static void main(String[] args) {
        new NumberGame().run();
    }

    /**
     * Main game loop: plays rounds until the user chooses to stop,
     * then prints a final summary of the player's performance.
     */
    public void run() {
        printWelcome();

        int roundsPlayed = 0;
        int roundsWon = 0;
        int totalAttempts = 0;

        boolean keepPlaying = true;
        while (keepPlaying) {
            roundsPlayed++;
            System.out.println("\n========== ROUND " + roundsPlayed + " ==========");

            RoundResult result = playRound();
            totalAttempts += result.attemptsUsed;
            if (result.won) {
                roundsWon++;
            }

            keepPlaying = askYesNo("\nDo you want to play another round? (y/n): ");
        }

        printSummary(roundsPlayed, roundsWon, totalAttempts);
    }

    /**
     * Plays a single round and returns the result.
     */
    private RoundResult playRound() {
        int target = LOWER_BOUND + random.nextInt(UPPER_BOUND - LOWER_BOUND + 1);

        System.out.println("I'm thinking of a number between " + LOWER_BOUND
                + " and " + UPPER_BOUND + ".");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it. Good luck!");

        int attemptsUsed = 0;
        boolean won = false;

        while (attemptsUsed < MAX_ATTEMPTS) {
            int remaining = MAX_ATTEMPTS - attemptsUsed;
            int guess = readGuess("\nAttempt " + (attemptsUsed + 1) + "/" + MAX_ATTEMPTS
                    + " (" + remaining + " left) - enter your guess: ");
            attemptsUsed++;

            if (guess == target) {
                won = true;
                System.out.println("Correct! You guessed it in " + attemptsUsed
                        + (attemptsUsed == 1 ? " attempt." : " attempts."));
                break;
            } else if (guess < target) {
                System.out.println("Too low!");
            } else {
                System.out.println("Too high!");
            }
        }

        if (!won) {
            System.out.println("\nOut of attempts! The number was " + target + ".");
        }

        return new RoundResult(won, attemptsUsed);
    }

    /**
     * Reads a valid integer guess within range, re-prompting on bad input.
     */
    private int readGuess(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int guess = scanner.nextInt();
                if (guess < LOWER_BOUND || guess > UPPER_BOUND) {
                    System.out.println("Please enter a number between " + LOWER_BOUND
                            + " and " + UPPER_BOUND + ".");
                    continue;
                }
                return guess;
            } catch (InputMismatchException e) {
                System.out.println("That's not a valid number. Try again.");
                scanner.next(); // discard the invalid token
            }
        }
    }

    /**
     * Asks a yes/no question and returns true for yes.
     */
    private boolean askYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = scanner.next().trim().toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("Please answer with 'y' or 'n'.");
        }
    }

    private void printWelcome() {
        System.out.println("==============================================");
        System.out.println("           WELCOME TO THE NUMBER GAME         ");
        System.out.println("==============================================");
    }

    private void printSummary(int roundsPlayed, int roundsWon, int totalAttempts) {
        System.out.println("\n============== GAME SUMMARY ==============");
        System.out.println("Rounds played : " + roundsPlayed);
        System.out.println("Rounds won    : " + roundsWon);
        System.out.println("Rounds lost   : " + (roundsPlayed - roundsWon));
        System.out.println("Total attempts: " + totalAttempts);
        if (roundsWon > 0) {
            double avg = (double) totalAttempts / roundsWon;
            System.out.printf("Avg attempts per win: %.2f%n", avg);
        }
        // Simple score: reward wins, fewer attempts is better.
        int score = roundsWon * 100 - totalAttempts;
        System.out.println("Final score   : " + score);
        System.out.println("Thanks for playing! Goodbye.");
        System.out.println("=========================================");
    }

    /**
     * Small holder for the outcome of a single round.
     */
    private static class RoundResult {
        final boolean won;
        final int attemptsUsed;

        RoundResult(boolean won, int attemptsUsed) {
            this.won = won;
            this.attemptsUsed = attemptsUsed;
        }
    }
}
