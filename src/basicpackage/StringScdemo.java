package basicpackage;

import java.util.Scanner;

public class StringScdemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first name ");
		String first=sc.next();
		System.out.println("Enter second name ");
		String last=sc.next();
		String full=first+" "+last;
		System.out.println("full name is " +full);
		
		System.out.println("enter name");
		char name=sc.next().charAt(0);
		System.out.println("firstletter " +name);
	

	}

}
