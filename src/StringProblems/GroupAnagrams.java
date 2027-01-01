package StringProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class GroupAnagrams {
	public static void main(String[] args) {
		String[] str= {"eat","tea","tan","ate","nat","bat"};
		List<List<String>> group=anagrams(str);
			System.out.println(group);
	}
	
	public static List<List<String>> anagrams(String[] str)
	{
		if(str==null || str.length==0)
			throw new IllegalArgumentException("Array cannot be empty or null");
		HashMap<String,List<String>> hm=new HashMap<>();
		
		for(String s:str)
		{
			char[] ch=s.toCharArray();
			Arrays.sort(ch);
			
			String word=new String(ch);
			
			hm.putIfAbsent(word, new ArrayList<String>());
			hm.get(word).add(s);
		}
		return new ArrayList<>(hm.values());
	}
}
