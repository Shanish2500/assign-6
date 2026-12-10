package Assign6;

public class SkipMultiples {

	public static void main(String[] args) {
		for(int i=0; i<=30; i++) {
			if(i%3==0) {
				continue;  //----> skips the current iteration
			}
			System.out.print(i + " ");
		}
	}

}