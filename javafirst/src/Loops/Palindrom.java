package Loops;

import java.util.Scanner;

public class Palindrom {

	public static void main(String[] args) {
		  int n = 10;                   // you can change the number
	        int temp = n;
	        int rev = 0;

	        while(n > 0) {
	            int digit = n % 10;      // get last digit
	            rev = rev * 10 + digit;    // build reverse number
	            n = n / 10;            // remove last digit
	        }

	        if(temp == rev)
	            System.out.println(temp + " is a Palindrome number.");
	        else
	            System.out.println(temp + " is not a Palindrome number.");
	        }

	}


