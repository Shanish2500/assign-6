package Assign6;
import java.util.Scanner;

public class AtmWithdrawal {
	int orginalPin = 12345;
	int balance = 5000;
	
	boolean pinVerfication(int pin) {
		if(pin == orginalPin ) {
			System.out.println("pin entered successfully");
			return true;
		}else {
			System.out.println("wong pin");
			return false;
		}
	}
	
	void CheckBalnce(int amount) {
		if(amount<= balance) {
			System.out.println("withdrawal successful");
		}else {
			System.out.println("insufficient balance");
		}
	}
	
	public static void main(String[] args) {
		AtmWithdrawal obj = new AtmWithdrawal();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter pin: ");
		int pin = sc.nextInt();
      
		if(obj.pinVerfication(pin)) {
			System.out.println("enter withdrawal amount: ");
			int amount = sc.nextInt();
			
			obj.CheckBalnce(amount);
		}
		
	}

}