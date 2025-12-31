package all_parser_method;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import models.Employee;

public class SAX_Parserwithuri {
	private static List<Employee> empList = new ArrayList<>();
	
	public static void main(String[] args) throws ParserConfigurationException, SAXException {
		try {
			File file = new File("all_xml_file/companywithuri.xml");
			SAXParserFactory factory = SAXParserFactory.newInstance();
			factory.setNamespaceAware(true);
			SAXParser saxParser = factory.newSAXParser();
			MyHandler handler = new MyHandler();
			saxParser.parse(file, handler);
			
		} catch (SAXException | IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void printAllEmployee() {
		for(Employee emp : empList) {
			System.out.println(emp);
		}
	}
	
	private static class MyHandler extends DefaultHandler{
		boolean bName = false;
		boolean bAge = false;
		boolean bPosition = false;
		boolean bSalary = false;
		
		String currentName;
        String currentAge;
        String currentPosition;
        String currentSalary;
        String empId;
		
		@Override
		public void startElement(String uri , String localName , String qName , Attributes attributes) {
			System.out.println(localName + " : " + uri  + "  :  " + qName);
			
			//System.out.println(localName + " : " + qName);
			if(qName.equalsIgnoreCase("emp:employee")) {
				empId = attributes.getValue("id");
				//System.out.println("Employee Id : " + empId);
			}
			else if(qName.equalsIgnoreCase("emp:name")) {
				bName = true;
			}
			else if(qName.equalsIgnoreCase("emp:age")) {
				bAge = true;
			}
			else if(qName.equalsIgnoreCase("emp:position")) {
				bPosition = true;
			}
			else if(qName.equalsIgnoreCase("emp:salary")) {
				bSalary = true;
			}
		}
		
		@Override
        public void characters(char[] ch, int start, int length) {
            if (bName) {
                currentName = new String(ch, start, length).trim();
                bName = false;
            }
            else if (bAge) {
                currentAge = new String(ch, start, length).trim();
                bAge = false;
            }
            else if (bPosition) {
                currentPosition = new String(ch, start, length).trim();
                bPosition = false;
            }
            else if (bSalary) {
                currentSalary = new String(ch, start, length).trim();
                bSalary = false;
            }
        }
		
		  @Override
	        public void endElement(String uri, String localName, String qName) {

	            //System.out.println("End Element → " + qName);

	            if (qName.equalsIgnoreCase("emp:employee")) {
	                Employee emp = new Employee(Integer.parseInt(empId),currentName,Integer.parseInt(currentAge),currentPosition,Double.parseDouble(currentSalary));
	                empList.add(emp);
	            }
	            if(qName.equalsIgnoreCase("company")) {
	            	System.out.println("\n==============================================================\n");
	            	printAllEmployee();
	            }
	        }
	}
}
