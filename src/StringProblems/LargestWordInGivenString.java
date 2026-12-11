package StringProblems;

import java.util.Scanner;

public class LargestWordInGivenString {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		largestWord2(str);
		sc.close();
	}
	
	public static void largestWord(String str)
	{
		char[] ch=str.toCharArray();
		int last=ch.length-1;
		int i=ch.length-1;
		String largestWord="";
		while(i>=0)
		{
			String s="";
			last=i;
			
			while(i>=0 && ch[i]!=' ')
			{
				i--;
			}
			
			int first=i+1;
			
			while(first<=last)
			{
				s=s+ch[first];
				first++;
			}
			if(s.length()>largestWord.length())
				largestWord=s;
			i--;
		}
		
		System.out.println("largest word is: "+largestWord);
		
	}
	
	//using split method
	public static void largestWord2(String s)
	{
		String[] str=s.split("\s+");
		String large=str[0];
		for(int i=0;i<str.length;i++)
		{
			if(str[i].length()>large.length())
				large=str[i];
		}
		System.out.println("Largest word is: "+large);

	}

}
