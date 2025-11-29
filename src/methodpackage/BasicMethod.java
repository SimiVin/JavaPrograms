package methodpackage;

public class BasicMethod {

	public static void main(String[] args) {
		BasicMethod ob=new BasicMethod();
		ob.add();
		int s=ob.sub(40, 15);
		System.out.println("subtraction ="+s);
		int m=ob.multi();
		System.out.println("muti ="+m);
		ob.div(20, 5);

	}
	//method without returntype and without argument
	public void add()
	{
		int a=10,b=20;
		int c=a+b;
		System.out.println("add = "+c);
	}
	
	//method with returntype and with argument
	public int sub(int a,int b)
	{
		int c=a-b;
		return c;
	}
	
	//method with returntype and without argument
	public int multi()
	{
		int a=20,b=10;
		int c=a*b;
		return c;
		
	}
	
	//method without returntype and with argument
	public void div(int a,int b)
	{
		int c=a/b;
		System.out.println("div ="+c);
	}

}
