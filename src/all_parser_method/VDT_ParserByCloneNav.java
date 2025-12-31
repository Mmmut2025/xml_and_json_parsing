package all_parser_method;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import com.ximpleware.NavException;
import com.ximpleware.ParseException;
import com.ximpleware.VTDGen;
import com.ximpleware.VTDNav;

public class VDT_ParserByCloneNav {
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
	                    VTDNav vn2 = vn.cloneNav(); //create the clone pointer of vn then iterate through cloned pointer
	                    if(vn2.toElement(VTDNav.FIRST_CHILD)) {
	                        do {
	                            System.out.print(vn2.toString(vn2.getCurrentIndex())+ " => ");
	                            System.out.println(vn2.toString(vn2.getText()));
	                        }while(vn2.toElement(VTDNav.NEXT_SIBLING)); 
	                    }
	                }while(vn.toElement(VTDNav.NEXT_SIBLING)); //again go to the next sibling of employee using vn
	            }
	        }
			
		} catch (IOException | ParseException | NavException e) {
			e.printStackTrace();
		}
	}
}
