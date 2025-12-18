package ninzaCRMpractice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadData {

	public static void main(String[] args) throws IOException  {
		String path = "./src/test/resources/commondataninza";
		FileInputStream fis = new FileInputStream(path);
		Properties p = new Properties();
		p.load(fis);
		String URL = p.getProperty("url");
		System.out.println(URL);
		String UN = p.getProperty("un");
		System.out.println(UN);
		String PWD = p.getProperty("pwd");
		System.out.println(PWD);
		
		/*http://49.249.28.218:8098/ 
rmgyantra 
rmgy@9999  */

	}

}
