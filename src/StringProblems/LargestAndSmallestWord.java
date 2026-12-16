package StringProblems;

import java.util.Scanner;

public class LargestAndSmallestWord {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		largestAndSmallest(str);
		sc.close();
	}
	
	public static void largestAndSmallest(String str)
	{
		String[] s=str.split("\s+");
		
		String large="";
		String small=s[0];
		
		for(int i=0;i<s.length;i++)
		{
			if(s[i].length()>large.length())
				large=s[i];
			
			if(s[i].length()<small.length())
				small=s[i];
		}
		System.out.println("Largest word is: "+large);
		System.out.println("Smallest word is: "+small);
	}
}
