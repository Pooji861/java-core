package decision_statement;
import java.util.Scanner;

public class EvenOddPrime {
	
	static boolean isEven(int num) {
		if (num%2 == 0)
			return true;
		else
			return false;
		}
	static boolean isPrime(int num) {
		if (num<=1)
			return false;
		
		for(int i=0;i<=num;i++) {
			if(num%i == 0)
				return false;
		}
	return true;
	}
	
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the Number");
	int n = sc.nextInt();
	
	if(isEven(n)) {
		System.out.println(n+"is an even number");
	}else {
		System.out.println(n+"is an odd number");
	}
	if(isPrime(n)) {
		System.out.println(n+"is a Prime number");
	}else {
		System.out.println(n+"is a odd number");
	}

  }

}
