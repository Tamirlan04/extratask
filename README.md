Student: Kyzylov Tamirlan
Group: SE-2433
Teacher: Aidana Aidynkyzy

1. Introduction
For this assignment I had to choose one classic string algorithm and implement it from scratch in Java. I decided to use the Knuth-Morris-Pratt (KMP) algorithm.
The main goal of my implementation is to find all occurrences of a pattern inside a given text. On top of that, I added some basic testing code to see how KMP behaves on short, medium and longer strings, and then I analysed the time and space complexity.

2. Implementation Overview
The implementation is written in Java as a single class called Main. The heart of the solution is the function:
kmpSearch(String text, String pattern) - returns a list of starting indices (0-based) where the pattern appears in the text.
To make KMP work, I also implemented:
buildLPS(String pattern) - builds the LPS (Longest Prefix which is also Suffix) array for the pattern.
The LPS array is the key idea of KMP. For each position i in the pattern it stores the length of the longest proper prefix of pattern[0 - i] that is also a suffix of this substring. When there is a mismatch between text and pattern, I don’t restart from the beginning of the pattern. Instead, I look at lps[j - 1] (where j is the current length of the matched prefix) and continue the comparison from that position. This is what saves time and avoids re-checking characters.
In the main method I didn’t use user input. Instead, I created three fixed test cases so that it is easy to repeat and show the results:
one short string,
one medium-length string in natural language,
and one long synthetic string built by repeating a pattern many times.
Each test is executed by a helper method runTest(...) which calls kmpSearch, measures execution time using System.nanoTime(), prints the number of matches, and shows some of the positions.
The code is commented step by step so that it is clear what happens during LPS construction and during the matching process (when we move i and j, what happens on mismatch, etc.).

3. Testing and Results
I used three different examples to observe how KMP behaves on various string lengths.
Short test
Text: "ababcabcab"
Pattern: "abc"
In this case the pattern appears twice: at indices 2 and 5. This is a very small example, but it helps to check that the algorithm correctly finds multiple occurrences and that the result indices match what we expect by hand.
Medium test
Text: "the quick brown fox jumps over the lazy dog, the quick brown fox is very quick and clever"
Pattern: "quick brown fox"
Here the pattern appears twice in a more realistic sentence. The algorithm finds both positions. The measured time is basically 0 ms on my machine, which is expected because the input size is small. This test mainly shows that the algorithm works well on normal English text and on a longer pattern.
Long test
For the long test I generated the text programmatically:
Pattern: "abacaba"
Text: "abacaba" repeated 20,000 times, plus "xyzxyzxyz" at the end.
This gives a text of more than 140k characters and exactly 20,000 matches. This is not a “real-world” text, but it clearly stresses the algorithm: there are many repetitions and many matches. KMP handles this case easily - it goes through the text once and finishes in linear time. The runtime grows more or less proportionally to the text length, which matches the theoretical complexity.
All sample inputs and outputs from these runs are saved in the repository in a separate file (for example samples/sample_output.txt), so they can be checked again without rerunning the program.

4. Complexity Analysis
Let n be the length of the text and m be the length of the pattern.
Time complexity
KMP has two phases:
Preprocessing (buildLPS) - The buildLPS method scans the pattern once. On each mismatch it uses previously computed LPS values instead of going all the way back to the start. Each character of the pattern is processed a constant number of times, so this part runs in O(m) time.
Search (kmpSearch) - The search method scans the text using two indices: i over the text and j over the pattern. On a mismatch, we do not move i backwards; we update j using the LPS array. Because of this, each character of the text is also processed only a constant number of times. This part runs in O(n) time.
So the total running time of the algorithm is:
O(n + m)
which is much better than the naive O(n · m) worst case.
Space complexity
The extra memory used by KMP mainly comes from the LPS array, which has size m. In addition to that, the algorithm only uses a few integer variables. Ignoring the result list of matches, the extra space is:
O(m)
If we also count the list of occurrences, it takes O(k) space, where k is the number of matches.

5. Conclusion
In this work I implemented the Knuth-Morris-Pratt string matching algorithm in Java, tested it on three types of strings (short, medium and long), and looked at its performance. KMP turned out to be quite practical: once the LPS function is implemented correctly, the search itself is straightforward and runs very fast, even when the text is long and contains many repeated patterns.

