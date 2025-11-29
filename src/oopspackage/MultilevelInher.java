package oopspackage;

class Animal
{
	public void animalMethod()
	{
		System.out.println("Animal details");
	}
}

class Cat extends Animal{
	public void catMethod()
	{
		System.out.println("cat details");
	}
}
class Dog extends Cat{
	public void dogMethod()
	{
		System.out.println("dog details");
	}
}

public class MultilevelInher {

	public static void main(String[] args) {
		
		Dog ob=new Dog();
		ob.animalMethod();
		ob.catMethod();
		ob.dogMethod();
	}

}
