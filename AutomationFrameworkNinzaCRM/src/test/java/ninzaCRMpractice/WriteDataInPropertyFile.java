package ninzaCRMpractice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteDataInPropertyFile {

	public static void main(String[] args) throws IOException {
		String path = "./src/test/resources/commondata";
		Properties p = new Properties();
	    p.setProperty("url", "https://www.google.com/");
		p.setProperty("un", "xyz");
		p.setProperty("pwd", "abc");
		FileOutputStream fos = new FileOutputStream(path);
		p.store(fos,"commondata" );
		/*#commondata
#Fri Nov 21 23:42:32 IST 2025
pwd=abc
un=xyz
url=https\://www.google.com/     */

	}

}
