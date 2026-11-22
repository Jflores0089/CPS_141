/*
 * author:
 */

package practiceCoding4;

import java.util.Scanner;

public class PracticeCoding4Main {

	public static void main(String[] args) {
		int userNumber,
			sum = 0,
			avg,
			counter = 0;
	   char repeat;
	   
	   Scanner keyboard = new Scanner(System.in);
		
	   do {
	   
		    System.out.print("Enter a number ");
			userNumber = keyboard.nextInt();
			sum += userNumber;
			counter++;
			System.out.println("Would you like to enter another number? Y/N ");
			repeat = keyboard.next().toUpperCase().charAt(0);
			
			}
	   while (repeat == 'Y');
	   
	   avg = sum/counter;
	   
	   System.out.printf("The average is %d",avg);
	   
	   keyboard.close();
			
			
		
	}

}
