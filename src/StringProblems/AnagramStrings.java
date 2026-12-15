package StringProblems;

import java.util.Scanner;

public class AnagramStrings {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the First String");
		String s1=sc.nextLine();
		System.out.println("Enter the second String");
		String s2=sc.nextLine();
		boolean result=isAnagram(s1,s2);
		if(result)
			System.out.println("Strings are anagram");
		else
			System.out.println("String are not anagram");
		sc.close();
	}
	
	public static boolean isAnagram(String s1,String s2)
	{
		int[] count1=isFrequency(s1);
		int[] count2=isFrequency(s2);
		
		for(int i=0;i<count1.length;i++)
		{
			if(count1[i]!=count2[i])
				return false;
		}
		return true;
	}
	
	public static int[] isFrequency(String str)
	{
		int[] count=new int[128];
		char[] ch=str.toCharArray();
		
		for(int i=0;i<ch.length;i++)
		{
			count[ch[i]]++;
		}
		
		return count;
	}
}





