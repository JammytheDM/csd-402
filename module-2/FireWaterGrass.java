
import java.util.Random;
import java.util.Scanner;

/**
 * Plays a Fire-Water-Grass game against the computer.
 * Bonus project inspired by Pokemon.
 */
public class FireWaterGrass {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        Random random = new Random();

        // Generate the computer's choice: 1, 2, or 3.
        int computerChoice = random.nextInt(3) + 1;

        // Display the game choices.
        System.out.println("Fire-Water-Grass Battle!");
        System.out.println("1. Fire");
        System.out.println("2. Water");
        System.out.println("3. Grass");
        System.out.print("Choose your element (1-3): ");

        int userChoice = keyboard.nextInt();

        // Validate the user's selection.
        while (userChoice < 1 || userChoice > 3) {
            System.out.print("Invalid choice. Enter 1, 2, or 3: ");
            userChoice = keyboard.nextInt();
        }

        // Convert the computer's number into an element name.
        String computerSelection;
        if (computerChoice == 1) {
            computerSelection = "Fire";
        } else if (computerChoice == 2) {
            computerSelection = "Water";
        } else {
            computerSelection = "Grass";
        }

        // Convert the user's number into an element name.
        String userSelection;
        if (userChoice == 1) {
            userSelection = "Fire";
        } else if (userChoice == 2) {
            userSelection = "Water";
        } else {
            userSelection = "Grass";
        }

        // Display both selections.
        System.out.println();
        System.out.println("Your element: " + userSelection);
        System.out.println("Computer's element: " + computerSelection);

        // Determine the winner.
        if (userChoice == computerChoice) {
            System.out.println("Result: It's a tie!");
        } else if (
                (userChoice == 1 && computerChoice == 3) ||
                (userChoice == 2 && computerChoice == 1) ||
                (userChoice == 3 && computerChoice == 2)) {
            System.out.println("Result: Your element wins!");
        } else {
            System.out.println("Result: The computer wins!");
        }

        keyboard.close();
    }
}
