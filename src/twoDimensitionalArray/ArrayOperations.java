package twoDimensitionalArray;

import java.util.Scanner;

public class ArrayOperations {
	
	public static int[][] readArray()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the row size");
		int row=sc.nextInt();
		System.out.println("Enter the column size");
		int column=sc.nextInt();
		
		int[][] arr=new int[row][column];
		System.out.println("Enter the array elements");
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
		return arr;
	}
	
	public static void displayArray(int[][] arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}
