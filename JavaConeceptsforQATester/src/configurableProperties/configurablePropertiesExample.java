package configurableProperties;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class configurablePropertiesExample {

	public static void main(String[] args) throws IOException {
		
	String urlString;
	String mydriver;
	String user;
	
	FileInputStream stream=new FileInputStream("config.Properties");
	Properties properties=new Properties();
	properties.load(stream);
	
	mydriver=	properties.getProperty("driver");
	urlString= properties.getProperty("URl");
	user= properties.getProperty("Username");
	
	System.out.println(urlString);
	System.out.println(mydriver);
	if (user.equalsIgnoreCase("arasi.r")) {
		System.out.println(user);
	}
	
	
	}

}
