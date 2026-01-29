package decision_statement;

public class Flipcart {
	String eName;
	int eId;
	String eAddress;
	String eEmail;
	int ePrice;
	
	String sName;
	long sCno;
	int sSalary;
	
	public Flipcart(String eName, int eId, String eAddress, String eEmail, int ePrice) {
		this.eName = eName;
		this.eId = eId;
		this.eAddress = eAddress;
		this.eEmail = eEmail;
		this.ePrice = ePrice;
	}
	
	public Flipcart(String sName, long sCno, int sSalary) {
		this.sName = sName;
		this.sCno = sCno;
		this.sSalary = sSalary;
	}
	
	void printEnduserData() {
		System.out.println("-------------------------------------");
		System.out.println("Details of Enduser:"+eName);
		System.out.println("-------------------------------------");
		System.out.println("Name:"+eName);
		System.out.println("Id:"+eId);
		System.out.println("Address:"+eAddress);
		System.out.println("Email:"+eEmail);
		System.out.println("Price:"+ePrice);
	}
	
	void printSalerData() {
		System.out.println("-------------------------------------");
		System.out.println("Details of Saler:"+sName);
		System.out.println("-------------------------------------");
		System.out.println("Name:"+sName);
		System.out.println("Contact number:"+sCno);
		System.out.println("Salary:"+sSalary);
	}

	public static void main(String[] args) {
		Flipcart chirag=new Flipcart("Chirag",101,"Puttur","chirag@gmail.com",650);
		chirag.printEnduserData();
		Flipcart ashith=new Flipcart("Ashith",102,"Mangalore","ashith@gmail.com",300);
		ashith.printEnduserData();
		
		Flipcart abhishekh=new Flipcart("Abhishekh",9876543210l,6500);
		abhishekh.printSalerData();
		Flipcart shruthi=new Flipcart("Shruthi",7654321890l,4000);
		shruthi.printSalerData();

	}

}