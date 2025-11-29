package arraypackage;

import java.util.Scanner;

public class MultiArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the no of col");
		int col=sc.nextInt();
		System.out.println("enter the no of row");
		int row=sc.nextInt();
		int [][] arr=new int[row][col];
		System.out.println("enter the values");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
		System.out.println("the metrix is ");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.print(arr[i][j]+" " );
			}
			System.out.println();
		}

	}

}
