package Operators;

import java.util.Scanner;

public class Relational {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Relational Operators
		
				Scanner s = new Scanner(System.in);
				
				System.out.println("Enter first number: ");
				int num1 = s.nextInt();
				
				System.out.println("Enter second number: ");
				int num2 = s.nextInt();
				
				System.out.println(num1+" == "+ num2 +" : "+ (num1==num2));
				System.out.println(num1+" != "+ num2 +" : "+ (num1!=num2));
				System.out.println(num1+" < "+ num2 +" : "+ (num1<num2));
				System.out.println(num1+" > "+ num2 +" : "+ (num1>num2));
				System.out.println(num1+" <= "+ num2 +" : "+ (num1<=num2));
				System.out.println(num1+" >= "+ num2 +" : "+ (num1>=num2));
	}

}
