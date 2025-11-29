package basicpackage;

import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int count=0;
		if (num==2)
		{
			System.out.println("The number is prime");
		}
		else
		{
			for(int i=1;i<=num;i++)
			{
				if(num%i==0)
				{
					count++;
				}
				
			}
			
		
		if(count==2)
		{
			System.out.println("its prime number");
		}
		else
		{
			System.out.println("its not prime number");
		}
	}

}
}
