package Object;

public class ArrayOfObject {

//	ArrayOfObject()
//	{
//		
//	}
	
	
	
	String name;
	int age;
	int roll;
	
	ArrayOfObject(String st, int a, int r)
	{
		this.name = st;
		this.age = a;
		this.roll = r;
	}
	
	
	void display()
	{
		System.out.println("Hello I am "+name+" I am "+age+"Years old and my roll number"+roll+".");
	}
	public static void main(String[] args) {
		ArrayOfObject obj[] =  new ArrayOfObject[3];
		
//		obj[0] = new ArrayOfObject();
//		obj[1] = new ArrayOfObject();
//		obj[2] = new ArrayOfObject();
		
		
		obj[0] = new ArrayOfObject("Poonam", 21, 1);
		obj[1] = new ArrayOfObject("Rahul", 21, 2);
		obj[2] = new ArrayOfObject("Annvi", 20, 1);
		
		
		obj[1].display();

	}

}
