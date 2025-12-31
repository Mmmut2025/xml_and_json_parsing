package all_parser_method;

import com.ximpleware.AutoPilot;
import com.ximpleware.VTDGen;
import com.ximpleware.VTDNav;

public class VDT_ParserUsingXPath {
	public static void main(String[] args) throws Exception {
		VTDGen vg = new VTDGen();
		vg.parseFile("all_xml_file/college.xml", false);
		VTDNav vn = vg.getNav();
		
		AutoPilot autoPilot = new AutoPilot(vn);
		autoPilot.selectXPath("/college/staff");
		
		while(autoPilot.evalXPath() != -1) {   //if staff found then don't return -1 and go ahead
			System.out.println("staff Id : " + vn.toString(vn.getAttrVal("id")));
			System.out.println("Dep Name : " + vn.toString(vn.getAttrVal("dep_name")));
			if(vn.toElement(VTDNav.FIRST_CHILD,"employee")) {
				do {
					System.out.println("     Emp Id : " + vn.toString(vn.getAttrVal("id")));
					System.out.println("     Emp Name : " + vn.toString(vn.getAttrVal("name")));
				}while(vn.toElement(VTDNav.NEXT_SIBLING,"employee"));
			}
			
			if(vn.toElement(VTDNav.NEXT_SIBLING,"salary")) {
				System.out.println("     Salary Id: " + vn.toString(vn.getAttrVal("id")));
				vn.toElement(VTDNav.FIRST_CHILD,"basic"); //go inside salary child
				do {
					System.out.println("            " +vn.toString(vn.getCurrentIndex()) +  " : " + vn.toString(vn.getText()));
				}while(vn.toElement(VTDNav.NEXT_SIBLING));
				vn.toElement(VTDNav.PARENT); //goes to the level of salary
			}
			vn.toElement(VTDNav.PARENT); //now goes to the level of staff
			System.out.println("========================================================");
		}
	}
}
