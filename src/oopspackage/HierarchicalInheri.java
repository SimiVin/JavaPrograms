package oopspackage;

class Phones
{
	public void phoneMethod()
	{
		System.out.println("phone details");
	}
}

class Samsung extends Phones{
	public void samsungMethod()
	{
		System.out.println("samsung details");
	}
}

class Apple extends Phones{
	public void appleMethod()
	{
		System.out.println("apple details");
	}
}
public class HierarchicalInheri {

	public static void main(String[] args) {
		Apple ob=new Apple();
		ob.appleMethod();
		ob.phoneMethod();
		Samsung obj=new Samsung();
		obj.samsungMethod();
		obj.phoneMethod();

	}

}
