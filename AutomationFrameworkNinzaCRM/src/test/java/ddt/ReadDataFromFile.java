package ddt;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadDataFromFile {

	public static void main() throws Throwable {
		FileInputStream fis = new FileInputStream("./src/test/resources/commondataninza");
		Properties p = new Properties();
		p.load(fis);
	
		String BROWSER = p.getProperty("browser");
		String URL = p.getProperty("url");
		String UN = p.getProperty("un");
		String PW = p.getProperty("pw");
		
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(UN);
		System.out.println(PW);
	

	}

}
