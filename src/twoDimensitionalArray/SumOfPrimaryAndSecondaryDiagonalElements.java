package twoDimensitionalArray;

public class SumOfPrimaryAndSecondaryDiagonalElements {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		printDiagonalSum(arr);
	}
	
	public static void printDiagonalSum(int[][] arr)
	{
		if(arr==null || arr.length==0)
			throw new IllegalArgumentException("Array cannot be null or empty");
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
