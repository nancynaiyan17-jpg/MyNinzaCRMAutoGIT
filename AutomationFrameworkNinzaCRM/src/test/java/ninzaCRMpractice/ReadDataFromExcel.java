package ninzaCRMpractice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		String path = "./src/test/resources/Excel.xlsx";
		FileInputStream fis = new FileInputStream(path);
		Workbook book = WorkbookFactory.create(fis);
		Sheet s = book.getSheet("LOGIN");
		Row r = s.getRow(1);
		Cell c = r.getCell(0);
		String data = c.getStringCellValue();
		System.out.println(data);
		book.close();
		
		// http://49.249.28.218:8098/ 
		

	}

}
