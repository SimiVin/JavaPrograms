package basicpackage;

import java.util.Scanner;

public class SumEO {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array size ");
		int arraysize=sc.nextInt();
		int [] arr=new int[arraysize];
		int osum=0,esum=0;
		System.out.println("enter the values ");
		for(int i=0;i<arraysize;i++)
		{
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arraysize;i++)
		{
			System.out.println(arr[i]);
		
			if(arr[i]%2==0)
			{
				osum=osum+arr[i];
				
			}
			else
			{
				esum=esum+arr[i];
				
			}
		}
			System.out.println("even number sum "+esum);
			System.out.println("odd number sum "+osum);
		}
		

	}


