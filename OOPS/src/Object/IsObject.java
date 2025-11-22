package Object;

public class IsObject {

	public static void main(String[] args) {
	IsObject isobj = new IsObject();
	
	boolean ob = isobj instanceof IsObject;
	if(ob == true)
	{
		System.out.println("isobj is an object of IsObject class");
	}
	else
	{
		System.out.println("isobj is not an object of IsObject class");
	}

	}

}
