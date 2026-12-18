package twoDimensitionalArray;

public class LargestElement {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		int large=0;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				if(arr[i][j]>large)
					large=arr[i][j];
			}
		}
		System.out.println("Largest element is: "+large);
	}

}
