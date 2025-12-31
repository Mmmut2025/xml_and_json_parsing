package all_parser_method;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import dao.EmployeeDao;

public class Dom_Parser2 {
	public static void main(String[] args) {
		try {
			File xmlFile = new File("all_xml_file/company.xml");
			DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
			org.w3c.dom.Document doc = dBuilder.parse(xmlFile);
			doc.getDocumentElement().normalize();
			
			System.out.println("Rool element : " + doc.getDocumentElement().getNodeName()+"\n");
			NodeList nodeList = doc.getElementsByTagName("employee");
			
			for(int temp = 0 ; temp < nodeList.getLength() ; temp++) {
				Node node = nodeList.item(temp);
				
				if(node.getNodeType() == Node.ELEMENT_NODE) {
					Element element = (Element)node;
					String id = element.getAttribute("id");
					System.out.println("Employee ID : "+ id);
					String name = element.getElementsByTagName("name").item(0).getTextContent();
					System.out.println("Name : " + name);
					String age = element.getElementsByTagName("age").item(0).getTextContent();
					System.out.println("Age : " + age);
					String position = element.getElementsByTagName("position").item(0).getTextContent();
					System.out.println("Position : " + position);
					String salary = element.getElementsByTagName("salary").item(0).getTextContent();
					System.out.println("Salary : " + salary);
					System.out.println("\n========================================================\n");
					EmployeeDao.saveData(id, name, age, position, salary);
				}
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
