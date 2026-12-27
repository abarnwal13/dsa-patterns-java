package com.barnwalbuilds.dsa.hashmap;

import java.util.HashMap;
import java.util.Map;

/**
 * Valid Anagram (LeetCode 242)
 * https://leetcode.com/problems/valid-anagram/
 *
 * Clarifying questions:
 * - Only lowercase English letters? LeetCode says yes.
 * - Can strings be empty? Yes. Two empty strings are anagrams.
 * - Same letter count matters, or only same letters? Count matters.
 *   "aacc" and "ccac" have same letters, but counts are different.
 *
 * WHY:
 * Anagram means both strings use same letters, same number of times.
 * Order can be different.
 *
 * First check length.
 * If lengths are different, letter counts cannot match.
 *
 * Map key = letter.
 * Map value = how many times letter is still available.
 *
 * Count up every letter in s.
 * Then read t one letter at a time and count down.
 *
 * If letter from t is not in map, t has extra letter. Return false.
 * If count is already 0, t uses that letter more times than s. Return false.
 * Otherwise reduce count by 1.
 *
 * Set is not enough because set only tells letter exists.
 * It does not tell how many times letter comes.
 *
 * Example s = "listen", t = "silent":
 * Count s: l=1, i=1, s=1, t=1, e=1, n=1
 * Read t and count down each letter to 0.
 * All letters match, return true.
 *
 * Example s = "aacc", t = "ccac":
 * Count s: a=2, c=2
 * Read t: c -> 1, c -> 0, a -> 1, next c count is 0.
 * t uses c 3 times, s has c only 2 times. Return false.
 *
 * Time: O(n), read both strings once.
 * Space: O(1) for lowercase English letters, map holds at most 26 letters.
 */
public class ValidAnagram {

    public boolean isAnagram(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> sCharCount = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            sCharCount.put(c, sCharCount.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);

            if (!sCharCount.containsKey(c)) {
                return false;
            }

            if (sCharCount.get(c) == 0) {
                return false;
            }

            sCharCount.put(c, sCharCount.get(c) - 1);
        }

        return true;
    }
}
