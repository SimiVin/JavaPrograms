package oopspackage;

interface  Bike{
	public void design();
	public void color();
	interface pats extends Bike{
		
	}
   
}

class Bullet implements Bike{

	@Override
	public void design() {
		System.out.println("design good");
		
	}

	@Override
	public void color() {
		System.out.println("colour black");
		
	}
	
}

public class InterfacePg {

	public static void main(String[] args) {
		
		Bike ob=new Bullet();
		ob.design();
		ob.color();
	}

}
