package Object;

public class Poonam {
	
		void add(int a, int b) 
		{
			int c=a+b;
			System.out.println("Result:"+c);
		}
		void sub(int a, int b)
		{
			int c=a-b;
			System.out.println("Result:"+c);
		}
		void mult(int a, int b)
		{
			int c=a*b;
			System.out.println("Result:"+c);
		}
		
	

	public static void main(String[] args) {
		Poonam c= new Poonam();
		c.add(10, 20);
		c.sub(10, 20);
		c.mult(10, 20);

	}

}
