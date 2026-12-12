package StringProblems;

import java.util.Scanner;

public class PalindromeString {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		boolean result=isPalindrome(str);
		if(result)
			System.out.println("It is a Palindrome String");
		else
			System.out.println("It it not a Palindrome String");
		sc.close();
	}
	
	public static boolean isPalindrome(String str)
	{
		char[] ch=str.toCharArray();
		int start=0;
		int end=ch.length-1;
		
		while(start<end)
		{
			if(ch[start]!=ch[end])
				return false;
			
			start++;
			end--;
		}
		return true;
	}

}
