package Constructer;

public class ParameterC {
	String name;
	String brid;
	ParameterC()
	{
		System.out.println("This is default Contructor");
	}
	ParameterC(String n, String b)
	{
		name =n;
		brid = b;
	}
	void test()
	{
		System.out.println("The name is "+name+" and brid is"+ brid);
	}

	public static void main(String[] args) {
		
 
		ParameterC d =new ParameterC("Sheru" , "Rodger");
		ParameterC b =new ParameterC();
		d.test();
	}

}
