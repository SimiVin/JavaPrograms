package basicpackage;

import java.util.Scanner;

public class ScannerAdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter 2 numbers : ");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		int sum=a+b;
		System.out.println("sum of enter numbers = " +sum);
	}

}
