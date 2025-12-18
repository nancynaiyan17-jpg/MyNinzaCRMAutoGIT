package ddt;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

public class WriteDataToFile {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis = new FileInputStream("./src/test/resources/commondataninza");
		Properties p = new Properties();
		p.load(fis);
	
		String BROWSER = (String) p.setProperty("browser", "chrome");
		String URL = (String) p.setProperty("url", "https://www.saucedemo.com/");	
		String UN = (String) p.setProperty("un", "admin");
		String PW = (String) p.setProperty("pw","manager");
		FileOutputStream fos = new FileOutputStream("./src/test/resources/commondata");
		p.store(fos, "commondata");
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(UN);
		System.out.println(PW);

	}

}
