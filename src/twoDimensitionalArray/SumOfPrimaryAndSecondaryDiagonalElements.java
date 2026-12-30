package twoDimensitionalArray;

public class SumOfPrimaryAndSecondaryDiagonalElements {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		isDiagonalSum(arr);
	}
	
	public static void isDiagonalSum(int[][] arr)
	{
		if(arr==null || arr.length==0)
			throw new IllegalArgumentException("array cannot be null or empty");
		int primarySum=0;
		int secondarySum=0;
		int n=arr.length;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==null || arr[i].length!=n)
				throw new IllegalArgumentException("Array must be a square matrix");
			primarySum+=arr[i][i];
			secondarySum+=arr[i][n-1-i];
		}
		
		System.out.println("Primary diagonal sum:"+primarySum);
		System.out.println("Secondary diagonal Sum: "+secondarySum);
	}
}
