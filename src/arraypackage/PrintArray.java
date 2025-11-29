package arraypackage;

import java.util.Scanner;

public class PrintArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array size ");
		int arrsize=sc.nextInt();
		int [] arr=new int[arrsize];
		System.out.println("enter the array values");
		for(int i=0;i<arrsize;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("values in array ");
		for(int i=0;i<arrsize;i++)
		{
			
			System.out.println( +arr[i]);
		}

	}

}
