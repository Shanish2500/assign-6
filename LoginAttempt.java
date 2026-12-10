package Assign6;

import java.util.Scanner;

public class LoginAttempt {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
	
		int orginalPassword = 2309;
		int attempts = 1;
		
		while(attempts <= 3) {
			System.out.println("Enter password: ");
			int password = sc.nextInt();
			
			if(orginalPassword == password) {
				System.out.println("login successful");
				break;
			}else {
				System.out.println("invalid password");
				attempts++;
			}
		}
		
	}

}