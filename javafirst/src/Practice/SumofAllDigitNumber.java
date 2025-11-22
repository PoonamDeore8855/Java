package Practice;

import java.util.Scanner;

public class SumofAllDigitNumber {

	public static void main(String[] args) {
		
//		The sum of digits means adding each digit of a number together.
//		1+2+3+4=10
		
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        long n = sc.nextLong();
	        long sum = 0;

	        while (n > 0) {
	            sum += n % 10;
	            n = n / 10;
	        }

	        System.out.println("Sum of digits: " + sum);
	    }
	}


