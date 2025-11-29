package basicpackage;

import java.util.Scanner;

public class Fivemul {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number for print multiplication table");
		int n=sc.nextInt();
		for(int i=1;i<=10;i++)
		{
			System.out.println(i+"*"+n +"="+i*n);
		}

	}

}
