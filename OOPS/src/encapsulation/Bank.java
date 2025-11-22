package encapsulation;

public class Bank {
	private String customername;
	private String a_no;
	private double balance;
	
	  public Bank(String name, String accNo, double balance) {
	        this.customername = name;
	        this.a_no = accNo;
	        this.balance = balance;
	  }
	  
	  

	public String getCustomername() {
		return customername;
	}



	  public String getA_no() {
		  return a_no;
	  }



	  public double getBalance() {
		  return balance;
	  }



	public static void main(String[] args) {
		
		Bank b = new Bank("Poonam","65746",1200);
		System.out.println(b.getBalance());
		System.out.println(b.getCustomername());
		System.out.println(b.getA_no());
		
		

	}

}
