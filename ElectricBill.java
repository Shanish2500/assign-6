package Assign6;
import java.util.Scanner;

public class ElectricBill {

	public static void main(String[] args) {
		int finalunits = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of units: ");
		int units = sc.nextInt();
		
		if(units <= 100) {
		   finalunits = units * 2;
		}
		else if(units <= 200) {
		 finalunits = (100 * 2) + (units - 100)*3;
		}else {
			finalunits = (100 * 2) + (100 * 3) +(units - 200) *5;
		}
		
		System.out.println("units: " + units);
		System.out.println("final units: " + finalunits);
		
	}

}