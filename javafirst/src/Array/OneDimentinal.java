package Array;

import java.util.Arrays;
import java.util.Scanner;

public class OneDimentinal {

	public static void main(String[] args) {
		// One diamentinal array
		Scanner sc=new Scanner(System.in);
		int[] array;
		System.out.println("Enter number of elements in 1D array");
		int n = sc.nextInt();
		array = new int[n];
		int a;
		for(int i=0; i<n; i++)
		{
			System.out.println("Enter the number for index"+i+": ");
			a = sc.nextInt();
			array[i] =a;
		}

		for(int j=0; j<n; j++)
		
		{
			
			System.out.println("array["+j+"]="+array[j]);
			
		}
		Arrays.sort(array);
		System.out.println(Arrays.toString(array));
	}

}
