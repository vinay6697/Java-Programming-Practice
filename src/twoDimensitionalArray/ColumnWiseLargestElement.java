package twoDimensitionalArray;

public class ColumnWiseLargestElement {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		columnWiseLargest(arr);
	}
	
	public static void columnWiseLargest(int[][] arr)
	{
		
		for(int i=0;i<arr[0].length;i++)
		{
			int largest=arr[0][i];
			for(int j=0;j<arr.length;j++)
			{
				if(arr[j][i]>largest)
					largest=arr[j][i];
			}
			System.out.println(i+" largest element is:"+largest);
//			largest=arr[0][0];
		}
	}
}
