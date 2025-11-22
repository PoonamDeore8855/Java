package Practice;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		A factorial number is the product of all positive integers from 1 up to that number.
//		        2! = 2 × 1	2
//				3	3! = 3 × 2 × 1	6
//				4	4! = 4 × 3 × 2 × 1	24
//				5	5! = 5 × 4 × 3 × 2 × 1	120
		  Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int n = sc.nextInt();
	        int fact = 1;

	        for (int i = 1; i <= n; i++) {
	            fact = fact * i;
	        }

	        System.out.println("Factorial of " + n + " is: " + fact);
	    }
	}


