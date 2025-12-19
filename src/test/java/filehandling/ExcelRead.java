package filehandling;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fls =new FileInputStream("C:\\Users\\Dell\\eclipse-workspace\\JavaSeason3\\Demo1.xlsx");
		
		XSSFWorkbook workBook = new XSSFWorkbook(fls);
		
		XSSFSheet ws = workBook.getSheet("Sheet1");
		
		System.out.println("no of rows "+ws.getLastRowNum()); //index starts from zero
		System.out.println("no.of actual rows "+ws.getPhysicalNumberOfRows());
		
		System.out.println("no of cells "+ws.getRow(0).getLastCellNum()); // it print count(starts from 1)
		System.out.println("no of cells "+ws.getRow(0).getPhysicalNumberOfCells());
		
		

	}

}
