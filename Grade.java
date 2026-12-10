package Assign6;

import java.util.Scanner;

public class Grade {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter marks: ");
		int marks = sc.nextInt();
		
		if(marks<0 || marks>100) {
			System.out.println("invalid marks");
		}
		else if(marks >= 90 && marks <= 100) {
			System.out.println(marks + " Grade A");
		}
		else if(marks >= 75 && marks <=89) {
			System.out.println(marks + " Grade B");
		}
		else if(marks >= 50 && marks <=74) {
			System.out.println(marks + " Grade C");
		}else {
			System.out.println(marks + " Fail");
		}
		
	}

}