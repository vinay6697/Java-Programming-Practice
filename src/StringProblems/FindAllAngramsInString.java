package StringProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class FindAllAngramsInString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first String");
		String s1 = sc.nextLine();//"cbaebabacd", 
		System.out.println("Enter the second String");
		String s2 = sc.nextLine();//abc

		List<Integer> list=findAnagrams(s1, s2);
		System.out.println(list);
		sc.close();

	}
	
	public static List<Integer> findAnagrams(String s, String p) {
		List<Integer> list = new ArrayList<>();

		HashSet<String> hm = new HashSet<String>();
		char[] c = p.toCharArray();
		Arrays.sort(c);
		hm.add(new String(c));
		int n = p.length();

		for (int i = 0; i < s.length() - n + 1; i++) {
			String str = s.substring(i, i + n);
			char[] ch = str.toCharArray();

			Arrays.sort(ch);
			String sp = new String(ch);
			if (hm.contains(sp)) {
				list.add(i);
			}
		}
		return list;
	}
}
