 package JSONFileWriteRead;

import java.io.FileWriter;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class JsonFileWriteExample {

	public static void main(String[] args) throws IOException {

		JSONObject jsonobject= new JSONObject();
		jsonobject.put("Name", "Shruthi");
		jsonobject.put("Age", 3);
		
		//["Magical smile","Magnetic Eyes"]
		
		JSONArray jsonArray=new JSONArray();
		jsonArray.add("Magical smile");
		jsonArray.add("Magnetic Eyes");
		
		jsonobject.put("special Qualities",jsonArray);
		
		FileWriter fileWriter=new FileWriter("Shruthi.json");
		fileWriter.write(jsonobject.toJSONString());
		
		fileWriter.close();
		

	}

}
