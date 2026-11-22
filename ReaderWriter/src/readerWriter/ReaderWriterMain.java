package readerWriter;

import java.util.Scanner;
import java.io.*;

public class ReaderWriterMain {

	public static void main(String[] args) throws IOException {
		String  inputFileName = "dogs names.txt",
				outputFilename = "dog list.txt",
			    line;
		File    readFile = new File(inputFileName),
				writeFile = new File(outputFilename);
		Scanner inFile;
		PrintWriter outFile;
		int     count = 1;
		
		if(!readFile.exists()) {
			System.out.printf("File \"%s\" does not exist. \n",inputFileName);
		}
		else {
			inFile = new Scanner(readFile);
			outFile = new PrintWriter(writeFile);
			System.out.println("Most Popular Dog Names");
			System.out.println("______________________");
			outFile.println("Most Popular Dog Names");
			outFile.println("______________________");
			while  (inFile.hasNext()) {
				line = inFile.nextLine();
				System.out.println(count++ + ". " + line);
				outFile.println(count++ + ". " + line);
			}
		}

	}

}
