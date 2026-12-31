package twoDimensitionalArray;

public class RightRotateArrayBy90Right {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		System.out.println("-----Before-----");
		ArrayOperations.displayArray(arr);
		rightRotateArray(arr);
	}
	
	
	/*here we are making use of the existing two programming 
	 * Transpose of a matrix class 
	 * Reversing elements in each column class
	*/
	public static void rightRotateArray(int[][] arr)
	{
		if(arr==null || arr.length==0 || arr[0]==null || arr[0].length==0)
			throw new IllegalArgumentException("array cannot be null or empty");
		ReverseElementsInEachColumn.columnReverse(arr);
		int[][] brr=TransposeOfAMatrix.isTranspose(arr);
		
		System.out.println("-----After-----");
		ArrayOperations.displayArray(brr);
	}
}
