package oopspackage;

class Person{
	
	String name;
	int age=20;
	
}

class Student extends Person{
	int st_id;
	public void display_student()
	{
		
		System.out.println("stid"+st_id);
		System.out.println("name "+name);
		System.out.println("age " +age);
	}
}

public class StudentEgPoly {

	public static void main(String[] args) {
		
		Student ob=new Student();
		ob.st_id=1;
		ob.name="tinu";
		ob.age=22;
		ob.display_student();
		
	}

}
