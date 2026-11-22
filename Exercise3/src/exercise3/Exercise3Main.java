package exercise3;

import java.util.*;
import java.io.*;

/**
 * This program take input from user and reads data from file Temps.txt to
 * compare temperatures and average them. It then writes these calculations and
 * all input to a new file called Results.txt and prints results to console.
 * 
 * @author javierflores
 * 
 *         Status: Working
 */

public class Exercise3Main {

	/**
	 * Takes Temperature in Celsius and converts it to Fahrenheit.
	 * 
	 * @param temp The number we intend on converting to Fahrenheit.
	 * @return The temperature in Fahrenheit.
	 */
	private static double cToF(double temp) {

		return (temp * (9.0 / 5.0)) + 32.0;
	}

	// Entry to our program.
	public static void main(String[] args) throws FileNotFoundException {

		// Creating Scanner Class in order to be able to take input from keyboard.
		Scanner keyboard = new Scanner(System.in);

		// Creating File object that will store the reference to our file.
		File tempsFile = new File("temps.txt");

		// Creating Scanner Class that will read text from file.
		Scanner fileTempNums = new Scanner(tempsFile);

		// Creating PrintWriter Class that will write results and calculations to new
		// file Results.txt
		PrintWriter writeFile = new PrintWriter("Results.txt");

		// Variable used to number each temperature.
		int numOfTemp = 0;

		// Variable that will run a counter of all times temperature in file was greater
		// than the users input.
		int greaterTemps = 0;

		// Variable that will hold the result of the average temperature calculation.
		double avgTemp = 0;

		// Counter variable that will be used to store the number of temperatures
		// recorded.
		int tempCount = 0;

		// Variable that will hold a running total of all the temperatures.
		double totalTemps = 0;

		// Variable that will hold a temperature as it is read from the file.
		double currentFileTemp = 0;

		// Variable that will hold temperature that user inputs.
		double userTemp = 0;

		// Variable that will hold converted temperature from Celsius to Fahrenheit.
		double fahrenheit = 0;

		// do-while loop that we will use to validate user's input.
		do {
			// Prompting user to enter a valid temperature.
			System.out.print("Hello!\n\nPlease enter a temperature in Celsius greater than 0: ");

			// Variable that will hold user temperature.
			userTemp = keyboard.nextDouble();

		} while (userTemp <= 0);

		// Echoing the user's input.
		System.out.printf("\nThe temperature you have entered in Celsius is: %.2f°\n", userTemp);

		// Writing to file the user's input.
		writeFile.printf("The temperature you have entered in Celsius is: %.2f°\n", userTemp);

		// while loop used to read text from file, and print/write to both console and
		// file.
		while (fileTempNums.hasNext()) {
			// Incrementing our counter to number our temperatures.
			numOfTemp++;

			// Variable that holds temperature that was read and assigns it to variable.
			currentFileTemp = fileTempNums.nextDouble();

			// Taking current temperature read from file and converting from Celsius to
			// Fahrenheit.
			fahrenheit = cToF(currentFileTemp);

			// Printing results from what is read from file and converted to Fahrenheit.
			System.out.printf("\nTemperature %d read from file(Temps.txt) is: %.2f° Celsius\n"
					+ "Converted to Fahrenheit it is %.2f°\n\n", numOfTemp, currentFileTemp, fahrenheit);

			// Writing results from what is read from file and converted to Fahrenheit.
			writeFile.printf("\nTemperature %d read from file(Temps.txt) is: %.2f° Celsius\n"
					+ "Converted to Fahrenheit it is %.2f°\n\n", numOfTemp, currentFileTemp, fahrenheit);

			// If statement used to decide if counter should be increased for number of
			// temperatures greater than
			// users input.
			if (userTemp < currentFileTemp) {

				// Counter that only increments when temperature from file is greater than
				// temperature entered by user.
				greaterTemps++;
			}
			// Running total counter being incremented by 1 for every temperature read.
			tempCount++;

			// Running total being updated every iteration with the most recent temperature
			// being added to running total.
			totalTemps += currentFileTemp;
		}
		// Calculation that outputs the average of all temperatures read from file.
		avgTemp = totalTemps / tempCount;

		// Printing to console results of average calculation as well as number of times
		// file temperatures were greater,
		// as well as number of times file temperatures were greater than users input.
		System.out.printf("\nThe average temperature of all temperatures read from file(Temps.txt) is: %.2f° Celsius\n"
				+ "\nThe number of temperatures greater than the user's input was: %d\n", avgTemp, greaterTemps);

		// Writing to Results.txt the outcome of average calculation,
		// as well as number of times file temperatures were greater than users input.
		writeFile.printf("\nThe average temperature of all temperatures read from file(Temps.txt) is: %.2f° Celsius\n"
				+ "\nThe number of temperatures greater than the user's input was: %d\n", avgTemp, greaterTemps);

		// Closing all Scanner and File objects.
		keyboard.close();
		fileTempNums.close();
		writeFile.close();

		// Standard Exit
		System.out.println("\nExiting...");
	}

}
