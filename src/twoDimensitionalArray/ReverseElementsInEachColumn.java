package twoDimensitionalArray;

public class ReverseElementsInEachColumn {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		System.out.println("-----Before-----");
		ArrayOperations.displayArray(arr);
//		columnWiseReverse(arr);
		columnReverse(arr);
		System.out.println("-----After-----");
		ArrayOperations.displayArray(arr);
	}
	
	public static void columnWiseReverse(int[][] arr)
	{
		int k=arr.length-1;
		for(int i=0;i<arr.length/2;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				int temp=arr[i][j];
				arr[i][j]=arr[k][j];
				arr[k][j]=temp;
			}
			k--;
		}
	}
	//using two pointers reduced the time complexity to O(M)
	public static void columnReverse(int[][] arr)
	{
		int start=0;
		int end=arr.length-1;
		
		while(start<end)
		{
			int[] temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			
			start++;
			end--;
		}
	}
}
