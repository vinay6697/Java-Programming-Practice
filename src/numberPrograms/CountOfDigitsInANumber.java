package numberPrograms;

import java.util.Scanner;

public class CountOfDigitsInANumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		int result=isCount(n);
		System.out.println("Count of Digits is:"+result);
		sc.close();
	}
	
	public static int isCount(int n)
	{
		int count=0;
		while(n>0)
		{
			count++;
			n=n/10;
		}
		return count;
	}
}
