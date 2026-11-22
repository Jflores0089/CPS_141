package firstArrays;

import java.util.Scanner;
/**
 * @author javierflores
 */

public class FirstArraysMain {
	static final int ARRAY_SIZE = 3;
	
	public static void main(String[] args) {
		int [] nums = new int [ARRAY_SIZE];
		Scanner keyboard = new Scanner(System.in);
		
		// Initialize the array
		for(int i = 0; i < ARRAY_SIZE;i++) {
			System.out.println("Enter number " + (i + 1) + ": ");
			nums[i] =keyboard.nextInt();
		}
		
		System.out.println();
		
		//Initialize the array
		for(int i =0; i < ARRAY_SIZE; i++) {
			System.out.println("Number " + (i + 1) + " = " + nums[i]);
		}
	}
}
