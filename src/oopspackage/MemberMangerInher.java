package oopspackage;

class Member
{
	String name;
	int age;
	int phono;
	String add;
	int sal;
	public void printDetails()
	{
		System.out.println("name "+name);
		System.out.println("age "+age);
		System.out.println("phone "+phono);
		System.out.println("address "+add);
		System.out.println("salary "+sal);
		
	}
}

class Manger extends Member{
	String speci;
	
}
class Employe extends Member{
	String dept;
	
}

public class MemberMangerInher {

	public static void main(String[] args) {
		Employe ob=new Employe();
		System.out.println("employee details");
		ob.name="Arya";
		ob.age=24;
		ob.phono=78458596;
		ob.sal=18000;
		ob.dept="HR";
		ob.printDetails();
		System.out.println("spaci "+ob.dept);
		
		System.out.println("manager details");
		Manger obj=new Manger();
		obj.name="Roy";
		obj.age=34;
		obj.phono=9874596;
		obj.sal=28000;
		obj.speci="MBA";
		obj.printDetails();
		System.out.println("spaci "+obj.speci);
		
	}

}
