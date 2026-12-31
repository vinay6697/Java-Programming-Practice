package twoDimensitionalArray;

public class ScalarMatrix {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		boolean result=isScalar(arr);
		if(result)
			System.out.println("It is a scalar matrix");
		else 
			System.out.println("It is not a scalar matrix");
	}
	
	public static boolean isScalar(int[][] arr)
	{
		if(arr==null || arr.length==0 || arr[0]==null || arr[0].length==0)
			throw new IllegalArgumentException("Array cannot be empty or null");
		
		if(arr.length != arr[0].length)
	        return false;
		
		int diagonal=arr[0][0];
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i] == null || arr[i].length != arr.length)
	            return false;
			
			for(int j=0;j<arr[i].length;j++)
			{
				if(i==j && arr[i][j]!=diagonal)
						return false;
				else if(i!=j && arr[i][j]!=0)
						return false;
			}
		}
		return true;
	}
}
