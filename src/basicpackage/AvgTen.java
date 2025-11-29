package basicpackage;

import java.util.Scanner;

public class AvgTen {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int sum=0;
		System.out.println("enter the 10 number");
		for(int i=1;i<=10;i++)
		{
			
			int num=sc.nextInt();
			sum=sum+num;
			
		}
		
		int avg=sum/100;
		System.out.println("avg of 10 number "+avg);
	}

}
