package basicpackage;

import java.util.Scanner;

public class Amstong {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the number ");
		int n=sc.nextInt();
		int sum=0;
		int temp=n;
		while(n>0)//157 15 1
		{
			int r=n%10;//157%10=7 15%10=5
			sum=sum+(r*r*r);//0+7*7*7=27 17+5*5*5  
			n=n/10;//157/7=15 
		}
		if (temp==sum)
		{
			System.out.println("number is amstong");
		}
		else
		{
			System.out.println("not amstong");
		}

	}

}
