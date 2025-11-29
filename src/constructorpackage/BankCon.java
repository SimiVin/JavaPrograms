package constructorpackage;

public class BankCon {
	
	int accono;
	String aname;
	int balance;
	
	public BankCon(int accono,String aname,int balance)
	{
		this.accono=accono;
		this.aname=aname;
		this.balance=balance;
	}
	
	public void display()
	{
		System.out.println("account no " +accono);
		System.out.println("account name " +aname);
		System.out.println("balance " +balance);
	}

	public static void main(String[] args) {
		System.out.println("Bank details");
		BankCon ob=new BankCon(45789647,"Roy",15000);
		ob.display();
		
		BankCon ob1=new BankCon(78459632,"Rahul",25000);
		ob1.display();
		
		BankCon ob2=new BankCon(23568974,"Vinitha",5000);
		ob2.display();
	}

}
