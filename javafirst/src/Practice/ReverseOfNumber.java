package Practice;

import java.util.Scanner;

public class ReverseOfNumber {

	public static void main(String[] args) {
//		To reverse a number means to make its digits appear in opposite order.
//		1234 = 4321
		
		
	     Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int n = sc.nextInt();
	        int rev = 0;

	        while (n != 0) {
	            int digit = n % 10;
	            rev = rev * 10 + digit;
	            n = n / 10;
	        }

	        System.out.println("Reversed number: " + rev);
	    }
	


	}


