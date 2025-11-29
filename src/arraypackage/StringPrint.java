package arraypackage;

import java.util.Scanner;

public class StringPrint {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array size ");
		int arraysize=sc.nextInt();
		String [] arr=new String[arraysize];
		System.out.println("enter the name in array");
		for(int i=0;i<arraysize;i++)
		{
			arr[i]=sc.next();
		}
		System.out.println("name in string");
		for (String temp:arr)// for each loop
		{
			System.out.println(temp);
		}
	}

}
