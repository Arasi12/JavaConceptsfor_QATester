package FileWritingOperations;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


public class BufferedWriterExample {

	public static void main(String[] args) throws IOException {
		String location="MyFileBuffererdWriter.txt";
		String content="Winter  is Coming!!";

		FileWriter fileWriter=new FileWriter(location);
		BufferedWriter bufferedWriter=new BufferedWriter(fileWriter);
		bufferedWriter.write(content);
		bufferedWriter.close();
	}

}
