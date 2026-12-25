package twoDimensitionalArray;

public class MultiplicationOfTwoMatrices {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		int[][] brr=ArrayOperations.readArray();
		multiplyMatrices(arr,brr);
	}
	
	public static void multiplyMatrices(int[][] arr,int[][] brr)
	{
		if(arr.length!=brr[0].length)
		{
			System.out.println("first array row lengtha and 2nd array column length should be same");
//			return null;
		}
		else
		{
			int[][] crr=new int[arr.length][brr[0].length];
			
			for(int i=0;i<arr.length;i++)
			{
				for(int j=0;j<brr[0].length;j++)
				{
					int sum=0;
					for(int k=0;k<brr.length;k++)
					{
						sum=sum+(arr[i][k]*brr[k][j]);
					}
					crr[i][j]=sum;
				}
			}
			ArrayOperations.displayArray(crr);
		}
	}

}
