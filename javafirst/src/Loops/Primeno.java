package Loops;

import java.util.Scanner;

public class Primeno {

	public static void main(String[] args) {
		
		//check the number is prime or composite
				Scanner sc = new Scanner(System.in);
		        System.out.println("enter the number:");
		        int number = sc.nextInt();
		        int count = 0;
		        
		        if(number>1) 
		        {
			        for(int i = 2; i < number; i++)
			        {
			            if(number % i == 0) 
			            { 
			               count++;
			            }
		            }    
		        if(count == 0) 
			        {
			           System.out.println(" number is prime");
			        }
		        else 
			        {
			           System.out.println("number is not prime");
			        }
		    }
		        else {
		        	 System.out.println("we cant declare " +number+ " as prime or composite");
		        }

	}

}
