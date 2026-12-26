package com.barnwalbuilds.dsa.slidingwindow;

/** Plain-main tests: no test framework needed to verify the examples. */
public final class SlidingWindowTest {

    private static int passed = 0;

    public static void main(String[] args) {
        // Longest substring without repeating characters
        check("abcabcbb", 3, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("abcabcbb"));
        check("bbbbb", 1, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("bbbbb"));
        check("pwwkew", 3, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("pwwkew"));
        check("empty", 0, LongestSubstringWithoutRepeating.lengthOfLongestSubstring(""));

        // Character replacement
        check("ABAB k=2", 4, CharacterReplacement.characterReplacement("ABAB", 2));
        check("AABABBA k=1", 4, CharacterReplacement.characterReplacement("AABABBA", 1));
        check("AAAA k=0", 4, CharacterReplacement.characterReplacement("AAAA", 0));

        // Maximum sum subarray of size k
        check("[4,7,2,9,5,8] k=3", 22, MaximumSumSubarraySizeK.maxSumFixedWindow(new int[]{4, 7, 2, 9, 5, 8}, 3));
        check("negatives [-1,-2,-3] k=2", -3, MaximumSumSubarraySizeK.maxSumFixedWindow(new int[]{-1, -2, -3}, 2));
        check("k=length [1,2,3] k=3", 6, MaximumSumSubarraySizeK.maxSumFixedWindow(new int[]{1, 2, 3}, 3));

        System.out.println("All " + passed + " tests passed.");
    }

    private static void check(String name, long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError(name + ": expected " + expected + " but got " + actual);
        }
        passed++;
        System.out.println("PASS " + name + " -> " + actual);
    }
}
