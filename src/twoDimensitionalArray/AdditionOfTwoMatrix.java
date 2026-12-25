package twoDimensitionalArray;

public class AdditionOfTwoMatrix {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		int[][] brr=ArrayOperations.readArray();
		
		int[][] result=addMatrices(arr,brr);
		if(result!=null)
			ArrayOperations.displayArray(result);
	}
	
	public static int[][] addMatrices(int[][] arr,int[][] brr)
	{
		if(arr==null || brr==null)
		{
			System.out.println("Arrays cannot be null");
			return null;
		}
		if(arr.length!=brr.length || arr[0].length !=brr[0].length)
		{
			System.out.println("Both matrices must have the same number of rows and columns.");
			return null;
		}
		else
		{
			int[][] crr=new int[arr.length][arr[0].length];
			
			for(int i=0;i<arr.length;i++)
			{
				for(int j=0;j<arr[i].length;j++)
				{
					crr[i][j]=arr[i][j]+brr[i][j];
				}
			}
			return crr;
		}
	}
}
