package fileInputOuput;

import java.io.*;
import java.util.Scanner;

public class FileInputOutputMain {

	public static void main(String[] args) {
					
		try {
			
			PrintWriter outputFile = new PrintWriter(new FileWriter("C:\\txt file for java practice\\writing code to store data.txt",true));
			
			outputFile.println("Learning to store text from my code into readable text in a .txt file that can be opened and read like normal"
					+ "\nNow we see if this got added to the file instead of writing a new file. Chunker Cheeto"
					+ "\nI learned that it will add everything i have here onto what i already had");
			
			File file = new File("C:\\Users\\Snake\\what wAS THAT.txt");
			
			Scanner txt = new Scanner(file);
			
			while (txt.hasNextLine()) {
				
				System.out.println(txt.nextLine());
				
				
			}
			outputFile.close();
			txt.close();
			} catch (Exception e) {
			
				System.out.println(e);
			}
	
		
		
		

}
	
}