package oopspackage;

class Shape{
	public void area()
	{
		System.out.println("different shapes");
	}
}
class Reactangle extends Shape{
	@Override
	public void area()
	{
	
		//System.out.println("the shape of reactangle");
		super.area();
		int b=10;
		int l=20;
		int area=l*b;
		System.out.println("area of reactangle"+area);
	}
}
class Circle extends Reactangle{
	@Override
	public void area()
	{
		int r=5;
		//System.out.println("shape of circle");
		super.area();
		double c=3.14*r*r;
		System.out.println("area "+c);
	}
}
public class ShapesProg {

	public static void main(String[] args) {
		Circle ob=new Circle();
		ob.area();
		
		Reactangle ob1=new Reactangle();
		ob1.area();
		

	}

}
