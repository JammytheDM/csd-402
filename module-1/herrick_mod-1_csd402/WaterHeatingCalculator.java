
import java.util.Scanner;

/**
 * Calculates the energy required to heat water.
 * Assignment: CSD 402 Module 1.3
 */
public class WaterHeatingCalculator {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        // Get the water mass and temperatures from the user.
        System.out.print("Enter the mass of water in kilograms: ");
        double waterMass = keyboard.nextDouble();

        System.out.print("Enter the initial temperature in Celsius: ");
        double initialTemperature = keyboard.nextDouble();

        System.out.print("Enter the final temperature in Celsius: ");
        double finalTemperature = keyboard.nextDouble();

        // Calculate the energy required in joules.
        double energy = waterMass
                * (finalTemperature - initialTemperature)
                * 4184;

        // Display the result.
        System.out.printf("Energy required: %.2f joules%n", energy);

        keyboard.close();
    }
}
