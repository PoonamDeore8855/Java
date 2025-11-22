package Game;

import java.util.Scanner;

public class Kbc {

	public static void main(String[] args) {
		// kaun banega carorpati
		Scanner sc=new Scanner(System.in);
		System.out.println("Welcome to KBC!");
		String a[][] = new String[5][3];
		a[0][0] = "who is the Prime Minister of India?";
		a[0][1] = "[a.yogi Adityanath  b.rahul Gandhi  c.Virat Kohali  d.Narendra Modi]";
		a[0][2] = "d";
		
		a[1][0] = "who is the President of India?";
		a[1][1] = "[a.yogi Adityanath  b.rahul Gandhi  c.Droupadi Murmu  d.Narendra Modi]";
		a[1][2] = "c";
		
		a[2][0] = "What is the National Animal?";
		a[2][1] = "[a.Tigger  b.Lion  c.Cat  d.Peacock]";
		a[2][2] = "a";
		
		a[3][0] = "Who is the god of cricket ?";
		a[3][1] = "[a.Sachin Tendulkar  b.Rohit Sharma  c.Virat Kohali  d.Shumbhaman Gill]";
		a[3][2] = "a";
		
		a[4][0] = "what is the Capital City of India?";
		a[4][1] = "[a.Jaipur  b.Asam  c.New Dilhi  d.malegaon]";
		a[4][2] = "c";
		
		int price = 1000;
		String ans;
		int q = 0;
		boolean iscomplete = true;
		
		do {
			System.out.println(a[q][0]+"\n"+a[q][1]+"\n The answer is: ");
		    ans = sc.next();
		    if (ans.equals(a[q][2]))
		    {
		    	price = price + price*q;
		    	System.out.println("Congratulations you are Right!.. you won"+price+"rupees.\n");
		    }else{
		    	if(q==0) {
		    		System.out.println("Invalid answer");
		    	}
		    
		    {
		    	System.out.println("Invalid answer, you won "+price+"rupees.\n");
		    	iscomplete = false;
		    	break;
		    }
		    q++;
		}while(q<a.length);
		
		if(iscomplete == true) {
			System.out.println("Congratulation you won KBC...!!!");
		}
		
		
		
		
		
		
		
		
		
	}
	
}
