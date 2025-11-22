package Polymorphism;

public class OverPractice {

	  int Add(int a, int b) {
	        System.out.println("Addition of 2 int variables " + a + " and " + b + " is ");
	        return a + b;
	    }

	    int Add(int a, int b, int c) {
	        System.out.println("Addition of 3 int variables " + a + ", " + b + " and " + c + " is ");
	        return a + b + c;
	    }

	    long Add(long a, long b) {
	        System.out.println("Addition of 2 long variables " + a + " and " + b + " is ");
	        return a + b;
	    }

	    float Add(float a, float b, float c) {
	        System.out.println("Addition of 3 float variables " + a + ", " + b + " and " + c + " is ");
	        return a + b + c;
	    }

	    double Add(double a, double b) {
	        System.out.println("Addition of 2 double variables " + a + " and " + b + " is ");
	        return a + b;
	    }

	    double Add(double a, double b, double c, double d) {
	        System.out.println("Addition of 4 double variables " + a + ", " + b + ", " + c + " and " + d + " is ");
	        return a + b + c + d;
	    }


	
	public static void main(String[] args) {

		OverPractice op=new OverPractice();
		op.Add(2,3);
		op.Add(200,343);
		op.Add(234,321);
		op.Add(2.4f,3.7f, 4.5f, 6.5f);
		op.Add(245,345,653,644);
		
   
	}

}
