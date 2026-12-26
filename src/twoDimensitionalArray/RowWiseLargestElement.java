package twoDimensitionalArray;

public class RowWiseLargestElement {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		rowWiseLargest(arr);
	}
	
	public static void rowWiseLargest(int[][] arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			int largest=arr[i][0];
			for(int j=0;j<arr[i].length;j++)
			{
				if(arr[i][j]>largest)
					largest=arr[i][j];
			}
			System.out.println(i+" row largest number is: "+largest);
		}
	}
}
