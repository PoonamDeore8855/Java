package encapsulation;

class Human
{
	private int age;

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
}
public class Public {

	public static void main(String[] args) {
		Human p =new Human();
		p.setAge(21);
		int result = p.getAge();
		System.out.println("Age is"+ p.getAge());

	}

}
