package methodpackage;

import java.util.Scanner;

public class Bankmethod {
	
	int balance=15000;
	int cubal;
	public static void main(String[] args) {
		Bankmethod ob=new Bankmethod();
		ob.display();
		System.out.println("balance "+ob.balance);
		ob.depost();
		ob.withdraw();

	}
	public void display()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the bankname");
		String bankname=sc.next();
		System.out.println("enter the accnname");
		String accname=sc.next();
		System.out.println("enter the acconumber");
		int acno=sc.nextInt();
		System.out.println("enter the barnch");
		String branch=sc.next();
		System.out.println("enter the bankname");
		System.out.println("Bnak details");
		System.out.println(bankname);
		System.out.println(accname);
		System.out.println(acno);
		System.out.println(branch);
		
	}
	public void depost()
	{
		int deamount=1000;
		cubal=balance+deamount;
		System.out.println("current balance"+cubal);
	}
	public void withdraw()
	{
		int withdrae=500;
		int balam=cubal-withdrae;
		System.out.println("balance amount "+balam);
	}

}
