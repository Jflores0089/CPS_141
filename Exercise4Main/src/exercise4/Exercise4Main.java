package exercise4;

import java.util.*;

/**
 * @author javierflores
 * 
 *         Description: Takes input from user and fills out an array that can be
 *         manipulated using methods we created.
 * 
 *         Status: Working
 */

public class Exercise4Main {

	private static final int ARRAY_MONTHS = 12;

	/**
	 * status: working
	 * Description: Prompts the user for each month's rainfall and stores it in the array, rejecting negative values.
	 * @param array array of monthly rainfall amounts
	 */
	private static void getRainfall(double[] array) {

		double userInput;

		Scanner keyboard = new Scanner(System.in);

		for (int i = 0; i < array.length; i++) {

			do {
				System.out.println("Please enter the amount of rainfall for month " + (i + 1));

				userInput = keyboard.nextDouble();

				if (userInput < 0) {

					System.out.println("Please enter a valid number for rainfall");
				}

			}

			while (userInput < 0);

			array[i] = userInput;

		}
		keyboard.close();
	}

	/**
	 * Status: working
	 * description: Displays the rainfall amount for each month, labeled by month number.
	 * @param array
	 */
	public static void displayRainfall(double[] array) {

		for (int i = 0; i < array.length; i++)

			System.out.println("Month: " + (i + 1) + " had " + array[i] + " inches of rainfall");
	}

	/**
	 * status: working
	 * description: Adds up the rainfall for all months and returns the yearly total in inches.
	 * @param array
	 * @return total
	 */

	public static double getTotalRainfall(double[] array) {

		double total = 0;

		for (int i = 0; i < array.length; i++) {
			total += array[i];
		}
		return total;

	}

	/**
	 * status: working
	 * description: Calculates and returns the average monthly rainfall in inches.
	 * @param array
	 * @return average of all values in array.
	 */
	public static double getAverageRainfall(double[] array) {
		return getTotalRainfall(array) / ARRAY_MONTHS;
	}

	/**
	 * status: working
	 * description: Counts and returns the number of months with rainfall above the yearly average.
	 * @param array
	 * @return counter number of times rainfall was higher than average.
	 */
	public static int getRainfallAboveAverage(double[] array) {

		double avg = getAverageRainfall(array);

		int counter = 0;

		for (int i = 0; i < array.length; i++) {
			if (array[i] > avg) {
				counter++;
			}
		}
		return counter;
	}

	
	/**
	 * description: Creates the rainfall array, calls each method, and displays the results.
	 * @param args
	 * status: working
	 */
	public static void main(String[] args) {

		double[] rainfall = new double[ARRAY_MONTHS];

		displayRainfall(rainfall);

		getRainfall(rainfall);

		displayRainfall(rainfall);

		System.out.println("The total amount of rainfall was " + getTotalRainfall(rainfall) + " inches.");

		System.out.println("The average amount of rainfall was " + getAverageRainfall(rainfall) + " inches.");

		System.out.println("The amount of months rainfall was higher than average is  "
				+ getRainfallAboveAverage(rainfall) + " months");

	}

}
