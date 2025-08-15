package JSONFileWriteRead;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JSONFileReadExample {

	public static void main(String[] args) throws IOException, ParseException {
		
		JSONParser jsonParser=new JSONParser();
		
		FileReader fileReader=new FileReader("Shruthi.json");
		
		Object parseObeject=jsonParser.parse(fileReader);
		
		JSONObject jsonObject=(JSONObject)parseObeject;
		
		String name=(String)jsonObject.get("Name");
		Long age=(Long)jsonObject.get("Age");
		JSONArray array=(JSONArray)jsonObject.get("special Qualities");
		
		Iterator iterator=array.iterator();
		System.out.println("Name is : "+name);
		System.out.println("Age is : "+age);
		
		while (iterator.hasNext()) {
			System.out.println("Special Quality : "+iterator.next());
		}
		
		
	}

}
