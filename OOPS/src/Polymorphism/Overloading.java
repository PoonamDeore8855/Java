package Polymorphism;

public class Overloading {
	
	void Mult(	int a, int b)
	{ System.out.println("Multiplication of 2 int vairables"+a+ " and" +a+ "and" +b+ "is" + a*b);	
	}
	
	void Mult(	float a, float b)
	{ System.out.println("Multiplication of  2 float vairables "+a+ " and" +b+ "is" + a*b);	
	}
	
	void Mult(	int a, int b, int c)
	{ System.out.println("Multiplication of 3 int vairables"+a+ ", " +b+ "and" +c+ "is" + a*b*c);	
	}
	
	void Mult(	float a, float b, float c, float d)
	{ System.out.println("Multiplication of 4 float vairables"+a+ ", " +b+ ", "+c+ "and" +d+ "is" + a*b);	
	}

	public static void main(String[] args) {
		Overloading ol = new Overloading();
		ol.Mult(4,3);
		ol.Mult(2.4f, 3.3f);
		ol.Mult(2,3,4,5);
		ol.Mult(4.2f, 4.5f, 5.5f, 5.6f);

	}

}
