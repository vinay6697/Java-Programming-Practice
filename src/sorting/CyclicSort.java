package sorting;

import arrayProblems.ArrayOperations;

public class CyclicSort {
	public static void main(String[] args) {
		int[] ar=ArrayOperations.readArray();
		isCyclicSort(ar);
//		ArrayOperations.display(ar);
	}
	
	/*
	 * This algoritham works only if the elements are in specified range 
	 * like 1 to n 
	 */
	public static void isCyclicSort(int[] ar)
	{
		int i=0;
		while(i<ar.length)
		{
			int correct=ar[i]-1;
			if(ar[i]!=ar[correct])
				swap(ar,i,correct);
			else
				i++;
		}
		
		ArrayOperations.display(ar);
		
		int ele=0;
		
		 for(int index=0;index<ar.length;index++)
	        {
	            if(ar[index]!=(index+1))
	            {
	                ele=ar[index];
	            }
	        }
		 System.out.println(ele);
	}
	
	public static void swap(int[] ar,int start,int end)
	{
		int temp=ar[start];
		ar[start]=ar[end];
		ar[end]=temp;
	}

}
