package Operators;

import java.util.Scanner;

public class Arithmatic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Arithmatic Operators
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter first number: ");
		int num1 = s.nextInt();
		
		System.out.println("Enter second number: ");
		int num2 = s.nextInt();
		
		System.out.println("Addition of "+ num1 +" and "+num2+" is "+ (num1+num2));
		System.out.println("Substraction of "+ num1 +" and "+num2+" is "+ (num1-num2));
		System.out.println("Multiplication of "+ num1 +" and "+num2+" is "+ (num1*num2));
		System.out.println("Division of "+ num1 +" and "+num2+" is "+ (num1/num2));
		System.out.println("Reminder when of "+ num1 +" is divided by "+num2+" is "+ (num1%num2));
		s.close();
	}

}
