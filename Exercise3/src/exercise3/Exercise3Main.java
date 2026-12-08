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

		// Creating I/O Classes to take input from keyboard to read, write and store date to and from files.
		Scanner keyboard = new Scanner(System.in);

		File tempsFile = new File("temps.txt");

		Scanner fileTempNums = new Scanner(tempsFile);

		PrintWriter writeFile = new PrintWriter("Results.txt");

		
		int numOfTemp = 0,		// Variable used to number each temperature.
		    greaterTemps = 0,	// Variable that will run a counter of all times temperature in file was greater than the users input.
		    tempCount = 0;		// Counter variable that will be used to store the number of temperatures recorded.

		
		double avgTemp = 0,			// Variable that will hold the result of the average temperature calculation.
			   totalTemps = 0,		// Variable that will hold a running total of all the temperatures.
			   currentFileTemp = 0, // Variable that will hold a temperature as it is read from the file.
			   userTemp = 0,		// Variable that will hold temperature that user inputs.
		  	   fahrenheit = 0;		// Variable that will hold converted temperature from Celsius to Fahrenheit.
		
		// do-while loop that we will use to validate user's input.
		do {
			
			System.out.print("Hello!\n\nPlease enter a temperature in Celsius greater than 0: ");

			userTemp = keyboard.nextDouble();

		} while (userTemp <= 0);

		// Echoing the user's input to console and file.
		System.out.printf("\nThe temperature you have entered in Celsius is: %.2f°\n", userTemp);

		writeFile.printf("The temperature you have entered in Celsius is: %.2f°\n", userTemp);

		// This block of code read temperatures from a given file, counts the number of temperatures, averages them,
		// converts from Celsius to Fahrenheit and compares that to the temperature entered by user then prints results.
		while (fileTempNums.hasNext()) {
			
			numOfTemp++;

			currentFileTemp = fileTempNums.nextDouble();

			fahrenheit = cToF(currentFileTemp);

			
			System.out.printf("\nTemperature %d read from file(Temps.txt) is: %.2f° Celsius\n"
					+ "Converted to Fahrenheit it is %.2f°\n\n", numOfTemp, currentFileTemp, fahrenheit);

			
			writeFile.printf("\nTemperature %d read from file(Temps.txt) is: %.2f° Celsius\n"
					+ "Converted to Fahrenheit it is %.2f°\n\n", numOfTemp, currentFileTemp, fahrenheit);

			if (userTemp < currentFileTemp) {

				greaterTemps++;
			}
			
			tempCount++;

			totalTemps += currentFileTemp;
		}
		
		avgTemp = totalTemps / tempCount;

		// Printing output to both console and file.
		System.out.printf("\nThe average temperature of all temperatures read from file(Temps.txt) is: %.2f° Celsius\n"
				+ "\nThe number of temperatures greater than the user's input was: %d\n", avgTemp, greaterTemps);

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
