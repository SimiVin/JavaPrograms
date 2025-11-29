package arraypackage;

import java.util.Scanner;

public class StringMulti {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the no of col");
		int col=sc.nextInt();
		System.out.println("enter the no of row");
		int row=sc.nextInt();
		System.out.println("enter the details");
		String [][] arr=new String[row][col];
		for(int i=0;i<row;i++)
		{
			for (int j=0;j<col;j++)
			{
				arr[i][j]=sc.next();
			}
		}
		System.out.println("The form");
		for(int i=0;i<row;i++)
		{
			for (int j=0;j<col;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}
