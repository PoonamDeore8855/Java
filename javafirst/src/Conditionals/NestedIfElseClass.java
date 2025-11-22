package Conditionals;

import java.util.Scanner;

public class NestedIfElseClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Username:");
		 String username = s.nextLine();
		 if(username.equals("poonam@17")) {
			 System.out.println("Enter your PASSWORD");
			 String pass = s.next();
			 if(pass.equals("Galaxy@21") ) {
				 System.out.println(" Hello "+username);
			 }
			 else {
				 System.out.println("Invalid PASSWORD");
			 }
		 }
		 else {
			 System.out.println("Invalid  Username Please try again");
		 }
	}

	}


