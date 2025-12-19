package filehandling;

import java.io.File;

public class NewFolderCreation {

	public static void main(String[] args) {
		
		File myFile = new File("C:\\Users\\Dell\\Desktop\\sample");
		
		myFile.mkdir();

	}

}
