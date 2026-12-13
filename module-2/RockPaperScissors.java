
import java.util.Random;
import java.util.Scanner;

/**
 * Plays a game of Rock-Paper-Scissors against the computer.
 * Assignment: CSD 402 Module 2.2
 */
public class RockPaperScissors {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        Random random = new Random();

        // Generate the computer's choice: 1, 2, or 3.
        int computerChoice = random.nextInt(3) + 1;

        // Ask the user to select rock, paper, or scissors.
        System.out.println("Rock-Paper-Scissors");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        System.out.print("Enter your choice (1-3): ");
        int userChoice = keyboard.nextInt();

        // Validate the user's selection.
        while (userChoice < 1 || userChoice > 3) {
            System.out.print("Invalid choice. Enter 1, 2, or 3: ");
            userChoice = keyboard.nextInt();
        }

        // Convert the computer's number into a readable choice.
        String computerSelection;
        if (computerChoice == 1) {
            computerSelection = "Rock";
        } else if (computerChoice == 2) {
            computerSelection = "Paper";
        } else {
            computerSelection = "Scissors";
        }

        // Convert the user's number into a readable choice.
        String userSelection;
        if (userChoice == 1) {
            userSelection = "Rock";
        } else if (userChoice == 2) {
            userSelection = "Paper";
        } else {
            userSelection = "Scissors";
        }

        // Display both selections.
        System.out.println();
        System.out.println("Your choice: " + userSelection);
        System.out.println("Computer's choice: " + computerSelection);

        // Determine the winner.
        if (userChoice == computerChoice) {
            System.out.println("Result: It's a tie!");
        } else if (
                (userChoice == 1 && computerChoice == 3) ||
                (userChoice == 2 && computerChoice == 1) ||
                (userChoice == 3 && computerChoice == 2)) {
            System.out.println("Result: You win!");
        } else {
            System.out.println("Result: The computer wins!");
        }

        keyboard.close();
    }
}
