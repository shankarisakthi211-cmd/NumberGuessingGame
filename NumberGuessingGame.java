import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalScore = 0;
        String playAgain;

        System.out.println("===== NUMBER GUESSING GAME =====");

        do {
            int number = rand.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 5;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess a number between 1 and 100");
            System.out.println("You have 5 attempts!");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("Correct! You guessed the number.");
                    int score = (maxAttempts - attempts + 1) * 10;
                    totalScore += score;
                    System.out.println("You earned " + score + " points!");
                    guessedCorrectly = true;
                    break;
                } 
                else if (guess < number) {
                    System.out.println("Too low!");
                } 
                else {
                    System.out.println("Too high!");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {
                System.out.println("Game Over! Number was: " + number);
            }

            System.out.println("Total Score: " + totalScore);

            System.out.print("Do you want to play again? (yes/no): ");
            sc.nextLine(); // clear buffer
            playAgain = sc.nextLine();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing!");
    }
}
