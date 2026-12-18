package twoDimensitionalArray;

public class SmallestElement {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		int small=arr[0][0];
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				if(arr[i][j]<small)
					small=arr[i][j];
			}
		}
		System.out.println("Smallest element is: "+small);
	}
}
