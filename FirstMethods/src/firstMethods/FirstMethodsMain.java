package firstMethods;

/**
 * This program is an example of how to define and use separate methods.
 * 
 * @author CPS141
 * 
 */

public class FirstMethodsMain {

	public static void main(String[] args) {
		int num1 = 4, num2 = 5;

		sayHello("Luna");
		System.out.printf("The square of %d is %d\n",num1,squareIt(num1));
		System.out.println("The larger is " + larger(num1,num2));
		
		// Standard Exit
		System.out.println("\nExiting...");
	}
	
	/**
	 * Displays generic message
	 * (Example of a method with no return value and no parameters)
	 */
	private static void sayHello() {
		System.out.println("Hello");
	}
	
	/**
	 * Displays a specific message
	 * (Example of a method with no return value and one parameter)
	 * 
	 * @param name The name String to say hello to
	 */
	private static void sayHello(String name) {
		System.out.println("Hello " + name);
	}
	/**
	 * Squares a number
	 * (Example of a method with a return value and one parameters)
	 * @param num The int to be squared
	 * @return	  The square of the parameter	
	 */
	private static int squareIt(int num) {
		int result;
		
		result = num * num;
		
		return result;
		
		// Alternatively: return n * n;
		
	}
	
	/**
	 * 
	 * @param firstNum  First int to compare
	 * @param secondNum Second int to compare
	 * @return			
	 */
	private static int larger(int firstNum, int secondNum) {
		if (firstNum > secondNum)
			return firstNum;
		else
			return secondNum;
	}
	

}
