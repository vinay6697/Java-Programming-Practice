package StringProblems;

import java.util.Scanner;

public class PalindromeWords {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		isPalindromeWords(str);
		sc.close();
	}
	
	public static void isPalindromeWords(String str)
	{
		String[] s=str.split("\\s+");
		for(int i=0;i<s.length;i++)
		{
			if(isReverse(s[i]))
				System.out.println(s[i]);
		}
	}
	
	public static boolean isReverse(String s)
	{
		char[] ch=s.toCharArray();
		int i=0;
		int j=ch.length-1;
		while(i<j)
		{
			if(ch[i]!=ch[j])
				return false;
			i++;
			j--;
		}
		return true;
	}
}
