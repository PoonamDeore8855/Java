package Patterns;

public class right2 {

	public static void main(String[] args) {
	// right  triangle from right side 
		
		
		for(int i=1; i<=5; i++)
		{
			for(int j=5; j>i; j--)//5 
			{
				System.out.print(' ');
			}
			for(int k=1; k<=i; k++)
			{
				System.out.print("*");
			}
			System.out.println();
		}

//		   *
//		   **
//		  ***
//		 ****
//		*****

	}

}
