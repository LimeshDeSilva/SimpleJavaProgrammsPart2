import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attempts = 0;
        int randomNumber = rand.nextInt(10) + 1;

        System.out.println("Number Guessing Game");
        System.out.print("Guess a number between 1-10: ");

        do {
            System.out.print("\nEnter Guessing Number: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < randomNumber) {
                System.out.println("Too low! Try again");
            } else if (guess > randomNumber) {
                System.out.println("Too high! Try again");
            }

        } while (guess != randomNumber);

        System.out.println(" You have won!");
        System.out.println("Attempts: " + attempts);

        scanner.close();
    }
}
