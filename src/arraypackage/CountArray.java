package arraypackage;

import java.util.Scanner;

public class CountArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array size ");
		int arraysize=sc.nextInt();
		int [] arr=new int[arraysize];
		int pcount=0;
		int ncount=0;
		int zero=0;
		System.out.println("enter the values in array");
		for(int i=0;i<arraysize;i++)
		{
			arr[i]=sc.nextInt();
		
		if(arr[i]>0)
		{
			pcount++;
			
		}
		else if(arr[i]<0)
		{
			ncount++;
		}
		else
		{
			zero++;
		}
	
	}
		System.out.println("positive"+pcount);
		System.out.println("negative"+ncount);
		System.out.println("zero"+zero);

}
}
