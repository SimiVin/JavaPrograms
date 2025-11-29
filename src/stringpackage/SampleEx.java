package stringpackage;

import java.util.Scanner;

public class SampleEx {
	
	int id;
	String name;
	
	public SampleEx(int id,String name)
	{
		this.id=id;
		this.name=name;
	}
	
	public void display()
	{
		System.out.println("id "+id);
		System.out.println("name "+name);
	}
	
	public static void main(String[] args)
	{
		SampleEx ob=new SampleEx(1,"simi");
		ob.display();
		
		SampleEx ob1=new SampleEx(2,"vimi");
		ob1.display();
	}
	

}
