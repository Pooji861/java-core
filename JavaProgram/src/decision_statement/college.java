package decision_statement;

public class college {
	int sID;
	String sName;
	String sAddress;
	String sDepartment;
	String sBloodGroup;
	char sSec;
	
	String pname;
	int pID;
	int pSalary;
	String pDepartment;
	public college(int sID, String sName, String sAddress, String sDepartment, String sBloodGroup, char sSec) {
		this.sID = sID;
		this.sName = sName;
		this.sAddress = sAddress;
		this.sDepartment = sDepartment;
		this.sBloodGroup = sBloodGroup;
		this.sSec = sSec;
	}
	public college(String pname, int pID, int pSalary, String pDepartment) {
		this.pname = pname;
		this.pID = pID;
		this.pSalary = pSalary;
		this.pDepartment = pDepartment;
	}
	void printStudentData() {
		System.out.println("----------------------");
		System.out.println("ID:"+sID);
		System.out.println("Name:"+sName);
		System.out.println("Address:"+sAddress);
		System.out.println("Department:"+sDepartment);
		System.out.println("BloodGroup:"+sBloodGroup);
		System.out.println("Section:"+sSec);
	}
	void printProfessorData() {
		System.out.println("----------------------");
		System.out.println("Name:"+pname);
		System.out.println("ID:"+pID);
		System.out.println("Salary:"+pSalary);
		System.out.println("Department"+pDepartment);
	}
	public static void main(String[] args) {
		college Chirag = new college(101,"chirag","puttur","AIML","B+",'C');
		college Ashith = new college(102,"Ashith","Puttur","AIML","A+",'B');
		
		Chirag.printStudentData();
		Ashith.printStudentData();
		
		college Abhishek = new college("Abhishek",678,67000,"AIML");
		college Govindaraj = new college("Govindaraj.P",800,88000,"AIML");
		
		Abhishek.printProfessorData();
		Govindaraj.printProfessorData();
	}
}
