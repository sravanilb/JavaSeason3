package filehandling;

import java.io.File;
import java.io.IOException;

public class NewFileCreation {

	public static void main(String[] args) throws IOException {
		
		File myFile = new File("sample.txt"); //ince no path is provided the file will create in project level
		
		System.out.println(myFile.createNewFile()); 
		
		//createNewFile():boolean --> it will create a new file
		
		System.out.println("End of program");

	}

}
