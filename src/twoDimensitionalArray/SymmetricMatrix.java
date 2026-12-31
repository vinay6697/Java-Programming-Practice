package twoDimensitionalArray;

public class SymmetricMatrix {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		boolean result=isSymmetric(arr);
		if(result)
			System.out.println("It is a Symmetric Matrix");
		else
			System.out.println("It is not a Symmetric Matrix");
	}
	
	public static boolean isSymmetric(int[][] arr)
	{
		if(arr==null || arr.length==0 || arr[0]==null || arr[0].length==0)
			throw new IllegalArgumentException("Array cannot be empty or null");
		
		if(arr.length != arr[0].length)
	        return false;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i] == null || arr[i].length != arr.length)
	            return false;
			for(int j=0;j<i;j++)
			{
				if(arr[i][j]!=arr[j][i])
					return false;
			}
		}
		return true;
	}
}
