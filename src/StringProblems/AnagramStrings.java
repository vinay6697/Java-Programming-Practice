package StringProblems;

import java.util.HashMap;
import java.util.Map.Entry;

public class AnagramStrings {
	public static void main(String[] args) {
		
		System.out.println(isAnagram());
	}
	
	public static boolean isAnagram()
	{
		String s1="a";
		String s2="ab";
		
		HashMap<Character ,Integer> hm=new HashMap<>();
		
		for(char ch:s1.toCharArray())
		{
			hm.put(ch, hm.getOrDefault(ch, 0)+1);
		}
		
		for(char ch:s2.toCharArray())
		{
			hm.put(ch, hm.getOrDefault(ch, 0)-1);
		}
		
		for(Entry<Character, Integer> ch:hm.entrySet())
		{
			if(ch.getValue()>0)
				return false;
		}
		return true;
	}
}





