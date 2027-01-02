package arrayProblems;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FirstAndLastOccurenceOfElement {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr=ArrayOperations.readArray();//[1 3 5 5 5 5 67 123 125]
		System.out.println("Enter the index");
		int index=sc.nextInt();//5
		List<Integer> list=find(arr,index);
		System.out.println(list);
		sc.close();
	}
	
	static ArrayList<Integer> find(int arr[], int x) {
        // code here
       ArrayList<Integer> list = new ArrayList<Integer>();

			for(int i=0;i<arr.length;i++)
			{
				if(arr[i]==x)
					list.add(i);
			}

			if (list.isEmpty()) {
				ArrayList<Integer> ll = new ArrayList<Integer>();
				ll.add(-1);
				ll.add(-1);
				return ll;
			} else {
				ArrayList<Integer> ll=new ArrayList<>();
				ll.add(list.get(0));
				ll.add(list.get(list.size()-1));
				return ll;
			}
    }
}
