package Object;

import java.util.Scanner;

public class AnimalContructer {
	String name;
	String color;
	String food;
	
	AnimalContructer(String name, String color, String f)
	{
		this.name = name;
		this.color = color;
		this.food = f;
	}
	
	
	void display()
	{
		System.out.println("Dog name: "+name);
		System.out.println("Dog color: "+color);
		System.out.println("Dog food: "+food);
	}
	public static void main(String[] args) {
		

		String name; String food;  String color;
		Scanner sc=new Scanner(System.in);
		System.out.println("Animal Number: ");
		int n=sc.nextInt();
		AnimalContructer obj[] =  new AnimalContructer[n];
		  
		
		for(int i=0; i<n; i++)
		{
			System.out.println("Enter name: ");
			name = sc.next();
			
			System.out.println("Enter color: ");
			color = sc.next();
			
			System.out.println("Enter food: ");
			food = sc.next();
			
			obj[i] = new AnimalContructer(name, color, food );
		}
		
		for(int i=0; i<n; i++) 
		{
			obj[i].display();
		}
		
		
		
		
		
		
		
		
//		AnimalContructer AC1 = new AnimalContructer("Tommy", "Brown", "Chicken");
//		AnimalContructer AC2 = new AnimalContructer("Idea", "Black", "Roti");
//		AnimalContructer AC3 = new AnimalContructer("Julie", "White", "Milk");
//		AC1.display();
//		AC1.display();
//		AC1.display();
	}

}
