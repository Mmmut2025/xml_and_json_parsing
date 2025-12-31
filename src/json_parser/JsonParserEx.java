package json_parser;

import com.jsoniter.JsonIterator;
import com.jsoniter.spi.JsonException;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonParserEx {
    public static void main(String[] args) throws Exception {
    	File file = new File("src/json_parser/sample.json");
		FileInputStream fis = new FileInputStream(file);
		byte[] data = new byte[(int) file.length()];
		fis.read(data);
		fis.close();

		String jsonString = new String(data, "UTF-8");
        List<Student> students = new ArrayList<>();

        try {
            JsonIterator it = JsonIterator.parse(jsonString);
            while (it.readArray()) {
                Student s = new Student();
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
                        case "city":
                            s.setCity(it.readString());
                            break;
                        default:
                            it.skip(); // Skip unknown fields
                            break;
                    }
                }
                students.add(s);
            }
        } catch (IOException | JsonException e) {
            e.printStackTrace();
        }

        // Print parsed data
        for (Student s : students) {
            System.out.println(s);
        }
    }
}