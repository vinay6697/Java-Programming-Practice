package twoDimensitionalArray;

public class IdentityMatrix {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		boolean result=isIdentity(arr);
		if(result)
			System.out.println("It is an Identity Matrix");
		else
			System.out.println("It is not an Identity Matrix");
	}
	
	public static boolean isIdentity(int[][] arr)
	{
		if(arr==null || arr.length==0 || arr[0]==null || arr[0].length==0)
			throw new IllegalArgumentException("Array cannot be empty or null");
		
		if(arr.length != arr[0].length)
	        return false;
		
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i] == null || arr[i].length != arr.length)
	            return false;
			
			for(int j=0;j<arr[i].length;j++)
			{
				if(i==j && arr[i][j]!=1)
						return false;
				else if(i!=j && arr[i][j]!=0)
						return false;
			}
		}
		return true;
	}

}
