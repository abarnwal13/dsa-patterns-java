package com.barnwalbuilds.dsa.slidingwindow;

import java.util.HashMap;
import java.util.Map;

/**
 * Longest substring without repeating characters (LeetCode 3).
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 *
 * Clarifying questions:
 * 1. Substring must be continuous? Yes.
 * 2. Return length or substring? Length only.
 *
 * Pattern signal: longest/shortest contiguous segment where a
 * condition must hold while expanding — here, "no character repeats".
 * Expand right, shrink left only when the condition breaks.
 * Each index enters and leaves the window at most once: O(n) time.
 */
public final class LongestSubstringWithoutRepeating {

    private LongestSubstringWithoutRepeating() {
    }

    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            Integer prev = lastSeen.get(c);
            if (prev != null && prev >= left) {
                left = prev + 1; // jump past the earlier copy
            }
            lastSeen.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
