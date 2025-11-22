package Game;

public class Project2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[][] numbers = {
		                 {2,5,6,4,32,7},
		                 {4,6,4,2,7,4,2},
		                 {6,9,5,3,2,4,2,4} };
		System.out.println("Enter the even numbers");
		for(int i=0; i<numbers.length; i++)
		{ 
			for(int j=0; j<numbers[i].length; j++) {
				
			if(numbers[i][j] % 2 == 0 ) {
				System.out.print(numbers[i][j] + " ");
			}
			}
			
		}
	}

}
