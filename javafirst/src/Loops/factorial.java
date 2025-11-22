package Loops;

import java.util.Scanner;

public class factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// factorial
				Scanner sc = new Scanner(System.in);
		        System.out.println("enter the number:");
		        int number = sc.nextInt();
		        int fact  = 1;
		        for(int i = 1; i <=number; i++)
		        {
		        	fact = fact*i;
		        	
		        }
		        System.out.println("factorial of "+number+" is" + fact);
		       
	}

}
