package rahulshettyacademy.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.io.FileUtils;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class DataReader {
	
	public List<HashMap<String, String>> getJSONData(String filepath) throws IOException {
		
		//Read JSON to String
		String json= FileUtils.readFileToString(new File(filepath),StandardCharsets.UTF_8);
		
		//string to HashMap
		ObjectMapper mapper= new ObjectMapper();
List <HashMap<String,String>> data= mapper.readValue(json, new TypeReference <List <HashMap<String,String>>>(){});
return data;

				
		
}
	}


