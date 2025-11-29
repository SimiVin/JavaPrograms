package oopspackage;

class Monkey
{
	public void jumb()
	{
		System.out.println("jumb");
	}
	public void eat()
	{
		System.out.println("eat");
	}
}

class Human extends Monkey implements basicanimal
{
	public void speak()
	{
		System.out.println("speak");
	}

	@Override
	public void sleep() {
		
		System.out.println("sleep");
	}
}
interface basicanimal{
	public void eat();
	public void sleep();
	
	
}

public class PgInterface01 {

	public static void main(String[] args) {
		Human ob=new Human();
		ob.eat();
		ob.jumb();
		ob.sleep();
		ob.speak();
		Values ob2=new Values();
		ob2.lastname="hrllo";

	}

}
