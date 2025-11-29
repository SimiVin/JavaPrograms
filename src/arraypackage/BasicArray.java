package arraypackage;

import java.util.Scanner;

public class BasicArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array size");
		int arraysize=sc.nextInt();
		int [] arr=new int[arraysize];
		arr [0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		System.out.println(arr[3]);

	}

}
