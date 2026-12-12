package StringProblems;

import java.util.Scanner;

public class RemoveAllOccurencesOfCharacterFromString {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		System.out.println("Enter the character to remove");
		char ch=sc.nextLine().charAt(0);
		isRemoveCharacter(str,ch);
		sc.close();
	}
	
	public static void isRemoveCharacter(String str,char ch)
	{
		String s="";
		char[] c=str.toCharArray();
		for(int i=0;i<c.length;i++)
		{
			if(c[i]==ch)
				continue;
			else
				s=s+c[i];
		}
		System.out.println("after removing character: "+s);
	}
}
