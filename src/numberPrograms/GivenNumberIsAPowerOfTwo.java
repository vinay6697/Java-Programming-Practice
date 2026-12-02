package numberPrograms;

import java.util.Scanner;

public class GivenNumberIsAPowerOfTwo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		isPowerOfTwo(num);
		sc.close();
	}
	
	public static void isPowerOfTwo(int n)
	{
		if(n==0)
			System.out.println(n+" is not a power of "+2);
		else
		{
			boolean result=(n & (n-1))==0;
			if(result)
				System.out.println(n+" is a power of "+2);
			else
				System.out.println(n+" is not a power of "+2);
		}
	}
}
