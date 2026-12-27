package com.barnwalbuilds.dsa.hashmap;

import java.util.HashSet;
import java.util.Set;

/**
 * Longest Consecutive Sequence (LeetCode 128)
 * https://leetcode.com/problems/longest-consecutive-sequence/
 *
 * Clarifying questions:
 * - Numbers can come in any order? Yes.
 * - Duplicate numbers can come? Yes. Duplicate should count only once.
 * - Negative numbers can come? Yes.
 * - Return length or sequence? Length only.
 * - Expected time? O(n), so sorting is not allowed.
 *
 * WHY:
 * Put all numbers in set.
 * Set removes duplicates and tells quickly if number exists.
 *
 * Start counting only from starting number of sequence.
 * Starting number means previous number does not exist.
 * Example sequence 9, 10, 11, 12:
 * 9 is start because 8 is missing.
 * 10 is not start because 9 exists.
 * 11 is not start because 10 exists.
 *
 * From start, keep moving to next number while set contains it.
 * Count length. Keep maximum length.
 *
 * Why O(n), not O(n^2):
 * Each sequence is counted only from its start.
 * Middle numbers do not start counting again.
 * Each number is visited once in counting.
 *
 * Iterate over set, not original array.
 * Duplicate start in array would count same sequence again and again.
 *
 * Example [100, 4, 200, 1, 3, 2]:
 * Set = {100, 4, 200, 1, 3, 2}
 * 1 is start because 0 missing. Count 1, 2, 3, 4 -> length 4.
 * 100 is start because 99 missing. Length 1.
 * 200 is start because 199 missing. Length 1.
 * Answer 4.
 *
 * Time: O(n).
 * Space: O(n), set stores numbers.
 */
public class LongestConsecutiveSequence {

    public int longestConsecutive(int[] nums) {
        Set<Integer> numbers = new HashSet<>();
        for (int n : nums) {
            numbers.add(n);
        }

        int result = 0;

        for (int cur : numbers) {
            if (!numbers.contains(cur - 1)) {
                int count = 0;
                int next = cur;

                while (numbers.contains(next)) {
                    next++;
                    count++;
                }

                result = Math.max(result, count);
            }
        }

        return result;
    }
}
