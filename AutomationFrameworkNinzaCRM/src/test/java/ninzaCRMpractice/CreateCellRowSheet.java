package ninzaCRMpractice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class CreateCellRowSheet {

	public static void main(String[] args) throws EncryptedDocumentException, IOException  {
		String path = "./src/test/resources/Excel.xlsx";
		FileInputStream fis = new FileInputStream(path);
		Workbook book = WorkbookFactory.create(fis);
		book.createSheet("Products").createRow(0).createCell(0).setCellValue("Product Name");
		FileOutputStream fos = new FileOutputStream(path);
		book.write(fos);
		book.close();

	}

}
