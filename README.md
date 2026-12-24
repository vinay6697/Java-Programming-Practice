# Java Programming Practice

[Problem statements & test cases](./docs/) · [Java solutions](./src/) · [Run an example](#run-an-example)

I use this repository to prepare for Java interviews. Each exercise gives me a chance to solve a problem, test the edge cases, and explain why the solution works.

## Browse by topic

Pick a question from the middle column, try it independently, then open the matching Java package to compare approaches.

| Topic | Practice material | Java solutions |
| --- | --- | --- |
| Arrays | [Array problems](./docs/01-Arrays/) | [Array operations and unique elements](./src/arrayProblems/) |
| Numbers | [Number problems](./docs/02-Number-Programs/) | [Number programs and square roots](./src/numberPrograms/) |
| Collections | [Collections exercises](./docs/03-Collections-Framework/) | [Lists, sets, maps and queues](./src/collectionFramework/) |
| Strings | [String problems](./docs/04-String-Programs/) | [Anagrams, pangrams and word processing](./src/StringProblems/) |
| Searching | [Search exercises](./docs/05-Searching-Algorithm's/) | [Searching algorithms, including binary search](./src/searching/) |
| Sorting | [Sorting exercises](./docs/06-Sorting-Algorithm's/) | [Sorting algorithms, including merge sort](./src/sorting/) |
| 2D arrays | [Matrix problems](./docs/07-Two%20Dimensional%20Arrays/) | [Sums, extrema and prime counts](./src/twoDimensitionalArray/) |

**Pattern printing** · [Star patterns](./src/patterns/) · [Number patterns](./src/numberpattern/) · [Hollow patterns](./src/hollow_patterns/)

## Run an example

**Can you tell whether two strings are anagrams without sorting them?** Two strings are anagrams if each character occurs the same number of times in both. Try the examples below before opening [AnagramStrings.java](./src/StringProblems/AnagramStrings.java).

With Git and a JDK installed, run these commands in a terminal.

```sh
git clone https://github.com/vinay6697/Java-Programming-Practice.git
cd Java-Programming-Practice
javac -d out src/StringProblems/AnagramStrings.java
java -cp out StringProblems.AnagramStrings
```

Enter one string per line. Here is a sample session.

```text
Enter the First String
listen
Enter the second String
silent
Strings are anagram
```

**Using Eclipse?** Choose **File → Import → General → Existing Projects into Workspace**. Select the cloned repository, finish the import, then right-click `AnagramStrings.java` and choose **Run As → Java Application**.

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

---

**Vinay Kumar R** · [GitHub](https://github.com/vinay6697) · [LinkedIn](https://www.linkedin.com/in/vinay-kumar-r/) · [LeetCode](https://leetcode.com/u/vinay6697/)
