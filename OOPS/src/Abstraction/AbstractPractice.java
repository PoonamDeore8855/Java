package Abstraction;

abstract class Shape {
    abstract void area();   
}

class Circle extends Shape {
    float r = 5;

    void area() {
        System.out.println("Area of Circle: " + (3.14 * r * r));
    }
}

class Rectangle extends Shape {
    float l = 4;
    float w = 6;

    void area() {
        System.out.println("Area of Rectangle: " + (l * w));
    }
}
public class AbstractPractice {

	public static void main(String[] args) {
		 Shape c = new Circle();   
	        Shape r = new Rectangle(); 
	        
	        c.area();   
	        r.area(); 
		

		
	}

}
