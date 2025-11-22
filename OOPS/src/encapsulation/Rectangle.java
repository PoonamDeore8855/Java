package encapsulation;

 class Area
{
	 int length;
	 int breadth;
	 
	 Area(int l , int b)
	 {
		 this.length = l;
		 this.breadth = b;
	 }
	 
	 void getArea()
	 {
		 int area = length * breadth;
		 System.out.println(area);
	 }
	
}
public class Rectangle {

	public static void main(String[] args) {
//		Area of rectangle

		Area ar =new Area(17,12);
		ar.getArea();
		System.out.println(ar.length);
		System.out.println(ar.breadth);
		
	}

}
