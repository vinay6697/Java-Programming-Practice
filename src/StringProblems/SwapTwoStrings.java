package StringProblems;

import java.util.Scanner;

public class SwapTwoStrings {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the first String");
		String s1=sc.nextLine();
		System.out.println("Enter the second String");
		String s2=sc.nextLine();
		swapStrings(s1,s2);
		sc.close();
	}
	
	public static void swapStrings(String s1,String s2)
	{
		System.out.println("----Before-----");
		System.out.println("s1 value is:"+s1);
		System.out.println("s2 value is:"+s2);
		
		s1=s1+s2;
		s2=s1.substring(0,s1.length()-s2.length());
		s1=s1.substring(s1.length()-s2.length());
		
		System.out.println("----After-----");
		System.out.println("s1 value is:"+s1);
		System.out.println("s2 value is:"+s2);
	}

}
