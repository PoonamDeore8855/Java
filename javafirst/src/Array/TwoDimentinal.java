package Array;

import java.util.Scanner;

public class TwoDimentinal {

	public static void main(String[] args) {
		// Two Dimentinal array
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of classes: ");
		int m = sc.nextInt();
		System.out.print("Enter number of student(all Classes): ");
		int std=sc.nextInt();
		
		int arr[][] = new int[m][std];
		for(int i=0; i<m; i++)
		{
			for(int j=0; j<arr[i].length; j++)
			{
				System.out.println("Enter the age of class "+(i+1)+" 's"+(j+1)+"student: ");
				arr[i][j]=sc.nextInt();
			}
			System.out.println();
		}
		System.out.println();
		for(int i=0; i<m; i++)
		{
			for(int j=0; j<arr[i].length; j++)
			{
				System.out.println("The age of class "+(i+1)+" 's"+(j+1)+"student is: "+arr[i][j]);

			}
		}

	}

}
