package numberPrograms;

import java.util.Scanner;

public class CountOfDigitsInANumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
//		int result=isCount(n);
		int result=countDigits(n);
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
	
	public static int countDigits(int n)
	{
		int b=10;
		
		int result=(int)(Math.log(n)/Math.log(b)+1);
		return result;
	}
}
