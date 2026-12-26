package twoDimensitionalArray;

public class ColumnWiseLargestElement {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		columnWiseLargest(arr);
	}
	
	public static void columnWiseLargest(int[][] arr)
	{
		int sum=0;
		for(int i=0;i<arr[0].length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				if(arr[j][i]>sum)
					sum=arr[j][i];
			}
			System.out.println(i+" wise largest element is:"+sum);
		}
	}
}
