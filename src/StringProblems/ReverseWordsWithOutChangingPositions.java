package StringProblems;

import java.util.Scanner;

public class ReverseWordsWithOutChangingPositions {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String str = sc.nextLine();
		isReverseWords(str);
		sc.close();
	}

	public static void isReverseWords(String str) {
		char[] ch = str.toCharArray();
		String s = "";
		int f = 0;
		int l = 0;

		for (int i = 0; i < ch.length; i++) {
			if ((i == 0 && ch[i] != ' ') || (ch[i - 1] == ' ' && ch[i] != ' ')) {
				f = i;
			} else if (i == ch.length - 1 && ch[i] != ' ' || (ch[i] != ' ') && ch[i + 1] == ' ') {
				l = i;

				for (int j = l; j >= f; j--) {
					s = s + ch[j];
				}
				if (i < ch.length - 1)
					s = s + ' ';
			}
		}
		System.out.println(s);
	}

}
