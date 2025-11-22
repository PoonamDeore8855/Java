package Conditionals;

import java.util.Scanner;

public class IfClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Hello all , I am Poonam.");
//		
        Scanner s = new Scanner(System.in);
		
		System.out.print("Enter a number: ");
		int num = s.nextInt();
		
		if(num>100 ) {
			System.out.println( num + " is greater than 100 ");
			
		}
		s.close();
	}

}
