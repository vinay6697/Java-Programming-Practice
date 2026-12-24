package twoDimensitionalArray;

public class PrimeNumbersInArrays {
	public static void main(String[] args) {
		int[][] arr = ArrayOperations.readArray();
		primeNumbers(arr);
	}

	public static void primeNumbers(int[][] arr) {
		int primeCount = 0;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				if (isPrime(arr[i][j]))
					primeCount++;
			}
		}
		System.out.println("Count of prime numbers is:" + primeCount);
	}

	public static boolean isPrime(int n) {
		if(n<=1)
			return false;
		for (int i = 2; i <= n / i; i++) {
			if (n % i == 0)
				return false;
		}
		return true;
	}

}
