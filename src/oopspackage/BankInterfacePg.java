package oopspackage;

import java.util.Scanner;

interface Bank{
	public void acco_details();
	public void balance();
	public void depost();
	public void withdraw();
}

class PersonA implements Bank{
	int current_bal;
	int depost;
	int withdraw;
	int bal=15000;
	int debal;
	Scanner sc=new Scanner(System.in);
	@Override
	public void acco_details()
	{
		System.out.println("Welcome");
		System.out.println("enter the account number ");
		int no=sc.nextInt();
		System.out.println("account holder name " +no);
	}
	@Override
	public void balance() {
		
		System.out.println("balance " +bal);
		
	}

	@Override
	public void depost() {
		System.out.println("enter the depost amount");
		depost=sc.nextInt();
		debal=bal+depost;
		System.out.println("current balance after the depost "+debal);
		
	}

	@Override
	public void withdraw() {
		System.out.println("enter the withdraw amount");
		withdraw=sc.nextInt();
		int wbal=debal-withdraw;
		System.out.println("current balance after the withdraw "+wbal);
		
	}
	
}
class Personb implements Bank{

	@Override
	public void acco_details() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void balance() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void depost() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void withdraw() {
		// TODO Auto-generated method stub
		
	}
	
}

public class BankInterfacePg {

	public static void main(String[] args) {
		PersonA ob=new PersonA();
		ob.acco_details();
		ob.balance();
		ob.depost();
		ob.withdraw();

	}

}
