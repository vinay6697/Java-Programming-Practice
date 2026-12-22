package twoDimensitionalArray;

public class CountOfOddAndEvenNumbers {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		oddEvenCountWithBitwise(arr);
	}
	
	public static void countOddEven(int[][] arr)
	{
		int oddCount=0;
		int evenCount=0;
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				if(arr[i][j]%2==0)
					evenCount++;
				else
					oddCount++;
			}
		}
		System.out.println("Count of Even Numbers:"+evenCount);
		System.out.println("Count of Odd Numbers:"+oddCount);
	}
	public static void oddEvenCountWithBitwise(int[][] arr)
	{
		int oddCount=0;
		int evenCount=0;
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				if((arr[i][j]&1)==0)
					evenCount++;
				else
					oddCount++;
			}
		}
		System.out.println("Count of Even Numbers:"+evenCount);
		System.out.println("Count of Odd Numbers:"+oddCount);
	}

}
