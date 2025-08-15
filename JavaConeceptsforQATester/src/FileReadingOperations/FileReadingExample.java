package FileReadingOperations;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileReadingExample {

	public static void main(String[] args) throws IOException {
		
		String location="FiletoRead.txt";
		
		FileReader filereader=new FileReader(location);
		
		BufferedReader bufferedReader=new BufferedReader(filereader);
		String readtextString;
		
		
		
		
		while ((readtextString =bufferedReader.readLine())!=null) {
			System.out.println(readtextString);
			
		}
		
		bufferedReader.close();
	}

}
