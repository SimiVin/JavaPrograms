package basicpackage;

import java.util.Scanner;

public class Fibno {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the limit ");
		int limit=sc.nextInt();
		int p=0;
		int q=1;
		for(int i=0;i<=limit;i++)
		{
			int r=p+q;
			System.out.println(p);
			p=q;
			q=r;
		}
		

	}

}
			
