package twoDimensitionalArray;

public class SumOfArray {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		int sum=0;
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				sum+=arr[i][j];
			}
		}
		System.out.println("sum of array elements is: "+sum);
	}
}
