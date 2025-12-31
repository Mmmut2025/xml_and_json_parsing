package all_parser_method;

import java.io.File;
import java.io.IOException;

import javax.swing.text.Document;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class Dom_Parser {
	public static void main(String[] args) {
		try {
			File xmlFile = new File("all_xml_file/company.xml");
			DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
			org.w3c.dom.Document doc = dBuilder.parse(xmlFile);
			doc.getDocumentElement().normalize();
			
			NodeList empNodeList = doc.getElementsByTagName("employee");
			for(int x = 0 ; x < empNodeList.getLength() ; x++) {
				Node empData = empNodeList.item(x);
				NodeList empDetails = empData.getChildNodes();
				for(int i = 0 ; i < empDetails.getLength(); i++) {
					Node emp = empDetails.item(i);
					if(emp.getNodeType() == Node.ELEMENT_NODE && "position".equals(emp.getNodeName())) {
						System.out.println(emp.getTextContent());
					}
				}
			}
			
		} catch (ParserConfigurationException | SAXException | IOException e) {
			e.printStackTrace();
		}
	}
}
