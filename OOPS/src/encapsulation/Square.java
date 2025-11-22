package encapsulation;

class Side
{
	private int side;

	public int getSide() {
		return side;
	}

	public void setSide(int side) {
		this.side = side;
	}
	
  int area()
	{
		return(side*side);
	}
}
public class Square {

	public static void main(String[] args) {
		// Area and perimeter of square

		Side sd =new Side();
		sd.setSide(12);
		System.out.println(sd.getSide());
		System.out.println("Area of square is"+sd.area());
//		System.out.println(sd.side);
	}

}
