//package Abstraction;
//
//abstract class Bike
//{
//	abstract void run();
//}
//
//
//class Hero extends Bike
//{
//	void run()
//	{
//		System.out.println("The XMR 250 runs very well. which is from Hero Motors.");
//	}
//}
//public class Abstract1 {
//
//	public static void main(String[] args) {
//	Hero h = new Hero();
//	h.run();
//
//	}
//
//}



package Abstraction;

abstract class Bike
{
	abstract void run();
}


class Hero extends Bike
{
	void start()
	{
		System.out.println("Bike starts.");
	}
	
	void run()
	{
		System.out.println("The XMR 250 runs very well. which is from Hero Motors.");
	}
	
	static String stop() {
		return "Bike can stop";
	}
}
public class Abstract1 {

	public static void main(String[] args) {
	Hero h = new Hero();
	h.run();
	System.out.println(Hero.stop());

	}

}