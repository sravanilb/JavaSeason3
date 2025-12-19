package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

	public static void main(String[] args) throws IOException {
		
		FileWriter obj =new FileWriter("C:\\Users\\Dell\\eclipse-workspace\\JavaSeason3\\sample.txt");
		
		obj.write("this is new file");
		
		obj.close();

	}

}
