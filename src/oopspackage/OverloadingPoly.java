package oopspackage;

public class OverloadingPoly {

	public static void main(String[] args) {
		OverloadingPoly ob=new OverloadingPoly();
		ob.add();
		ob.add(10,20.05 );
		ob.add(10, 25);
		ob.add(10, 20, 30);

	}
	public void add()
	{                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println("add " +c);
	}
	
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println("addition "+c);
	}
	public void add(int a,double b)
	{
		double c=a+b;
		System.out.println("add "+c);
	}
	public void add(int a,int b,int c)
	{
		int d=a+b+c;
		System.out.println(d);
	}
	
	
}
