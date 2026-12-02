package numberPrograms;

import java.util.Scanner;

public class NoOfDigitsInBaseFormat {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		int b=10;
		
		int result=(int)(Math.log(n)/Math.log(b)+1);
		System.out.println(result);
		sc.close();
	}
}
