package Conditionals;

import java.util.Scanner;

public class ElseIfClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Scanner s = new Scanner(System.in);
		
		System.out.print("Enter a number: ");
		int num = s.nextInt();
		
		if(num>100 ) {
			System.out.println( num + " is greater than 100 ");
			
		}
		else if(num < 100) {
			System.out.println( num + " is smaller than 100 ");
		}
		else {
			System.out.println( "  Given number is equals to  Hundread ");
		}
		s.close();
	}

}
