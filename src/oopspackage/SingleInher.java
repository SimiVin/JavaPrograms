package oopspackage;

class Parent
{
	int a;
	public  void parentMethod()
	{
		System.out.println("parent details");
	}
}

class Child extends Parent
{
	int b;
	public void childclass()
	{
		System.out.println("child details");
	}
}

public class SingleInher {

	public static void main(String[] args) {
		Child ob=new Child();
		ob.parentMethod();
		ob.childclass();

	}

}


