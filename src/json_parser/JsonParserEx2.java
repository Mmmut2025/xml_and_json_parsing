package json_parser;

import com.jsoniter.JsonIterator;
import com.jsoniter.spi.JsonException;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonParserEx2 {
    public static void main(String[] args) throws Exception {
    	File file = new File("src/json_parser/parsing.json");
		FileInputStream fis = new FileInputStream(file);
		byte[] data = new byte[(int) file.length()];
		fis.read(data);
		fis.close();

		String jsonString = new String(data, "UTF-8");
        List<Student2> students = new ArrayList<>();

        try {
            JsonIterator it = JsonIterator.parse(jsonString);
            while (it.readArray()) {
                Student2 s = new Student2();
                String key;
                
                // Read object fields
                while ((key = it.readObject()) != null) {
                    switch (key) {
                    	case "id":
                    		s.setId(it.readInt());
                    		break;
                        case "age":
                            s.setAge(it.readInt());
                            break;
                        case "name":
                            s.setName(it.readString());
                            break;
                            
                            
                        case "address": {
                        	Address address = new Address();
                        	String addKey;
                        	while ((addKey = it.readObject()) != null) {
                        		switch (addKey) {
                        			case "hno":
                        				address.setHno(it.readInt());
                        				break;
                        				
                        			case "street":
                        				address.setStreet(it.readString());
                        				break;
                        				
                        			case "city":
                        				address.setCity(it.readString());
                        				break;
                        				
                        			case "state":
                        				address.setState(it.readString());
                        				break;
                        		}
                        	}
                        	s.setAddress(address);
                        	break;
                        }
                        		
                        case "cities":
                        	ArrayList<String> allCitites = new ArrayList<>();
                        	while(it.readArray()) {
                        		allCitites.add(it.readString());
                        	}
                        	s.setCities(allCitites);
                    }
                }
                students.add(s);
            }
        } catch (IOException | JsonException e) {
            e.printStackTrace();
        }

        // Print parsed data
        for (Student2 s : students) {
            System.out.println(s);
        }
    }
}