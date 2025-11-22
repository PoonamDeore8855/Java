package Loops;

import java.util.Scanner;

public class Table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1; i<=10; i++);
//		{
//			System.out.println(17 + "*" + i + "="+ 17*i);
//		}

//		for(int i=10; i>=1; i--)
//		{
//			System.out.println(17 + "*" + i + "="+ 17*i);
//		}
		
		
		Scanner sc = new Scanner(System.in);
        System.out.println("enter the number:");
        int i = sc.nextInt();
        
        for(i=10; i>=1; i--)
    		{
    			System.out.println(17 + "*" + i + "="+ 17*i);
    		}

	}

}
