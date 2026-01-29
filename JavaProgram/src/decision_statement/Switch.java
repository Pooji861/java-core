package decision_statement;
import java.util.Scanner;

public class Switch {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1: Red  Rose!");
		System.out.println("2: Apple IPAD!");
		System.out.println("3: Dairy Milk Chocolate!");
		System.out.println("4: White Rose!");
		int choice = sc.nextInt();
		int opt = sc.nextInt();
		
		
		switch(choice) {
		case 1:{
			System.out.println("The Red Rose cost around 300rs#");
			System.out.println("Enter the amount");
			int amount = sc.nextInt();
			if(amount >= 30) {
				System.out.println("Payment Done!");
				System.out.println("Thank You!");
		    }
		else{
			System.out.println("Task is successfully completed!");
		}
			
		switch(opt) {
		case 1:{
			System.out.println("Enter Your Password:");
			int pass = sc.nextInt();
			
			if(pass==23456) {
				System.out.println("Payment Successfully Completed!");
			}else {
				System.out.println("Thank You! Please Visit Again!");
			}
			break;
		}
		// case statements are used to use for selection choice cases
		// switch statements are used to switch between the different between the cases
		case 2:{
			System.out.println("Your rose price is 350");
			System.out.println("Enter the amount:");
			int amount1 = sc.nextInt();
			if (amount1 >= 30) {
				System.out.println("Payment Done!");
				System.out.println("ThankYou!");
			}else {
				System.out.println("Enter the Correct amount:");
				}
			break;
		}
			
			}
			break;
		}
		}

	}

}
