package ddt;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataExistingSheetExistingRow {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		String Path = "./src/test/resources/Excel.xlsx";
		FileInputStream fis = new FileInputStream(Path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("CAMPAIGN");
		Row row = sh.getRow(1);
		Cell cel = row.createCell(8);
		cel.setCellValue("Data Entered");
		FileOutputStream fos = new FileOutputStream(Path);
		wb.write(fos);
		wb.close();

	}

}
