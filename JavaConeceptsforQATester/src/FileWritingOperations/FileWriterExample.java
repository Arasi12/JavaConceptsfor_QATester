package FileWritingOperations;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterExample {

	public static void main(String[] args) throws IOException {
		
		String location="MyFileFileWriter.txt";
		String content="Learning Java is Simple";
		
		FileWriter fileWriter=new FileWriter(location);
		fileWriter.write(content);
		fileWriter.close();

	}

}
