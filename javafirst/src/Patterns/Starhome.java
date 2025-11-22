package Patterns;

public class Starhome {

	public static void main(String[] args) {
		for(int i=1; i<=6; i++)
		{
			for(int j=6; j>i; j--)
			{
				System.out.print(' ');
			}
			for(int k=1; k<=i; k++)
			{
				System.out.print(" *");
			}
			System.out.println();
		}
		 int n=6;
	     for(int i=1; i<=n; i++)
		{
		
	    	 for(int j=1; j<=n; j++)
			{
				System.out.print(" *");
			}
		System.out.println();
		}
//	      *
//	      * *
//	     * * *
//	    * * * *
//	   * * * * *
//	  * * * * * *
//	  * * * * * *
//	  * * * * * *
//	  * * * * * *
//	  * * * * * *
//	  * * * * * *
//	  * * * * * *

	}

}
