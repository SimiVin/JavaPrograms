package basicpackage;

public class Decision {

	public static void main(String[] args) {
		Decision obj=new Decision();
		//obj.conditions();
		//obj.positive();
		//obj.grater();
		obj.weight();
	}
	public void grater() 
	{
		int a=30;
		int b=10;
		if(a>b)
		{
			System.out.println("a is greater");
			
		}
		else
		{
			System.out.println("b is greater");
		}
	}
		
	public void positive() 
	{	
		int a1=-41;
		if(a1>0)
		{
			System.out.println("number is positive");
			
		}
		else
		{
			System.out.println("number is negative");
		}
		
	}

	public void conditions()
	{
		int c1=15;
		int c2=10;
		int c3=35;
		if(c1>c2 && c1>c3)
		{
			System.out.println("c1 is greater");
		}
		else if(c2>c3 && c2>c1)
		{
			System.out.println("c2 greater");
		}
		else
		{
			System.out.println("c3 greater");
		}
	}
	public void weight()
	{
		int age=20;
		int weight=55;
		if(age >=18)
		{
			if(weight>=50)
			{
				System.out.println("weight is proper for blood donation");
			}
			else
			{
				System.out.println("not proper weight ");
					
				}
			}
		else
		{
			System.out.println("not eligable");
		}
	}
}
