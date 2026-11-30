1. Find the Factorial of Numbers in an Array

Question: Write a Java program to find the factorial of each number in a given array.

Explanation: Calculate the factorial of every array element. The factorial of a number is the product of all positive integers up to that number. The factorial of  0 is 1.

Example Input:

[3, 5, 0, 1]


Expected Output:

3  -> 6
5  -> 120
0  -> 1
1  -> 1


Test Cases:

| Input   | Expected Output |
|-----------|---------------|
| [2, 3, 4] | [2, 6, 24] 	|
| [0, 1]    | [1, 1] 		|
| [5]       | [120] 		|
| [] 	    | []			|
| [-2]      | Invalid input |
----------------------------------------------------------------------------------------------

2. Find the Sum of Elements in an Array

Question:
Write a Java program to find the sum of all elements in a given array.

Explanation:
Add all the elements of the array and display their total sum.

Example Input:
[10, 20, 30, 40]

Expected Output:
Sum of array elements: 100

Test Cases:

1. Input: [1, 2, 3]
   Expected Output: 6

2. Input: [10, 20, 30]
   Expected Output: 60

3. Input: [5]
   Expected Output: 5

4. Input: [-1, 2, -3]
   Expected Output: -2

5. Input: []
   Expected Output: 0
----------------------------------------------------------------------------------------------
3. Find the Product of Elements in an Array

Question:
Write a Java program to find the product of all elements in a given array.

Explanation:
Multiply all the elements of the array and display the final product.

Example Input:
[2, 3, 4, 5]

Expected Output:
Product of array elements: 120

Test Cases:

1. Input: [2, 3, 4]
   Expected Output: 24

2. Input: [5]
   Expected Output: 5

3. Input: [1, 2, 3]
   Expected Output: 6

4. Input: [2, 0, 5]
   Expected Output: 0

5. Input: [-2, 3, 4]
   Expected Output: -24

6. Input: []
   Expected Output: 1 (if using the conventional empty-product definition)
  
----------------------------------------------------------------------------------------------
4. Find the Average of Array Elements

Question:
Write a Java program to find the average of all elements in a given array.

Explanation:
Calculate the sum of all array elements and divide it by the total number of elements.

Example Input:
[10, 20, 30, 40, 50]

Expected Output:
Average of array elements: 30.0

Test Cases:

1. Input: [10, 20, 30]
   Expected Output: 20.0

2. Input: [5]
   Expected Output: 5.0

3. Input: [1, 2, 3, 4]
   Expected Output: 2.5

4. Input: [-10, 20, 30]
   Expected Output: 13.3333...

5. Input: [0, 0, 0]
   Expected Output: 0.0

6. Input: []
   Expected Output: Undefined (handle the empty array separately to avoid division by zero)
---------------------------------------------------------------------------------------------
5. Find the Sum of Even-Index Elements in an Array

Question:
Write a Java program to find the sum of elements present at even indexes in a given array.

Explanation:
Add the elements located at indexes 0, 2, 4, 6, and so on.

Example Input:
[10, 20, 30, 40, 50]

Expected Output:
Sum of even-index elements: 90

Test Cases:

1. Input: [1, 2, 3, 4, 5]
   Expected Output: 9

2. Input: [10, 20, 30, 40]
   Expected Output: 40

3. Input: [5]
   Expected Output: 5

4. Input: []
   Expected Output: 0

---------------------------------------------------------------------------------------------
6. Find the Sum of Odd-Index Elements in an Array

Question:
Write a Java program to find the sum of elements present at odd indexes in a given array.

Explanation:
Add the elements located at indexes 1, 3, 5, 7, and so on.

Example Input:
[10, 20, 30, 40, 50]

Expected Output:
Sum of odd-index elements: 60

Test Cases:

1. Input: [1, 2, 3, 4, 5]
   Expected Output: 6

2. Input: [10, 20, 30, 40]
   Expected Output: 60

3. Input: [5]
   Expected Output: 0

4. Input: []
   Expected Output: 0
---------------------------------------------------------------------------------------------
7. Find the Squares and Cubes of Array Elements

Question:
Write a Java program to find the square and cube of each element in a given array.

Explanation:
Calculate the square by multiplying each element by itself and the cube by multiplying it three times.

Example Input:
[2, 3, 4, 5]

Expected Output:
Number    Square    Cube
2         	     4           8
3         	     9           27
4         	    16         64
5         	    25        125

Test Cases:

1. Input: [2, 3]
   Expected Output: 
	Squares: [4, 9], 
	Cubes: [8, 27]

2. Input: [0, 1]
   Expected Output: 
	Squares: [0, 1], 
	Cubes: [0, 1]

3. Input: [-2, 3]
   Expected Output: 
	Squares: [4, 9], 
	Cubes: [-8, 27]

4. Input: [5]
   Expected Output: 
	Squares: [25], 
	Cubes: [125]

5. Input: []
   Expected Output: No results
---------------------------------------------------------------------------------------------
8. Reverse the Elements in an Array

Question:
Write a Java program to reverse the elements of a given array.

Explanation:
Rearrange the array elements in reverse order, placing the last element first and the first element last.

Example Input:
[10, 20, 30, 40, 50]

Expected Output:
[50, 40, 30, 20, 10]

Test Cases:

1. Input: [1, 2, 3]
   Expected Output: [3, 2, 1]

2. Input: [10, 20, 30, 40]
   Expected Output: [40, 30, 20, 10]

3. Input: [5]
   Expected Output: [5]

4. Input: []
   Expected Output: []

5. Input: [1, 2, 2, 3]
   Expected Output: [3, 2, 2, 1]
---------------------------------------------------------------------------------------------
8. Check Whether an Array Is a Palindrome

Question:
Write a Java program to check whether a given array is a palindrome array or not.

Explanation:
An array is called a palindrome array if its elements remain the same when read from left to right and from right to left. Compare the elements from both ends of the array. If all corresponding elements are equal, the array is a palindrome; otherwise, it is not a palindrome.

Example Input:
[1, 2, 3, 2, 1]

Expected Output:
Palindrome array

Test Cases:

1. Input: [1, 2, 3, 2, 1]
   Expected Output: Palindrome array

2. Input: [1, 2, 3, 4, 5]
   Expected Output: Not a palindrome array

3. Input: [7]
   Expected Output: Palindrome array

4. Input: [1, 2, 2, 1]
   Expected Output: Palindrome array

5. Input: [5, 5, 5, 5]
   Expected Output: Palindrome array

6. Input: [-1, 2, 0, 2, -1]
   Expected Output: Palindrome array

7. Input: [1, 2, 3, 1]
   Expected Output: Not a palindrome array

8. Input: [0, 0, 0]
   Expected Output: Palindrome array

9. Input: []
   Expected Output: Palindrome array (if an empty array is allowed)
---------------------------------------------------------------------------------------------
9. Find the Sum of Digits of Each Element in an Array

Question:
Write a Java program to find the sum of digits of each element in a given array.

Explanation:
Extract each digit of every array element using the modulo (%) operator and remove the last digit using the division (/) operator. Add all the extracted digits to calculate the sum of digits of each element. For negative numbers, calculate the sum using the absolute value of the number.

Example Input:
[123, 456, 789, 10]

Expected Output:
Sum of 123 is: 6
Sum of 456 is: 15
Sum of 789 is: 24
Sum of 10 is: 1

Test Cases:

1. Input: [123, 456]
   Expected Output: 
	Sum of 123 is: 6, 
	Sum of 456 is: 15

2. Input: [0, 10, 100]
   Expected Output: 
	Sum of 0 is: 0, 
	Sum of 10 is: 1, 
	Sum of 100 is: 1

3. Input: [999, 1234]
   Expected Output: 
	Sum of 999 is: 27, 
	Sum of 1234 is: 10

4. Input: [-123, -456]
   Expected Output: 
	Sum of -123 is: 6, 
	Sum of -456 is: 15

5. Input: [7]
   Expected Output: 
	Sum of 7 is: 7

6. Input: []
   Expected Output: No results
---------------------------------------------------------------------------------------------
10. Find the Product of Digits of Each Element in an Array

Question:
Write a Java program to find the product of digits of each element in a given array.

Explanation:
Extract each digit of every array element using the modulo (%) operator and remove the last digit using the division (/) operator. Multiply all the extracted digits to calculate the product of digits of each element. For negative numbers, calculate the product using the absolute value of the number. If any digit is zero, the product of digits will be zero.

Example Input:
[123, 234, 405, 56]

Expected Output:
Product of 123 is: 6
Product of 234 is: 24
Product of 405 is: 0
Product of 56 is: 30

Test Cases:

1. Input: [123, 234]
   Expected Output: 
	Product of 123 is: 6, 
	Product of 234 is: 24

2. Input: [0, 10, 100]
   Expected Output: 
	Product of 0 is: 0, 
	Product of 10 is: 0, 
	Product of 100 is: 0

3. Input: [999, 1234]
   Expected Output: 
	Product of 999 is: 729, 
	Product of 1234 is: 24

4. Input: [-123, -456]
   Expected Output: 
	Product of -123 is: 6, 
	Product of -456 is: 120

5. Input: [7]
   Expected Output: 
	Product of 7 is: 7

6. Input: []
   Expected Output: No results
---------------------------------------------------------------------------------------------
11. Reverse Each Element in an Array

Question:
Write a Java program to reverse the digits of each element in a given array.

Explanation:
Extract the last digit of each array element using the modulo (%) operator and remove the last digit using the division (/) operator. Construct the reversed number by multiplying the current reversed number by 10 and adding the extracted digit. Repeat until all digits have been processed. For negative numbers, reverse the digits of the absolute value and preserve the original negative sign. Leading zeros in the reversed number are not preserved because the result is an integer.

Example Input:
[123, 456, 120, 789]

Expected Output:
Reverse of 123 is: 321
Reverse of 456 is: 654
Reverse of 120 is: 21
Reverse of 789 is: 987

Test Cases:

1. Input: [123, 456]
  Expected Output:
 	 Reverse of 123 is: 321,
  	Reverse of 456 is: 654

2. Input: [10, 100, 120]
   Expected Output: 
	Reverse of 10 is: 1, 
	Reverse of 100 is: 1, 
	Reverse of 120 is: 21

3. Input: [0, 7, 99]
   Expected Output: 
	Reverse of 0 is: 0, 
	Reverse of 7 is: 7,
	Reverse of 99 is: 99

4. Input: [-123, -456]
   Expected Output: 
	Reverse of -123 is: -321, 
	Reverse of -456 is: -654

5. Input: [1234, 5678]
   Expected Output: 
	Reverse of 1234 is: 4321, 
	Reverse of 5678 is: 8765

6. Input: []
   Expected Output: No results

---------------------------------------------------------------------------------------------

12. First Maximum Element in an Array

Question:
Write a Java program to find the first maximum element in a given array. If the maximum element appears more than once, consider its first occurrence.

Explanation:
Traverse the array and compare each element with the current maximum element. Update the maximum whenever a larger element is found. The final maximum value is the first maximum element in the array.

Example Input:
[10, 25, 7, 40, 15]

Expected Output:
First maximum element is: 40

Test Cases:

1. Input: [10, 25, 7, 40, 15]
   Expected Output:
   First maximum element is: 40

2. Input: [50, 20, 30, 10, 40]
   Expected Output:
   First maximum element is: 50

3. Input: [10, 20, 30, 40, 50]
   Expected Output:
   First maximum element is: 50

4. Input: [10, 50, 20, 50, 30, 50]
   Expected Output:
   First maximum element is: 50

5. Input: [-10, -5, -20, -3, -15]
   Expected Output:
   First maximum element is: -3

6. Input: [7, 7, 7, 7]
   Expected Output:
   First maximum element is: 7

7. Input: [25]
   Expected Output:
   First maximum element is: 25

8. Input: []
   Expected Output:
   No results

---------------------------------------------------------------------------------------------

13. First Minimum Element in an Array

Question:
Write a Java program to find the first minimum element in a given array. If the minimum element appears more than once, consider its first occurrence.

Explanation:
Traverse the array and compare each element with the current minimum element. Update the minimum whenever a smaller element is found. The final minimum value is the first minimum element in the array.

Example Input:
[10, 25, 7, 40, 15]

Expected Output:
First minimum element is: 7

Test Cases:

1. Input: [10, 25, 7, 40, 15]
   Expected Output:
   First minimum element is: 7

2. Input: [-20, 10, 30, 40, 50]
   Expected Output:
   First minimum element is: -20

3. Input: [10, 20, 30, 40, -50]
   Expected Output:
   First minimum element is: -50

4. Input: [10, 5, 20, 5, 30, 5]
   Expected Output:
   First minimum element is: 5

5. Input: [-10, -5, -20, -3, -15]
   Expected Output:
   First minimum element is: -20

6. Input: [7, 7, 7, 7]
   Expected Output:
   First minimum element is: 7

7. Input: [25]
   Expected Output:
   First minimum element is: 25

8. Input: []
   Expected Output:
   No results

---------------------------------------------------------------------------------------------

14. Second Maximum Element in an Array

Question:
Write a Java program to find the second maximum distinct element in a given array. If the maximum element appears more than once, consider it only once when finding the second maximum element.

Explanation:
Traverse the array and identify the largest and second-largest distinct elements. If an element is greater than the current maximum, update the second maximum with the current maximum and then update the maximum. Otherwise, if the element is smaller than the maximum but greater than the current second maximum, update the second maximum. If the array contains fewer than two distinct elements, display an appropriate message.

Example Input:
[10, 25, 7, 40, 15]

Expected Output:
Second maximum element is: 25

Test Cases:

1. Input: [10, 25, 7, 40, 15]
   Expected Output:
   Second maximum element is: 25

2. Input: [10, 50, 20, 50, 30, 50]
   Expected Output:
   Second maximum element is: 30

3. Input: [-10, -5, -20, -3, -15]
   Expected Output:
   Second maximum element is: -5

4. Input: [7, 7, 7, 7]
   Expected Output:
   Second maximum element does not exist

5. Input: [25]
   Expected Output:
   Second maximum element does not exist

---------------------------------------------------------------------------------------------

15. Second Minimum Element in an Array

Question:
Write a Java program to find the second minimum distinct element in a given array. If the minimum element appears more than once, consider it only once when finding the second minimum element.

Explanation:
Traverse the array and identify the smallest and second-smallest distinct elements. If an element is smaller than the current minimum, update the second minimum with the current minimum and then update the minimum. Otherwise, if an element is greater than the minimum but smaller than the current second minimum, update the second minimum. If the array contains fewer than two distinct elements, display an appropriate message.

Example Input:
[10, 25, 7, 40, 15]

Expected Output:
Second minimum element is: 10

Test Cases:

1. Input: [10, 25, 7, 40, 15]
   Expected Output:
   Second minimum element is: 10

2. Input: [10, 5, 20, 5, 30, 5]
   Expected Output:
   Second minimum element is: 10

3. Input: [-10, -5, -20, -3, -15]
   Expected Output:
   Second minimum element is: -15

4. Input: [7, 7, 7, 7]
   Expected Output:
   Second minimum element does not exist

5. Input: [25]
   Expected Output:
   Second minimum element does not exist

---------------------------------------------------------------------------------------------
16. Print Prime Elements in an Array

Question:
Write a Java program to read an array of integers and print all the prime numbers present in the array. A prime number is a number greater than 1 that has exactly two distinct positive factors: 1 and itself. If the array does not contain any prime numbers, display an appropriate message.

Explanation:
Traverse the array and check each element to determine whether it is a prime number. If the element is prime, print it. A number less than or equal to 1 is not prime. To check whether a number is prime, test whether it is divisible by any integer from 2 up to its square root. If a divisor is found, the number is not prime; otherwise, it is prime. If no prime numbers are found in the array, display an appropriate message.

Example Input:
[10, 3, 7, 8, 11, 15, 13]

Expected Output:
Prime elements are:
3
7
11
13

Test Cases:

1. Input: [2, 3, 4, 5, 6, 7]
   Expected Output:
   Prime elements are:
   2
   3
   5
   7

2. Input: [0, 1, -3, -5, 2, 3, 4]
   Expected Output:
   Prime elements are:
   2
   3

3. Input: [4, 6, 8, 9, 10, 12]
   Expected Output:
   No prime elements found

4. Input: [17, 19, 23, 29, 31]
   Expected Output:
   Prime elements are:
   17
   19
   23
   29
   31

5. Input: [2, 2, 3, 4, 5, 5, 9]
   Expected Output:
   Prime elements are:
   2
   2
   3
   5
   5

---------------------------------------------------------------------------------------------

17. Insert an Element at a Specified Index

Question:
Write a Java program to read an array of integers and insert a given element at a specified index. Display the updated array after insertion. If the specified index is invalid, display an appropriate error message.

Explanation:
Read the array using the reusable ArrayOperations class. Ask the user to enter the index at which the element should be inserted and the element to insert.

Example Input:
Array: [10, 20, 30, 40, 50]
Index: 2
Element: 25

Expected Output:
Updated array:
10 20 25 30 40 50

Test Cases:

1. Insert at the Beginning

Input:
Array: [10, 20, 30, 40, 50]
Index: 0
Element: 5

Expected Output:
Updated array:
5 10 20 30 40 50

2. Insert in the Middle

Input:
Array: [10, 20, 30, 40, 50]
Index: 2
Element: 25

Expected Output:
Updated array:
10 20 25 30 40 50

3. Insert at the End

Input:
Array: [10, 20, 30, 40, 50]
Index: 5
Element: 60

Expected Output:
Updated array:
10 20 30 40 50 60

4. Invalid Negative Index

Input:
Array: [10, 20, 30, 40]
Index: -1
Element: 15

Expected Output:
Invalid index

5. Index Greater Than the Array Length

Input:
Array: [10, 20, 30, 40]
Index: 6
Element: 15

Expected Output:
Invalid index

---------------------------------------------------------------------------------------------

18. Remove an Element at a Specified Index

Question:
Write a Java program to read an array of integers and remove the element at a specified index. Display the updated array after removing the element. If the specified index is invalid, display an appropriate error message.

Explanation:
Read the array using the reusable ArrayOperations class. Ask the user to enter the index of the element to be removed.

Example Input:
Array: [10, 20, 30, 40, 50]
Index: 2

Expected Output:
Updated array:
10 20 40 50

Test Cases:

1. Remove the First Element

Input:
Array: [10, 20, 30, 40, 50]
Index: 0

Expected Output:
Updated array:
20 30 40 50

2. Remove an Element from the Middle

Input:
Array: [10, 20, 30, 40, 50]
Index: 2

Expected Output:
Updated array:
10 20 40 50

3. Remove the Last Element

Input:
Array: [10, 20, 30, 40, 50]
Index: 4

Expected Output:
Updated array:
10 20 30 40

4. Invalid Negative Index

Input:
Array: [10, 20, 30, 40]
Index: -1

Expected Output:
Invalid index

5. Index Equal to the Array Length

Input:
Array: [10, 20, 30, 40]
Index: 4

Expected Output:
Invalid index

---------------------------------------------------------------------------------------------

19. Write a Java program to read two integer arrays from the user and merge them into a single array.

The program should create a new array containing all the elements of the first array followed by all the elements of the second array, while preserving their original order.

Finally, display the merged array in a single line, with elements separated by spaces.

EXPLANATION:

Merging two arrays means combining the elements of both arrays into a single array while maintaining their original order.

Example:

First Array:
10 20 30

Second Array:
40 50

Merged Array:
10 20 30 40 50

The first array contains 3 elements, and the second array contains 2 elements. Therefore, the merged array must contain 5 elements.

CONSTRAINTS:

1. Both array sizes must be non-negative integers.
2. The array elements can be positive, negative, or zero.
3. The original order of elements must be preserved.
4. Create a new array to store the merged elements.
5. Do not use ArrayList or other collection classes.

TEST CASE 1: Both Arrays Have Multiple Elements

Input:
3
10 20 30
2
40 50

Expected Output:
10 20 30 40 50


TEST CASE 2: Both Arrays Have the Same Size

Input:
3
1 2 3
3
4 5 6

Expected Output:
1 2 3 4 5 6


TEST CASE 3: First Array Has One Element

Input:
1
100
4
10 20 30 40

Expected Output:
100 10 20 30 40


TEST CASE 4: Second Array Has One Element

Input:
4
5 10 15 20
1
25

Expected Output:
5 10 15 20 25


TEST CASE 5: Arrays Contain Negative Numbers and Zero

Input:
4
-5 0 10 -2
3
-8 6 0

Expected Output:
-5 0 10 -2 -8 6 0

---------------------------------------------------------------------------------------------

20.	Write a Java program to read two integer arrays from the user and merge them into a single array in ZigZag manner.

The elements should be taken alternately from the first array and the second array, starting with the first array.

If one array contains more elements than the other, append the remaining elements of the longer array to the end of the merged array in their original order.

Finally, display the merged array in a single line, with elements separated by spaces.

EXPLANATION:

Merging two arrays in ZigZag manner means combining their elements alternately, taking one element from the first array followed by one element from the second array.

Example:

First Array:
10 20 30

Second Array:
5 15 25

Merged Array:
10 5 20 15 30 25

In this example, one element is taken from the first array, followed by one element from the second array, until all elements have been merged.

If the arrays have different sizes, the remaining elements of the longer array must be added to the end of the merged array.

CONSTRAINTS:

1. Both array sizes must be non-negative integers.
2. The array elements can be positive, negative, or zero.
3. The merged array must contain all elements from both input arrays.
4. The elements must be arranged alternately, starting with the first array.
5. If one array has remaining elements, append them in their original order.
6. The relative order of elements within each original array must be preserved.
7. Create a new array to store the merged elements.
8. Do not use ArrayList or other collection classes.

TEST CASE 1: Both Arrays Have the Same Size

Input:
3
10 20 30
3
5 15 25

Expected Output:
10 5 20 15 30 25


TEST CASE 2: First Array Has More Elements

Input:
4
1 2 3 4
2
10 20

Expected Output:
1 10 2 20 3 4


TEST CASE 3: Second Array Has More Elements

Input:
2
100 200
4
10 20 30 40

Expected Output:
100 10 200 20 30 40


TEST CASE 4: Both Arrays Contain One Element

Input:
1
50
1
25

Expected Output:
50 25


TEST CASE 5: Arrays Contain Negative Numbers and Zero

Input:
4
-5 0 10 -2
3
-8 6 0

Expected Output:
-5 -8 0 6 10 0 -2
---------------------------------------------------------------------------------------------
21. Write a Java program to merge two sorted integer arrays into a single array in sorted ascending order.

The program should take the sizes and elements of both arrays as input from the user. Both input arrays are already sorted in ascending order. Merge the two arrays into a new array such that all elements from both arrays are included and the resulting array is also sorted in ascending order.

Test Cases:

Test Case 1:
Input:
Array 1: 10 20 30 40 50
Array 2: 15 25 35 45 55
Expected Output:
10 15 20 25 30 35 40 45 50 55

Test Case 2:
Input:
Array 1: 1 3 5 7 9
Array 2: 2 4 6 8 10
Expected Output:
1 2 3 4 5 6 7 8 9 10

Test Case 3:
Input:
Array 1: 5 10 15
Array 2: 1 2 3 4 20 25
Expected Output:
1 2 3 4 5 10 15 20 25

Test Case 4:
Input:
Array 1: -10 -5 0 5
Array 2: -8 -3 2 7
Expected Output:
-10 -8 -5 -3 0 2 5 7

Test Case 5:
Input:
Array 1: 1 2 2 5 8
Array 2: 2 2 3 5 9
Expected Output:
1 2 2 2 2 3 5 5 8 9

Constraints:
1. Both arrays must be sorted in ascending order before merging.
2. Array sizes must be greater than or equal to 0.
3. Array elements can be positive, negative, or zero.
4. Duplicate elements must be preserved in the merged array.
5. The merged array must contain all elements from both input arrays, with a total size equal to the sum of their sizes.
6. Do not use built-in sorting methods to sort the merged array.
7. Store the result in a new array and display its elements in a single line, separated by spaces.

---------------------------------------------------------------------------------------------

22. Write a Java program to find the median of two sorted integer arrays.

The program should take the sizes and elements of both arrays as input from the user. Both arrays are already sorted in ascending order. Merge the two arrays into a single sorted array and find its median.

If the total number of elements is odd, the median is the middle element. If the total number of elements is even, the median is the average of the two middle elements.

Test Cases:

Test Case 1:
Input:
Array 1: 1 3 5
Array 2: 2 4 6
Expected Output:
Merged Array: 1 2 3 4 5 6
Median: 3.5

Test Case 2:
Input:
Array 1: 1 2
Array 2: 3 4
Expected Output:
Merged Array: 1 2 3 4
Median: 2.5

Test Case 3:
Input:
Array 1: 1 3 5
Array 2: 2 4
Expected Output:
Merged Array: 1 2 3 4 5
Median: 3.0

Test Case 4:
Input:
Array 1: -5 -3
Array 2: -4 -2
Expected Output:
Merged Array: -5 -4 -3 -2
Median: -3.5

Test Case 5:
Input:
Array 1: 10
Array 2: 20
Expected Output:
Merged Array: 10 20
Median: 15.0

Constraints:
1. Both input arrays must be sorted in ascending order.
2. Array sizes must be greater than or equal to 0.
3. Array elements can be positive, negative, or zero.
4. Duplicate elements must be preserved.
5. The median must be calculated using all elements from both arrays.
6. If the total number of elements is even, calculate the average using floating-point division.
7. Handle the case where both arrays are empty by displaying an appropriate message.
8. Do not use built-in sorting methods.
9. Display the merged array in a single line, with elements separated by spaces.
10. Display the median as a double value.
---------------------------------------------------------------------------------------------

23 :  Write a Java program to find the maximum possible sum of two elements in a given integer array.

The program must identify two distinct elements whose sum is the highest and print their sum.

CONSTRAINTS:
1. The array must contain at least two elements.
2. The two elements must be at different indices.
3. The array may contain positive numbers, negative numbers, and zero.
4. Do not sort the array using built-in sorting methods.
5. Print only the highest possible sum.

TEST CASE 1:
Input:
Array: 10 20 30 40 50

Expected Output:
Highest Sum: 90

TEST CASE 2:
Input:
Array: 5 5 5 5

Expected Output:
Highest Sum: 10

TEST CASE 3:
Input:
Array: -10 -5 -20 -3 -8

Expected Output:
Highest Sum: -8

TEST CASE 4:
Input:
Array: -10 0 15 20 -5

Expected Output:
Highest Sum: 35

TEST CASE 5:
Input:
Array: 100 -50 75 25 90

Expected Output:
Highest Sum: 190

---------------------------------------------------------------------------------------------
23. Write a Java program to find the common elements between two arrays.

You are given two integer arrays. Your task is to identify and print all the elements that are present in both arrays.

The common elements must be printed only once, even if an element appears multiple times in either array.

EXPLANATION:

1. Read two integer arrays from the user.
2. Compare the elements of the first array with the elements of the second array.
3. Identify the elements that are present in both arrays.
4. Print each common element only once.
5. If there are no common elements, print an appropriate message.

CONSTRAINTS:

1. Both arrays must contain at least one element.
2. Array elements can be positive, negative, or zero.
3. Array size must be greater than or equal to 1.
4. Array size must not exceed 10^5.
5. Duplicate elements are allowed in both arrays.
6. Each common element must be printed only once.
7. The output order should follow the order in which common elements first appear in the first array.
8. Do not print duplicate common elements.

INPUT FORMAT:

First line: Enter the size of the first array.
Second line: Enter the elements of the first array.

Third line: Enter the size of the second array.
Fourth line: Enter the elements of the second array.

OUTPUT FORMAT:

Print all the common elements separated by spaces.

If no common elements exist, print:
No common elements found.

TEST CASES:

TEST CASE 1:
Input:
6
10 20 30 40 50 60
5
20 40 60 80 100

Expected Output:
20 40 60

TEST CASE 2:
Input:
5
1 2 3 4 5
4
6 7 8 9

Expected Output:
No common elements found.

TEST CASE 3:
Input:
7
10 20 10 30 40 20 50
6
20 10 20 10 60 70

Expected Output:
10 20

TEST CASE 4:
Input:
6
-10 -20 0 10 20 30
5
0 -20 40 -10 50

Expected Output:
-10 -20 0

TEST CASE 5:
Input:
5
5 5 5 5 5
4
5 5 5 5

Expected Output:
5

---------------------------------------------------------------------------------------------
24 .Write a Java program to find the distinct elements between two arrays.

You are given two integer arrays. Your task is to identify and print all the elements that are present in either the first array or the second array, but not present in both arrays.

Each distinct element must be printed only once.

EXPLANATION:

1. Read two integer arrays from the user.
2. Identify the elements that are present in the first array but not in the second array.
3. Identify the elements that are present in the second array but not in the first array.
4. Combine both results.
5. Print each element only once.
6. If no distinct elements exist, print an appropriate message.

CONSTRAINTS:

1. Both arrays must contain at least one element.
2. Array elements can be positive, negative, or zero.
3. Array size must be greater than or equal to 1.
4. Array size must not exceed 10^5.
5. Duplicate elements are allowed in both arrays.
6. Each distinct element must be printed only once.
7. Elements present in both arrays must not appear in the output.
8. Maintain the order of appearance: first array elements followed by second array elements.

INPUT FORMAT:

First line: Enter the size of the first array.
Second line: Enter the elements of the first array.

Third line: Enter the size of the second array.
Fourth line: Enter the elements of the second array.

OUTPUT FORMAT:

Print all distinct elements separated by spaces.

If no distinct elements exist, print:
No distinct elements found.

TEST CASES:

TEST CASE 1:
Input:
6
10 20 30 40 50 60
5
20 40 60 80 100

Expected Output:
10 30 50 80 100

TEST CASE 2:
Input:
5
1 2 3 4 5
5
1 2 3 4 5

Expected Output:
No distinct elements found.

TEST CASE 3:
Input:
7
10 20 10 30 40 20 50
6
20 10 20 10 60 70

Expected Output:
30 40 50 60 70

TEST CASE 4:
Input:
6
-10 -20 0 10 20 30
5
0 -20 40 -10 50

Expected Output:
10 20 30 40 50

TEST CASE 5:
Input:
5
5 5 5 10 10
4
5 5 20 20

Expected Output:
10 20

---------------------------------------------------------------------------------------------
25. Write a Java program to find the frequency of each distinct element present in a given integer array.

The frequency of an element is the number of times that element appears in the array.

Requirements:
1. Accept an integer array from the user.
2. Count the occurrences of each distinct element.
3. Print each distinct element along with its frequency.
4. Print each element only once.

TEST CASES:

Test Case 1:
Input:
1 2 3 2 1 4 2

Output:
1 ----> 2
2 ----> 3
3 ----> 1
4 ----> 1


Test Case 2:
Input:
5 5 5 5 5

Output:
5 ----> 5


Test Case 3:
Input:
10 20 30 40 50

Output:
10 ----> 1
20 ----> 1
30 ----> 1
40 ----> 1
50 ----> 1


Test Case 4:
Input:
-1 0 -1 2 0 -3 2 -1

Output:
-1 ----> 3
0 ----> 2
2 ----> 2
-3 ----> 1


Test Case 5:
Input:
 10 30 20 20 10 10

Output:
10 ----> 3
20 ----> 2
30 ---->1


CONSTRAINTS:
1. Array elements can be positive, negative, or zero.
2. Do not print duplicate elements in the output.
3. Try solving using nested loops without using additional collections.
---------------------------------------------------------------------------------------------

26. Write a Java program to find and print only the duplicate elements present in a given integer array along with their frequency.

The frequency of an element represents the total number of times it appears in the array.

Explanation:

1. Accept an integer array from the user.
2. Identify the elements that appear more than once.
3. Count the frequency of each duplicate element.
4. Print each duplicate element only once along with its frequency.
5. Maintain the order of first occurrence of elements in the output.
6. Do not print elements that appear only once.

TEST CASES:

Test Case 1:
Input:
1 2 5 4 7 8 5 2 3 5 1 2 4 8 6

Output:
1 -----> 2
2 -----> 3
5 -----> 3
4 -----> 2
8 -----> 2


Test Case 2:
Input:
10 20 30 40 50

Output:
No duplicate elements found


Test Case 3:
Input:
5 5 5 5 5

Output:
5 -----> 5


Test Case 4:
Input:
-1 0 -1 2 0 -3 2 -1

Output:
-1 -----> 3
0 -----> 2
2 -----> 2


Test Case 5:
Input:
-2147483648 10 -2147483648 20 10 10 30 20

Output:
-2147483648 -----> 2
10 -----> 3
20 -----> 2


CONSTRAINTS:

1. Array elements can be positive, negative, or zero.
2. Do not modify the original array.
3. Do not print an element more than once.
4. Maintain the order of first occurrence.
5. Try solving using nested loops without using additional collections.

---------------------------------------------------------------------------------------------
27. Write a Java program to check whether a pair of two elements exists in a given integer array whose sum is equal to a specified target value.

If a pair exists, print the pair of elements. Otherwise, display an appropriate message.

Example:
Input Array: 10 20 30 40 50
Target Sum: 70
Output: Pair found: 20 50

Constraints:
1. Array must contain at least 2 elements.
2. Array elements can be positive, negative or zero.
3. Target sum can be positive, negative or zero.
4. The same array index cannot be used twice.
5. Print at least one valid pair if multiple pairs exist.
6. If no valid pair exists, print an appropriate message.
7. Initially solve without using Collections or HashMap.

Test Case 1:
Input Array: 10 20 30 40 50
Target Sum: 70
Expected Output: Pair found: 20 50

Test Case 2:
Input Array: 5 15 25 35 45
Target Sum: 100
Expected Output: Pair not found

Test Case 3:
Input Array: -10 -20 30 40 50
Target Sum: 20
Expected Output: Pair found: -10 30

Test Case 4:
Input Array: 0 10 20 30 40
Target Sum: 30
Expected Output: Pair found: 0 30

Test Case 5:
Input Array: 5 5 10 10 15
Target Sum: 10
Expected Output: Pair found: 5 5

---------------------------------------------------------------------------------------------
28.Write a Java program to find all the missing elements in a given integer array.

The array contains distinct integers. Identify and
print all the missing integers between the smallest
and largest elements of the array in ascending order.

Example:
Input Array: 1 2 4 6 8 10
Output: 3 5 7 9

Explanation:
The smallest element is 1 and the largest element is 10.
The expected sequence is:
1 2 3 4 5 6 7 8 9 10

The elements 3, 5, 7 and 9 are missing.

Constraints:
1. Array must contain at least one element.
2. Array elements must be distinct.
3. Array elements can be positive, negative or zero.
4. Find missing elements only between the smallest
   	and largest array elements.
5. Print missing elements in ascending order.
6. Do not use Collections, HashSet or sorting initially.
7. If no elements are missing, print an appropriate message.

Test Case 1:
Input: 1 2 4 6 8 10
Expected Output: 3 5 7 9

Test Case 2:
Input: 1 2 3 4 5
Expected Output: No missing elements

Test Case 3:
Input: 2 4 6 8 10
Expected Output: 3 5 7 9

Test Case 4:
Input: 10 5 1 8 3
Expected Output: 2 4 6 7 9

Test Case 5:
Input: -5 -3 0 2 5
Expected Output: -4 -2 -1 1 3 4

---------------------------------------------------------------------------------------------
29 Write a Java program to rearrange the given integer array such that all negative elements are moved to the left side and all positive elements are moved to the right side.

The relative order of the elements does not need to be maintained.

Explanation:
You are given an integer array containing negative numbers, positive numbers, and optionally zero.

Your task is to rearrange the array according to the following conditions:

1. All negative elements must appear on the left side.
2. All positive elements must appear on the right side.
3. Zero should be treated as a non-negative element and placed on the right side.
4. The relative order of elements does not need to be maintained.

Constraints:
1. 1 <= array.length <= 10^5
2. -10^9 <= array[i] <= 10^9
3. The array may contain negative numbers, positive numbers, and zeros.

Test Cases:

Test Case 1:
Input:
ar = [10, -5, 8, -2, -7, 15, -3]

Output:
[-5, -2, -7, -3, 10, 8, 15]


Test Case 2:
Input:
ar = [-1, -2, -3, -4, 5, 6]

Output:
[-1, -2, -3, -4, 5, 6]


Test Case 3:
Input:
ar = [1, 2, 3, -4, -5, -6]

Output:
[-6, -5, -4, 3, 2, 1]


Test Case 4:
Input:
ar = [0, -5, 10, -2, 0, 8, -7]

Output:
[-5, -2, -7, 0, 10, 8, 0]


Test Case 5:
Input:
ar = [5, 10, 15, 20, 25]

Output:
[5, 10, 15, 20, 25]

---------------------------------------------------------------------------------------------

30 Write a Java program to rotate the given integer array to the left by one position.

Explanation:
You are given an integer array. Your task is to rotate the array to the left by one position.

During left rotation:
1. The first element of the array should be moved to the last position.
2. All remaining elements should be shifted one position towards the left.
3. The relative order of the remaining elements must be maintained.
4. The original array should be modified.

Constraints:
1. 1 <= array.length <= 10^5
2. -10^9 <= array[i] <= 10^9
3. The rotation must be performed by exactly one position.

Test Cases:

Test Case 1:
Input:
ar = [1, 2, 3, 4, 5]

Output:
[2, 3, 4, 5, 1]


Test Case 2:
Input:
ar = [10, 20, 30, 40]

Output:
[20, 30, 40, 10]


Test Case 3:
Input:
ar = [5, 10]

Output:
[10, 5]


Test Case 4:
Input:
ar = [7]

Output:
[7]


Test Case 5:
Input:
ar = [-1, 0, 5, -10, 20]

Output:
[0, 5, -10, 20, -1]

---------------------------------------------------------------------------------------------

31 Write a Java program to rotate the given integer array to the right by one position.

Explanation:
You are given an integer array. Your task is to rotate the array to the right by one position.

During right rotation:
1. The last element of the array should be moved to the first position.
2. All remaining elements should be shifted one position towards the right.
3. The relative order of the remaining elements must be maintained.
4. The original array should be modified.

Constraints:
1. 1 <= array.length <= 10^5
2. -10^9 <= array[i] <= 10^9
3. The rotation must be performed by exactly one position.

Test Cases:

Test Case 1:
Input:
ar = [1, 2, 3, 4, 5]

Output:
[5, 1, 2, 3, 4]


Test Case 2:
Input:
ar = [10, 20, 30, 40]

Output:
[40, 10, 20, 30]


Test Case 3:
Input:
ar = [5, 10]

Output:
[10, 5]


Test Case 4:
Input:
ar = [7]

Output:
[7]


Test Case 5:
Input:
ar = [-1, 0, 5, -10, 20]

Output:
[20, -1, 0, 5, -10]

---------------------------------------------------------------------------------------------

32 Write a Java program to left rotate an array by K positions.

Left rotation means moving the elements of an array towards the left by K positions. 
The elements removed from the beginning of the array should be placed at the end while maintaining their original order.

Example 1

Input:
Array = [1, 2, 3, 4, 5, 6, 7]
K = 2

Output:
[3, 4, 5, 6, 7, 1, 2]

Explanation:

1. Rotate left by 1 position:
   [2, 3, 4, 5, 6, 7, 1]

2. Rotate left by 2 positions:
   [3, 4, 5, 6, 7, 1, 2]

Therefore, the final rotated array is:
[3, 4, 5, 6, 7, 1, 2]

Example 2

Input:
Array = [10, 20, 30, 40, 50]
K = 3

Output:
[40, 50, 10, 20, 30]

Explanation:

After rotating the array to the left by 3 positions, the first three elements move to the end while maintaining their original order.

Test Cases

Test Case 1:
Input:
Array = [1, 2, 3, 4, 5]
K = 2

Expected Output:
[3, 4, 5, 1, 2]

Test Case 2:
Input:
Array = [10, 20, 30, 40, 50]
K = 3

Expected Output:
[40, 50, 10, 20, 30]

Test Case 3:
Input:
Array = [1, 2, 3, 4, 5]
K = 1

Expected Output:
[2, 3, 4, 5, 1]

Test Case 4:
Input:
Array = [5, 10, 15, 20, 25]
K = 5

Expected Output:
[5, 10, 15, 20, 25]

Test Case 5:
Input:
Array = [1, 2, 3, 4, 5, 6]
K = 8

Expected Output:
[3, 4, 5, 6, 1, 2]

---------------------------------------------------------------------------------------------
33. Write a Java program to count the number of pairs in an array whose sum is equal to a given target value.

A pair consists of two elements from the array whose sum equals the given target.

Each pair must contain elements from two different indices.

Example 1

Input:
Array = [1, 5, 7, -1, 5]
Target = 6

Output:
3

Explanation:

The pairs whose sum equals 6 are:

Pair 1: (1, 5) - Indices 0 and 1
Pair 2: (1, 5) - Indices 0 and 4
Pair 3: (7, -1) - Indices 2 and 3

Total number of pairs = 3

Note: Duplicate values at different indices can form separate pairs.

Example 2

Input:
Array = [1, 1, 1, 1]
Target = 2

Output:
6

Explanation:

All four elements have the same value.

Possible pairs:

(1, 1)
(1, 1)
(1, 1)
(1, 1)
(1, 1)
(1, 1)

Total number of pairs = 6

Test Cases

Test Case 1:

Input:
Array = [1, 5, 7, -1, 5]
Target = 6

Expected Output:
3

Test Case 2:

Input:
Array = [1, 1, 1, 1]
Target = 2

Expected Output:
6

Test Case 3:

Input:
Array = [1, 2, 3, 4, 5]
Target = 10

Expected Output:
0

Test Case 4:

Input:
Array = [2, 4, 3, 5, 6, -1, 0, 8, 7, 1]
Target = 7

Expected Output:
5

Test Case 5:

Input:
Array = [0, 0, 0, 0, 0]
Target = 0

Expected Output:
10

---------------------------------------------------------------------------------------------
34.Write a Java program to right rotate an array by K positions.

Right rotation means moving the elements of an array towards the right by K positions.

The elements moved out from the end of the array should be placed at the beginning while maintaining their original relative order.

Example 1

Input:
Array = [1, 2, 3, 4, 5, 6, 7]
K = 2

Output:
[6, 7, 1, 2, 3, 4, 5]

Explanation:

1. Rotate right by 1 position:
   [7, 1, 2, 3, 4, 5, 6]

2. Rotate right by 2 positions:
   [6, 7, 1, 2, 3, 4, 5]

Therefore, the final rotated array is:
[6, 7, 1, 2, 3, 4, 5]

Example 2

Input:
Array = [10, 20, 30, 40, 50]
K = 3

Output:
[30, 40, 50, 10, 20]

Explanation:

After rotating the array to the right by 3 positions, the last three elements move to the beginning while maintaining their original order.

Test Cases

Test Case 1:

Input:
Array = [1, 2, 3, 4, 5]
K = 2

Expected Output:
[4, 5, 1, 2, 3]

Test Case 2:

Input:
Array = [10, 20, 30, 40, 50]
K = 3

Expected Output:
[30, 40, 50, 10, 20]

Test Case 3:

Input:
Array = [1, 2, 3, 4, 5]
K = 1

Expected Output:
[5, 1, 2, 3, 4]

Test Case 4:

Input:
Array = [5, 10, 15, 20, 25]
K = 5

Expected Output:
[5, 10, 15, 20, 25]

Test Case 5:

Input:
Array = [1, 2, 3, 4, 5, 6]
K = 8

Expected Output:
[5, 6, 1, 2, 3, 4]

---------------------------------------------------------------------------------------------
35. Write a Java program to count the number of two-digit and three-digit numbers present in a given integer array.

A two-digit number is a number whose absolute value contains exactly two digits.

A three-digit number is a number whose absolute value contains exactly three digits.

Your program should separately count two-digit and three-digit numbers.

Example

Input:
Array = [5, 12, 345, 67, 890, 1000, 9, 78]

Output:
Two-Digit Numbers Count = 3
Three-Digit Numbers Count = 2

Explanation:

Two-digit numbers:
12, 67, 78

Three-digit numbers:
345, 890

Therefore:
Two-digit count = 3
Three-digit count = 2

Test Cases

Test Case 1:

Input:
Array = [10, 20, 100, 200, 1000]

Expected Output:
Two-Digit Count = 2
Three-Digit Count = 2

Test Case 2:

Input:
Array = [1, 2, 3, 4, 5]

Expected Output:
Two-Digit Count = 0
Three-Digit Count = 0

Test Case 3:

Input:
Array = [99, 100, 999, 1000, 9999]

Expected Output:
Two-Digit Count = 1
Three-Digit Count = 2

Test Case 4:

Input:
Array = [-12, -345, 56, -789, 100]

Expected Output:
Two-Digit Count = 2
Three-Digit Count = 3

Test Case 5:

Input:
Array = [10, 11, 12, 100, 101, 102, 1000]

Expected Output:
Two-Digit Count = 3
Three-Digit Count = 3

---------------------------------------------------------------------------------------------

36 Write a Java program to find the missing number in an array containing N-1 distinct integers from the range 1 to N.

The array contains numbers in the range 1 to N, but exactly one
number is missing.

Your task is to identify and print the missing number.

Explanation:

You are given an array containing N-1 elements, where each element
is a distinct number between 1 and N.

One number is missing from the sequence.

You need to find that missing number.

Example:

Input:
N = 5
Array = [1, 2, 4, 5]

Output:
3

Explanation:
The numbers should be:
1, 2, 3, 4, 5

But the given array contains:
1, 2, 4, 5

Therefore, 3 is the missing number.

Test Cases:

Test Case 1:
Input:
N = 5
Array = [1, 2, 4, 5]

Output:
3

Test Case 2:
Input:
N = 6
Array = [1, 2, 3, 4, 5]

Output:
6

Test Case 3:
Input:
N = 7
Array = [2, 3, 4, 5, 6, 7]

Output:
1

Test Case 4:
Input:
N = 8
Array = [1, 2, 3, 5, 6, 7, 8]

Output:
4

Test Case 5:
Input:
N = 10
Array = [1, 2, 3, 4, 5, 6, 7, 8, 10]

Output:
9

Constraints:

1. 2 <= N <= 10^5
2. Array contains exactly N-1 elements.
3. All elements are distinct.
4. Every element belongs to the range 1 to N.
5. Exactly one number is missing.

---------------------------------------------------------------------------------------------

37. Given an array containing only 0s and 1s, find the maximum number of consecutive 1s present in the array.

Consecutive 1s means that the value 1 appears continuously without interruption by a 0.

Return the maximum count of consecutive 1s found in the array.

Explanation:
Traverse the array from left to right.

Maintain two variables:
1. count - keeps track of the current consecutive count of 1s.
2. maxCount - stores the maximum consecutive count of 1s found so far.

Whenever the current element is 1, increment count and update maxCount if count is greater than maxCount.

Whenever the current element is 0, reset count to 0 because the consecutive sequence of 1s is interrupted.

After traversing the entire array, maxCount represents the maximum consecutive 1s.

Constraints:
1. The array contains only 0s and 1s.
2. The array must contain at least one element.
3. The array length can range from 1 to 10^5.
4. The solution should be achieved in O(n) time complexity.
5. The solution should use O(1) extra space complexity.

Test Cases:

Test Case 1:
Input: [1, 1, 0, 1, 1, 1]
Output: 3
Explanation: The maximum consecutive 1s are present in the sequence [1, 1, 1], which has a length of 3.

Test Case 2:
Input: [1, 0, 1, 1, 0, 1]
Output: 2
Explanation: The longest consecutive sequence of 1s is [1, 1], which has a length of 2.

Test Case 3:
Input: [0, 0, 0, 0]
Output: 0
Explanation: The array contains no 1s, so the maximum consecutive count is 0.

Test Case 4:
Input: [1, 1, 1, 1, 1]
Output: 5
Explanation: All elements are 1, so the maximum consecutive count is 5.

Test Case 5:
Input: [1, 0, 1, 1, 1, 1, 0, 1, 1]
Output: 4
Explanation: The longest consecutive sequence of 1s is [1, 1, 1, 1], which has a length of 4.

---------------------------------------------------------------------------------------------
 
38.Find the Length of the Longest Subarray with a Given Sum

Explanation

Write a Java program to find the length of the longest contiguous subarray whose sum is equal to a given target sum.

A subarray is a continuous sequence of elements taken from an array.

If multiple subarrays have the same target sum, return the length of the longest subarray.

If no subarray with the given sum exists, return 0.

Constraints

1. The array can contain positive, negative, or zero elements.
2. The array must contain at least one element.
3. The target sum can be positive, negative, or zero.
4. The subarray must contain continuous elements from the original array.
5. The length of the subarray cannot exceed the size of the original array.

Test Cases:

Test Case 1:
Input:
Array = [10, 5, 2, 7, 9, 1]
Sum = 15

Output:
2

Test Case 2:
Input:
Array = [1, 2, 3, 4, 5]
Sum = 9

Output:
3

Test Case 3:
Input:
Array = [1, 1, 1, 1, 1]
Sum = 3

Output:
3

Test Case 4:
Input:
Array = [2, 4, 6, 8]
Sum = 15

Output:
0

Test Case 5:
Input:
Array = [3, -1, -1, 2, 5]
Sum = 1

Output:
3

---------------------------------------------------------------------------------------------

39. Find the Unique Element in the Given Array

Problem Statement:
Write a Java program to find the unique element in a given
integer array where every element appears exactly twice
except for one element, which appears only once.

Print the element that appears exactly once in the array.

Explanation:
Consider the given array:

Array = [2, 3, 4, 2, 3]

In the given array:
2 appears twice.
3 appears twice.
4 appears only once.

Since 4 is the only element that appears exactly once,
the unique element is 4.

Output:
4

Constraints:
1. 1 <= array.length <= 30000
2. -30000 <= array[i] <= 30000
3. Exactly one element appears only once.
4. Every other element appears exactly twice.
5. The array is not necessarily sorted.
6. The solution should have O(n) time complexity.
7. The solution should have O(1) auxiliary space complexity.


Test Case 1:
Input:
5
2 3 4 2 3

Output:
4


Test Case 2:
Input:
7
10 20 30 40 10 20 30

Output:
40


Test Case 3:
Input:
5
-2 -3 -2 -5 -3

Output:
-5


Test Case 4:
Input:
5
4 7 0 7 4

Output:
0


Test Case 5:
Input:
1
15

Output:
15

---------------------------------------------------------------------------------------------

