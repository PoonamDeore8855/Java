package Practice;

import java.util.Scanner;

public class Fibonasi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		each number is the sum of the two numbers before it.0 + 1 = 1
//				                                            1 + 1 = 2
//				                                            2 + 1 = 3
//				                                            2 + 3 = 5
//		 Scanner sc = new Scanner(System.in);
//	        System.out.print("Enter number of terms: ");
//	        int n = sc.nextInt();
//
//	        int a = 0, b = 1;
//	        System.out.print("Fibonacci Series: " + a + " " + b);
//
//	        for (int i = 2; i < n; i++) {
//	            int c = a + b;
//	            System.out.print(" " + c);
//	            a = b;
//	            b = c;
//	 
		
	  int n1 = 0, n2 = 1, n3;
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter  number of Fibonacci series: ");
	  int n=sc.nextInt();
	  
	  if(n == 1) 
	  {
		  System.out.println(n1);
	  }
	  else if(n == 2) 
	  {
		  System.out.println(n1+"\t"+n2);
	  } else
	  {
		  System.out.print(n1+"\t"+n2);
		  for(int i=3; i<=n; i++) 
		  {
			  n3= n1+n2;
			  n1=n2;
			  n2=n3;
		  
		  System.out.print("\t" +n3);
		  }
		  }
	
	
	}
	}


