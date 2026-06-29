import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        char playAgain;

        System.out.println("===== Welcome to the Number Guessing Game =====");

        do {
            int randomNumber = random.nextInt(100) + 1;
            int maxAttempts = 10;
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {

                System.out.print("\nAttempt " + attempt + " - Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == randomNumber) {
                    System.out.println("🎉 Congratulations! You guessed the correct number.");

                    int points = maxAttempts - attempt + 1;
                    score += points;

                    System.out.println("You earned " + points + " points.");
                    guessedCorrectly = true;
                    break;
                } else if (guess < randomNumber) {
                    System.out.println("Too Low! Try again.");
                } else {
                    System.out.println("Too High! Try again.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("\nYou have used all attempts!");
                System.out.println("The correct number was: " + randomNumber);
            }

            System.out.println("Current Score: " + score);

            System.out.print("\nDo you want to play another round? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\n===== Game Over =====");
        System.out.println("Final Score: " + score);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}