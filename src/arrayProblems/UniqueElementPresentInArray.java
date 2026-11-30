package arrayProblems;

public class UniqueElementPresentInArray {
	public static void main(String[] args) {
		int[] ar=ArrayOperations.readArray();
		int unique=isUniqueElement(ar);
		System.out.println("unique element in array is: "+unique);
	}
	
	public static int isUniqueElement(int[] ar)
	{
		int unique=0;
		for(int n:ar)
		{
			unique^=n;
		}
		return unique;
	}
}
