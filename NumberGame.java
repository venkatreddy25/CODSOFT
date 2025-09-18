import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int rounds = 0;  
        int maxchances = 5;  
        
        while (true) {
            int targetNumber = rand.nextInt(100) + 1; 
            int chancesLeft = maxchances;
            boolean guessedCorrectly = false;

            System.out.println("\nNew Round! Guess the number between 1 and 100.");
            System.out.println("You have " + maxchances + " attempts to guess the number.");

            
            while (chancesLeft > 0) {
                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();
                chancesLeft--;

                if (userGuess == targetNumber) {
                    System.out.println("Congratulations! You guessed the number correctly.");
                    guessedCorrectly = true;
                    break;
                } else if (userGuess > targetNumber) {
                    System.out.println("Too high! Try again.");
                } else {
                    System.out.println("Too low! Try again.");
                }

                System.out.println("Attempts left: " + chancesLeft);
            }

            if (!guessedCorrectly) {
                System.out.println("Sorry, you've run out of attempts. The correct number was " + targetNumber + ".");
            }

            
            if (guessedCorrectly) {
                rounds++;
            }

            
            System.out.print("\nDo you want to play another round? (yes/no): ");
            String response = sc.next();
            if (!response.equalsIgnoreCase("yes")) {
                break;
            }
        }

    
        System.out.println("\nGame Over! You won " + rounds + " round(s).");
        sc.close();
    }
}
