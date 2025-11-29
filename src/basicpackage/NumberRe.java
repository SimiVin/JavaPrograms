package basicpackage;

import java.util.Scanner;

public class NumberRe {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println("enter numbers");
		int num=sc.nextInt();
		int temp=num;
		int rev=0;
		while(num>0)//157 15 1
		{
			int rem=num%10;//7 5 1
			rev=rev*10+rem;//0*10+7=17 17*10+5 
			num=num/10;//15 1
			
		}
		System.out.println("reverse number : " +rev);
		if(temp==rev)
		{
			System.out.println("it is paliendrom");
		}
		else
		{
			System.out.println("not paliendrom");
		}
		

	}

}






















