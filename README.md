# DSA Patterns in Java

Data-structure and algorithm patterns, explained simply with runnable
Java code. One pattern per package, one problem per class, tests you
can run without any framework.

Videos: [DSA Patterns in Java playlist](https://www.youtube.com/playlist?list=PLdZFwtmkYYl0)
Channel: https://www.youtube.com/@barnwalbuilds

## Prerequisites

Java 21 (JDK). No build tool or external dependencies needed.

## Clone and run

```bash
git clone https://github.com/abarnwal13/dsa-patterns-java.git
cd dsa-patterns-java
mkdir -p target/classes
javac -d target/classes $(find src -name '*.java')
java -cp target/classes com.barnwalbuilds.dsa.slidingwindow.SlidingWindowTest
java -cp target/classes com.barnwalbuilds.dsa.twopointers.MoveZeroesTest
java -cp target/classes com.barnwalbuilds.dsa.twopointers.ContainerWithMostWaterTest
java -cp target/classes com.barnwalbuilds.dsa.hashmap.TwoSumTest
java -cp target/classes com.barnwalbuilds.dsa.hashmap.ValidAnagramTest
java -cp target/classes com.barnwalbuilds.dsa.hashmap.GroupAnagramsTest
java -cp target/classes com.barnwalbuilds.dsa.hashmap.LongestConsecutiveSequenceTest
```

Expected output:

```text
PASS abcabcbb -> 3
PASS bbbbb -> 1
PASS pwwkew -> 3
PASS empty -> 0
PASS ABAB k=2 -> 4
PASS AABABBA k=1 -> 4
PASS AAAA k=0 -> 4
PASS [4,7,2,9,5,8] k=3 -> 22
PASS negatives [-1,-2,-3] k=2 -> -3
PASS k=length [1,2,3] k=3 -> 6
All 10 tests passed.
PASS swap [4, 7, 9, 3, 0, 0]
PASS write/read [4, 7, 9, 3, 0, 0]
PASS swap [5, 6, 0, 0]
PASS write/read [5, 6, 0, 0]
PASS swap [8, 2, 5]
PASS write/read [8, 2, 5]
PASS swap [0, 0, 0]
PASS write/read [0, 0, 0]
PASS swap [-3, 4, -2, 0, 0]
PASS write/read [-3, 4, -2, 0, 0]
PASS swap []
PASS write/read []
All 12 MoveZeroes tests passed.
PASS [4, 9, 2, 7, 5] -> 16
PASS [1, 8, 6, 2, 5, 4, 8, 3, 7] -> 49
PASS [1, 1] -> 1
PASS [5] -> 0
PASS [] -> 0
All 5 ContainerWithMostWater tests passed.
PASS [4, 7, 11, 15] target 18 -> [1, 2]
PASS [3, 3] target 6 -> [0, 1]
PASS [6, 3, 9] target 12 -> [1, 2]
PASS [-4, 7, 2] target 3 -> [0, 1]
All 4 TwoSum tests passed.
PASS listen / silent -> true
PASS aacc / ccac -> false
PASS anagram / nagaram -> true
PASS rat / car -> false
PASS  /  -> true
All 5 ValidAnagram tests passed.
PASS [eat, tea, tan, ate, nat, bat] -> 3 groups
PASS [] -> 1 group
PASS [a] -> 1 group
PASS [listen, silent, hello] -> 2 groups
All 4 GroupAnagrams tests passed.
PASS [100, 4, 200, 1, 3, 2] -> 4
PASS [0, 3, 7, 2, 5, 8, 4, 6, 0, 1] -> 9
PASS [9, 9, 9, 10, 11, 12] -> 4
PASS [] -> 0
All 4 LongestConsecutiveSequence tests passed.
```

## Patterns

Sliding window is one type of two pointers. It has its own package
because left and right form one continuous window, and that window is
the current answer candidate. Other two-pointer problems stay in
`twopointers` when left and right do different jobs, such as left
waiting at a zero and right searching for a non-zero number.

### Sliding window (`slidingwindow`)

Pattern signals — reach for a sliding window when you see:

- A **contiguous** subarray or substring (not a subsequence).
- "Longest / shortest / maximum" segment where a condition must hold.
- A fixed size `k` window over an array or string.
- Brute force would re-scan overlapping segments again and again.

Core idea: expand the right edge, shrink the left edge only when the
condition breaks. Each element enters and leaves once, so O(n) time.

| Problem | Class | Key idea |
|---|---|---|
| Longest substring without repeating ([LeetCode 3](https://leetcode.com/problems/longest-substring-without-repeating-characters/)) | `LongestSubstringWithoutRepeating` | Last-seen index map, jump left past the repeat |
| Longest repeating character replacement ([LeetCode 424](https://leetcode.com/problems/longest-repeating-character-replacement/)) | `CharacterReplacement` | Valid when `length - maxFreq <= k`; maxFreq never decreases |
| Maximum sum subarray of size k | `MaximumSumSubarraySizeK` | Fixed window: add entering, subtract leaving |

### Two pointers (`twopointers`)

Pattern signals — reach for two pointers when:

- Two indexes need to move based on a clear condition.
- Left and right start from both ends and move toward each other.
- Or left waits at one position while right searches forward.

| Problem | Class | Key idea |
|---|---|---|
| Container with most water ([LeetCode 11](https://leetcode.com/problems/container-with-most-water/)) | `ContainerWithMostWater` | Area is width x shorter height; move shorter pointer |
| Move zeroes ([LeetCode 283](https://leetcode.com/problems/move-zeroes/)) | `MoveZeroes` | Swap approach and cleaner write/read approach |

### Hash map (`hashmap`)

Pattern signals — reach for a hash map when:

- You need to remember a value and something about it, such as its index.
- You can calculate the partner value you need.
- Checking earlier elements again and again would make brute force O(n^2).

| Problem | Class | Key idea |
|---|---|---|
| Two sum ([LeetCode 1](https://leetcode.com/problems/two-sum/)) | `TwoSum` | Store seen number -> index; check `target - num` before inserting |
| Valid anagram ([LeetCode 242](https://leetcode.com/problems/valid-anagram/)) | `ValidAnagram` | Count letters in `s`, count down with `t`; missing or zero count means false |
| Group anagrams ([LeetCode 49](https://leetcode.com/problems/group-anagrams/)) | `GroupAnagrams` | Sorted letters are group key; map key -> list of original words |
| Longest consecutive sequence ([LeetCode 128](https://leetcode.com/problems/longest-consecutive-sequence/)) | `LongestConsecutiveSequence` | Set lookup; count only when previous number is missing |

More patterns land here as their videos publish. Corrections are
pinned, not hidden.

