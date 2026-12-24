# Java Programming Practice

[Browse questions](https://github.com/vinay6697/Java-Programming-Practice/tree/main/docs) · [Explore Java solutions](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src) · [Run a program](#run-a-program) · [Practice challenges](#practice-challenges)

Welcome! I'm Vinay Kumar R. I created this repository for students learning Java, programmers building problem-solving skills, and anyone revising for a coding interview. You can work through the topics in order or jump straight to a question you want to solve.

## Browse by topic

Start with **Questions** to try a problem yourself. Open **Java solutions** when you're ready to compare your approach. For the three pattern topics, the practice prompts are included below.

| # | Topic | What you'll practice | Questions | Java solutions |
| ---: | --- | --- | --- | --- |
| 01 | **Number programs** | Conditions, loops, factors and integer arithmetic | [Problems](https://github.com/vinay6697/Java-Programming-Practice/tree/main/docs/02-Number-Programs) | [Numbers](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/numberPrograms) |
| 02 | **Star patterns** | Nested loops, indentation and symbols per row | [Prompt](#pattern-practice) | [Stars](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/patterns) |
| 03 | **Number patterns** | Row and column indexes, sequences and alignment | [Prompt](#pattern-practice) | [Numbers](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/numberpattern) |
| 04 | **Hollow patterns** | Border conditions, spaces and corner cases | [Prompt](#pattern-practice) | [Hollow shapes](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/hollow_patterns) |
| 05 | **Arrays** | Traversal, comparisons, duplicates and unique values | [Problems](https://github.com/vinay6697/Java-Programming-Practice/tree/main/docs/01-Arrays) | [Arrays](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/arrayProblems) |
| 06 | **Strings** | Character counts, case conversion, words and anagrams | [Problems](https://github.com/vinay6697/Java-Programming-Practice/tree/main/docs/04-String-Programs) | [Strings](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/StringProblems) |
| 07 | **2D arrays** | Rows, columns, sums, extrema and prime counts | [Problems](https://github.com/vinay6697/Java-Programming-Practice/tree/main/docs/07-Two%20Dimensional%20Arrays) | [Matrices](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/twoDimensitionalArray) |
| 08 | **Collections** | Lists, sets, queues and key-value pairs | [Problems](https://github.com/vinay6697/Java-Programming-Practice/tree/main/docs/03-Collections-Framework) | [Collections](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/collectionFramework) |
| 09 | **Searching** | Finding a target, sorted input and binary search | [Problems](https://github.com/vinay6697/Java-Programming-Practice/tree/main/docs/05-Searching-Algorithm's) | [Searching](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/searching) |
| 10 | **Sorting** | Comparing values, splitting arrays and merging sorted halves | [Problems](https://github.com/vinay6697/Java-Programming-Practice/tree/main/docs/06-Sorting-Algorithm's) | [Sorting](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/sorting) |

## Choose your starting point

| Your current level | Suggested order | A good way to check your understanding |
| --- | --- | --- |
| **New to programming** | Numbers → Star patterns → Number patterns → Hollow patterns | Predict the output for three rows before running a loop. |
| **Comfortable with loops** | Arrays → Strings → 2D arrays | Solve the same problem with negative values, repeated elements or a single row. |
| **Ready for data structures** | Collections → Searching → Sorting | Explain why you chose a collection and when a search needs sorted input. |
| **Preparing for interviews** | [Practice challenges](#practice-challenges) → [Complexity guide](#complexity-guide) | Explain a solution, its cost and a test that could expose a bug in 90 seconds. |

**First time using Java?** Follow [Run a program](#run-a-program) to see a working example. For your first independent exercise, try adding the digits of `507`. The expected answer is `12`. Use `% 10` to read the last digit and integer division by `10` to remove it.

## Practice by example

The tables below link directly to selected Java files and packages. The example inputs are practice cases you can use to check the logic. Your console may also display prompts or labels.

### Pattern practice

For each exercise, write the output on paper first. Use an outer loop for rows and an inner loop for positions within each row.

| Exercise | Try with size 4 | Hint |
| --- | --- | --- |
| [Star triangle](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/patterns) | Print 1, 2, 3 and 4 stars on successive rows. | In row `r`, print `r` stars when counting from 1. |
| [Number triangle](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/numberpattern) | Start every row at 1. The fourth row reads `1 2 3 4`. | Decide whether to print the row index or the column index. |
| [Hollow square](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/hollow_patterns) | Print four stars on the top and bottom rows. Leave two spaces between the side stars on each middle row. | Print a star when either index is on an outer boundary. |

**Boundary check** — What happens to your hollow square when the size is 1? A correct solution prints a single star.

### Strings

| Open the Java file | Example input | Expected result | Concept |
| --- | --- | --- | --- |
| [String length](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/StringProblems/FindLengthOfString.java) | `Java 21` | `7` | Spaces count as characters |
| [Count vowels](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/StringProblems/CountOfVowelsInString.java) | `education` | `5` | Test each character |
| [Character frequency](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/StringProblems/FrequencyOfEachCharacter.java) | `banana` | a × 3, n × 2, b × 1 | Count repeated values |
| [Palindrome](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/StringProblems/PalindromeString.java) | `level` | Yes | Compare opposite ends |
| [Largest and smallest words](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/StringProblems/LargestAndSmallestWord.java) | `I love programming` | `programming` and `I` | Track two word lengths |
| [Anagrams](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/StringProblems/AnagramStrings.java) | `listen`, `silent` | Yes | Compare character counts |
| [Pangram](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/StringProblems/PangramString.java) | `the quick brown fox jumps over the lazy dog` | Yes | Check all 26 letters |

### Two-dimensional arrays

Use the same matrix for all five exercises. First predict each result, then compare your reasoning with the linked implementation.

```java
int[][] values = {
    {2, 4, 7},
    {0, 9, 5}
};
```

| Open the Java file | Expected result | What to watch for |
| --- | --- | --- |
| [Sum of elements](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/twoDimensitionalArray/SumOfArray.java) | `27` | The first row sums to 13 and the second to 14. |
| [Largest element](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/twoDimensitionalArray/LargestElement.java) | `9` | Try an all-negative matrix to check your starting value. |
| [Smallest element](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/twoDimensitionalArray/SmallestElement.java) | `0` | Try an all-positive matrix to expose an incorrect initial minimum. |
| [Odd and even counts](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/twoDimensitionalArray/CountOfOddAndEvenNumbers.java) | 3 odd, 3 even | Zero is even. Both counts together must equal 6. |
| [Prime count](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/twoDimensitionalArray/PrimeNumbersInArrays.java) | 3 primes | The primes are 2, 7 and 5. Zero is neither prime nor composite. |

**Try a variation** — Return one sum per row. If you get `[13, 27]` instead of `[13, 14]`, check where you reset your running total.

### Collections

Suppose students submit the words `java`, `sql`, `java`, `git` in that order. Pick a collection based on what the program must remember.

| Requirement | Package | Java type to try | Expected behavior |
| --- | --- | --- | --- |
| Keep every submission in order | [List](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/collectionFramework/list) | `ArrayList` | Four entries, including both copies of `java` |
| Keep only distinct words | [Set](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/collectionFramework/set) | `HashSet` | Three unique words, with no guaranteed iteration order |
| Count submissions per word | [Map](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/collectionFramework/maps) | `HashMap` | `java` appears twice, `sql` and `git` once each |
| Process the earliest submission first | [Queue](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/collectionFramework/queue) | `ArrayDeque` with `offer` and `poll` | The first two removals return `java` and `sql` |

[Continue with the list assignment](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/collectionFramework/listAssignment1)

### Numbers, arrays, searching and sorting

These practice prompts connect the topics. Start with the example, then change the input to test the same idea under a different condition.

| Topic | Try this | Expected result | Next test |
| --- | --- | --- | --- |
| [Numbers](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/numberPrograms) | Find the integer square root of `28`. | `5`, since 25 ≤ 28 < 36 | Try `0` and the perfect square `49`. |
| [Arrays](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/arrayProblems) | Find the value that appears once in `[4, 2, 4, 7, 2]`. All other values appear twice. | `7` | Would the same approach work if one value appeared three times? |
| [Searching](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/searching) | Find `11` in `[2, 5, 8, 11, 14]` using binary search. | Index `3`, counting from zero | Search for `6` and return `-1` if missing. |
| [Sorting](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src/sorting) | Sort `[5, -1, 3, 5, 0]` in ascending order. | `[-1, 0, 3, 5, 5]` | Try an already sorted array and an array of equal values. |

## Run a program

Install a Java Development Kit (JDK) first. JDK 21 is a good choice for practice. Run `java -version` and `javac -version` in a terminal to check the installation.

Choose **one** of the following options. The examples use the existing [anagram program](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/StringProblems/AnagramStrings.java).

### Option A · Eclipse

1. On the repository page, select **Code → Download ZIP** and extract the archive.
2. In Eclipse, select **File → Import → General → Existing Projects into Workspace**.
3. For **Select root directory**, choose the extracted folder containing `.project`. Select the project and click **Finish**.
4. In **Package Explorer**, open **src → StringProblems → AnagramStrings.java**.
5. Right-click the file and select **Run As → Java Application**.
6. Click inside **Console**. Enter `listen`, press Enter, then enter `silent` and press Enter again.

### Option B · Terminal

If you have Git installed, clone the repository once. If you downloaded the ZIP, open a terminal in the extracted folder containing `src` and skip these first two commands.

```sh
git clone https://github.com/vinay6697/Java-Programming-Practice.git
cd Java-Programming-Practice
```

Compile and run the program from the repository root.

```sh
javac -d out src/StringProblems/AnagramStrings.java
java -cp out StringProblems.AnagramStrings
```

The compiler writes class files under `out`. The Java launcher looks there because of `-cp out`. The name `StringProblems.AnagramStrings` combines the package and the class. Keep the capitalization exactly as shown.

Enter one string per line. Here is a sample session.

```text
Enter the First String
listen
Enter the second String
silent
Strings are anagram
```

To run another exercise, open a file containing `public static void main`. Use its path in the compile command and its package and class name in the run command. Recompile after editing the source.

## Understand the anagram program

**Can you tell whether two strings are anagrams without sorting them?** Two strings are anagrams if each character occurs the same number of times in both. Try the examples below before opening [AnagramStrings.java](https://github.com/vinay6697/Java-Programming-Practice/blob/main/src/StringProblems/AnagramStrings.java).

### Test the boundaries

| First string | Second string | Expected result | What it checks |
| --- | --- | --- | --- |
| `listen` | `silent` | Yes | Different character order |
| `aabb` | `abab` | Yes | Matching repeated letters |
| `aabb` | `abbb` | No | Same letters, different counts |
| `Java` | `java` | No | Uppercase and lowercase differ |
| `rail safety` | `fairy tales` | Yes | Both inputs contain one space |

<details>
<summary><strong>How the solution works and what it costs</strong></summary>

The program counts each character in two separate arrays of 128 counters, then compares matching positions. For example, the counter for `a` reaches 2 in `aabb` and 1 in `abbb`. That single difference rules out an anagram.

- **Input range** — Use ASCII characters only. Spaces and punctuation count. Characters outside ASCII can exceed the array bounds.
- **Time** — O(n + m) for strings of lengths n and m. Comparing the 128 counters takes a fixed number of steps at most.
- **Auxiliary space** — The counters use constant space. The current implementation also calls `toCharArray()`, so temporary character arrays take O(n + m) space overall.

**Follow-up exercise** — Use `charAt(i)` to read each character directly. Can you also replace the two counter arrays with one?

</details>

## Practice challenges

These extensions build on the repository exercises. Try them independently. Expand the hints only after writing down an approach and at least one test.

### 1. Find the first matching index

Given a sorted array, return the **first** index of a target or `-1` if it is missing. Aim for O(log n) time and O(1) extra space.

| Input | Target | Expected index |
| --- | ---: | ---: |
| `[1, 3, 3, 3, 8]` | 3 | 1 |
| `[2, 2, 2]` | 2 | 0 |
| `[1, 4, 7]` | 5 | -1 |
| `[]` | 9 | -1 |

<details>
<summary>Hint and worked trace</summary>

A match gives you a possible answer. Save its index, then keep looking to the left. Use inclusive bounds and compute `mid = low + (high - low) / 2`.

| low | high | mid | Value | Action |
| ---: | ---: | ---: | ---: | --- |
| 0 | 4 | 2 | 3 | Save index 2 and set high to 1 |
| 0 | 1 | 0 | 1 | Set low to 1 |
| 1 | 1 | 1 | 3 | Save index 1 and set high to 0 |

Now low exceeds high. Return the saved index, `1`. Start the saved index at `-1` so a missing target needs no special case.

**Why sorted input matters** — When the middle value is smaller than the target, every value to its left is also smaller. Without that guarantee you could discard a valid answer.

</details>

### 2. Merge two sorted lists of scores

Merge `[2, 4, 4, 9]` and `[1, 4, 7]` into `[1, 2, 4, 4, 4, 7, 9]` without sorting the combined result. Preserve all duplicates. Test one empty input and two empty inputs.

<details>
<summary>Hint and complexity target</summary>

Keep one index per input. Copy the smaller current value and advance only its index. When the values are equal, take the left one first. When one input ends, copy the rest of the other. Each element is copied once, so the work is O(n + m). The output needs n + m slots. The indexes use constant extra space.

</details>

## Complexity guide

**Time complexity** describes how the work grows with the input. **Auxiliary space** describes the temporary memory your algorithm needs. Use the examples below to practice explaining both.

| Approach | Time | Extra space | Reason |
| --- | --- | --- | --- |
| Count even values in an array | O(n) | O(1) | One visit per value and a counter |
| Visit an r by c rectangular matrix | O(r × c) for positive dimensions | O(1) for traversal | Each row contains c values |
| Iterative binary search | O(log n) | O(1) | Each comparison removes about half the remaining candidates |
| Standard array merge sort with a shared buffer | O(n log n) | O(n) | Each level merges n values across roughly log n levels |

**Interview question** — Would you sort a large unsorted array just to find one value? A single linear scan takes O(n). Sorting first usually costs O(n log n) with merge sort. If the same data will be searched many times, that one-time sorting cost may be worthwhile.

## Troubleshooting

| Symptom | What to check first |
| --- | --- |
| `javac` is not recognized | Confirm a JDK is installed, add its `bin` directory to PATH and reopen the terminal. |
| The compiler cannot find the file | Check your current folder. For the repository commands, you should see `src` and `docs` there. |
| Java cannot find the main class | Recompile, check `-cp out` and match the package capitalization. |
| The console seems stuck | Look for an input prompt. The anagram program waits for two separate lines. |
| `ArrayIndexOutOfBoundsException` | Check the failing line. The final valid index is `length - 1`. For the anagram example, also check for non-ASCII input. |
| A maximum is wrong for negative inputs | For a nonempty array, start with its first element. Decide how to handle an empty input separately. |
| An average loses its decimal part | Convert one operand to `double` before dividing. |

## Practice checklist

Copy this checklist into your notes for each new problem.

- [ ] I can explain the input, output and constraints in my own words.
- [ ] I predicted a result on paper before running any code.
- [ ] I wrote an independent solution and checked a typical case.
- [ ] I tested the smallest valid input and a case likely to break my logic.
- [ ] I compared approaches and can explain the time and space costs.
- [ ] I changed one requirement and adapted my solution.

## Found a mistake?

[Open an issue](https://github.com/vinay6697/Java-Programming-Practice/issues) with the file name, the smallest input that reproduces the problem, the expected result and the actual output. If you have a simpler approach, include a short explanation of why it works.

[Back to the topic index](#browse-by-topic) · [Browse all questions](https://github.com/vinay6697/Java-Programming-Practice/tree/main/docs) · [Browse all solutions](https://github.com/vinay6697/Java-Programming-Practice/tree/main/src)

---

**Vinay Kumar R** · [GitHub](https://github.com/vinay6697) · [LinkedIn](https://www.linkedin.com/in/vinay-kumar-r/) · [LeetCode](https://leetcode.com/u/vinay6697/)
