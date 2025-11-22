package Array;

public class ReversDigonalArray {

	public static void main(String[] args) {
		int arr[][] = {
				     {11,12,13,14},
				     {15,16,17,18},
				     {19,20,21,22},
				     {23,24,25,26},
				    }; 
		 System.out.println("Reverse diagonal elements:");

	        for (int i = 0; i < 4; i++) {
	            System.out.println(arr[i][4 - 1 - i]);
	        }
		}

	}


