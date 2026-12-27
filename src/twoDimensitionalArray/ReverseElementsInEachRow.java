package twoDimensitionalArray;

public class ReverseElementsInEachRow {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		System.out.println("-----Before-----");
		ArrayOperations.displayArray(arr);
		rowWiseReverse(arr);
		System.out.println("-----After-----");
		ArrayOperations.displayArray(arr);
	}
	
	public static void rowWiseReverse(int[][] arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			reverseArray(arr[i]);
		}
	}
	
	public static void reverseArray(int[] ar)
	{
		int start=0;
		int end=ar.length-1;
		while(start<end)
		{
			int temp=ar[start];
			ar[start]=ar[end];
			ar[end]=temp;
			
			start++;
			end--;
		}
	}
}
