package stringpackage;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string");
		String name=sc.next();
		String rev="";
		/*for(int i=name.length;i>=0;i--)
		 * {
		 *rev=rev+s.charAt(i);
		 }*/
		
		for( int i=0;i<name.length();i++)
		{
			char ch=name.charAt(i);
			rev=ch+rev;
		}
		System.out.println("the rev string "+rev);
	}

}
