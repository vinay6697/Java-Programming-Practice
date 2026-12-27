package StringProblems;

import java.util.Scanner;

public class PangramString {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		boolean result=pangramStringOrNot(str);
		if(result)
			System.out.println("It is a pangram String");
		else
			System.out.println("It is not a pangram String");
		sc.close();
	}
	
	public static boolean isPangram(String str)
	{
		int[] arr=new int[26];
		char[] ch=str.toLowerCase().toCharArray();
		
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]>='a' && ch[i]<='z')
			{
				arr[ch[i]-'a']++;
			}
		}
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==0)
				return false;
		}
		return true;
	}
	
	public static boolean pangramStringOrNot(String sentence)
	{
		for (char ch = 'a'; ch <= 'z'; ch++) {
            if (sentence.indexOf(ch) == -1) {
                return false;
            }
        }
        return true;
	}
}
