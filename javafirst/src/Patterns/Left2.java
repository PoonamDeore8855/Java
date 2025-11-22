package Patterns;

public class Left2 {

	public static void main(String[] args) {
		// left  triangle from left side 
		
				for(int i=1; i<=5; i++)
				{
					for(int j=5; j>0; j--)//5 
					{
						System.out.print(' ');
					}
					for(int k=1; k<=i; k++)
					{
						System.out.print("*");
					}
					System.out.println();
				}
				
//				 *
//			     **
//			     ***
//			     ****
//			     *****

	}

}
