package Operators;

import java.util.Scanner;

public class Logical {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Logical Operators
		
		Scanner s = new Scanner(System.in);
			
			System.out.println("Enter first number: ");
			int a = s.nextInt();
			
			System.out.println("Enter second number: ");
			int b = s.nextInt();
			
			System.out.println("Enter third number: ");
			int c = s.nextInt();
			
			System.out.println("a<b and b<c : "+ (a<b && b<c));
			System.out.println("a<b or b<c : "+ (a<b || b<c));
			System.out.println("not  b<c : "+ !(b<c));

	}

}
