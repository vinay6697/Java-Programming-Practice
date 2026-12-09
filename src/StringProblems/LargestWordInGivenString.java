package StringProblems;

import java.util.Scanner;

public class LargestWordInGivenString {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		largestWord(str);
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
		
		System.out.println(largestWord);
		
	}

}
