package twoDimensitionalArray;

public class SpiralMatrixAnitClockWise {
	public static void main(String[] args) {
		int[][] arr = ArrayOperations.readArray();
		spiralOrderInAntiClockWise(arr);
	}
	
	/**
	 * 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25 26
	 **/
	public static void spiralOrderInAntiClockWise(int[][] arr)
	{
		if(arr==null || arr.length==0 || arr[0]==null || arr[0].length==0)
			throw new IllegalArgumentException("Array cannot be empty or null");
		int top = 0;
		int bottom = arr.length - 1;
		int left = 0;
		int right = arr[0].length - 1;

		while (left <= right && top <= bottom) {
			for (int i = right; i >= left; i--) 
				System.out.print(arr[top][i] + " ");
			top++;
			
			for (int i = top; i <= bottom; i++) 
				System.out.print(arr[i][left] + " ");
			left++;
			
			if(top<=bottom)
			{
				for (int i = left; i <= right; i++) 
					System.out.print(arr[bottom][i] + " ");
				bottom--;
			}
			
			if(left<=right)
			{
				for (int i = bottom; i >= top; i--) 
					System.out.print(arr[i][right] + " ");
				right--;
			}
		}
	}
}
