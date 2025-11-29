package methodpackage;

public class ShapeMethod {

	public static void main(String[] args) {
		
		ShapeMethod ob=new ShapeMethod();
		ob.sqaure();
		int a=ob.rectangle(15, 8);
		System.out.println("area of rectanle "+a);
		System.out.println("area of triangle "+ob.triangle());
		ob.circle(6);
		
	}
	
	public void sqaure()
	{
		int a=5;
		int b=a*a;
		System.out.println("area of sqaure ="+b);
	}
	
	public int rectangle(int l,int b)
	{
		int a=l*b;
		return a;
	}
	
	public double triangle()
	{
		double b=10.0,h=3.0;
		double a=0.5*b*h;
		return a;	
	}
	
	public void circle(double r)
	{
		double a=3.14*r*r;
		System.out.println("area of circle "+a);
	}

}
