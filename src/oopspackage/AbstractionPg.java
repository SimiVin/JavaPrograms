package oopspackage;

abstract class Car{
	public void carmethod()
	{
		System.out.println("car details");
	}
	abstract public void design();
	abstract public void colur();
}

class Bmw extends Car{

	@Override
	public void design() {
		System.out.println("bmw design good");
		
	}

	@Override
	public void colur() {
		System.out.println("bmw colur is blue");
		
	}
	
}

class Swift extends Car{

	@Override
	public void design() {
		System.out.println("swift design also good");
		
	}

	@Override
	public void colur() {
		System.out.println("swift colur white");
		
	}
	
}
public class AbstractionPg {

	public static void main(String[] args) {
		Bmw ob=new Bmw();
		ob.carmethod();
		ob.design();
		ob.colur();
		
		Swift obj=new Swift();
		obj.carmethod();
		obj.colur();
		obj.design();
		
	}

}
