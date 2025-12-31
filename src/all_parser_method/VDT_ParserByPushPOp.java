package all_parser_method;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import com.ximpleware.NavException;
import com.ximpleware.ParseException;
import com.ximpleware.VTDGen;
import com.ximpleware.VTDNav;

public class VDT_ParserByPushPOp {
	public static void main(String[] args) {
		try {
			File f = new File("all_xml_file/company.xml");
	        FileInputStream fis = new FileInputStream(f);
	        byte[] ba = new byte[(int)f.length()];
	        fis.read(ba);
	        
	        VTDGen vg = new VTDGen();
	        vg.setDoc(ba);
	        vg.parse(false);
	        
	        
	        VTDNav vn = vg.getNav();
	        if(vn.matchElement("company")) {
	            System.out.println("XML Parsing Started");
	            if(vn.toElement(VTDNav.FIRST_CHILD,"employee")) {
	                do {
	                	
	                    System.out.println("\nempId : " + vn.toString(vn.getAttrVal("id")));
	                    vn.push(); //set the mark at employee then jump to first child
	                    if(vn.toElement(VTDNav.FIRST_CHILD)) {
	                        do {
	                            System.out.print(vn.toString(vn.getCurrentIndex())+ " => ");
	                            System.out.println(vn.toString(vn.getText()));
	                        }while(vn.toElement(VTDNav.NEXT_SIBLING));
	                       //when all child completed then again go back to mark point
	                        vn.pop(); //again go to employee
	                    }
	                }while(vn.toElement(VTDNav.NEXT_SIBLING)); //go the next employee
	            }
	        }
			
		} catch (IOException | ParseException | NavException e) {
			e.printStackTrace();
		}
	}
}
