package twoDimensitionalArray;

public class SumOfDiagonalElements {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		int sum=diagonalSum(arr);
		if(sum!=-1)
			System.out.println("The sum of diagonals is:"+sum);
		else
			System.out.println("Array cannot be null or empty");
	}
	
	public static int diagonalSum(int[][] arr)
	{
		if(arr==null || arr.length==0)
			throw new IllegalArgumentException("Array cannot be null or emtpy");
		int sum=0;
		int n=arr.length;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==null || arr[i].length!=n)
				throw new IllegalArgumentException("Array must be a square matrix");
			
			sum+=arr[i][i];
			
			if(i!=n-1-i)
				sum+=arr[i][n-1-i];
		}
		return sum;
	}
}
