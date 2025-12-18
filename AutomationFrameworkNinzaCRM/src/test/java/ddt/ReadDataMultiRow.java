package ddt;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataMultiRow {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/multirow.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int rowCount = sh.getLastRowNum();
		for (int row = 1; row <= rowCount; row++) {
			String Student = sh.getRow(row).getCell(0).getStringCellValue();
			 double Marks = sh.getRow(row).getCell(1).getNumericCellValue();
			
			System.out.println(Student+"--->"+Marks);
		}

	}

}
