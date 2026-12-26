package com.barnwalbuilds.dsa.slidingwindow;

/**
 * Longest repeating character replacement (LeetCode 424).
 * https://leetcode.com/problems/longest-repeating-character-replacement/
 *
 * Clarifying questions:
 * 1. At most k replacements, or exactly k? At most k.
 * 2. Letters are uppercase only? Yes.
 *
 * Why this logic, in simple words:
 * Keep one window. Inside the window, keep the most frequent
 * character. Replace every other character. If replacements
 * needed are more than k, shrink from the left.
 *
 * maxFreq never decreases on shrink. Why? We only want a window
 * longer than best. Longer needs a bigger maxFreq than before.
 * Shrinking cannot create a bigger maxFreq. Only expanding right
 * can. So we update maxFreq only when right moves.
 *
 * Time O(n). Extra space O(1) for 26 uppercase letters.
 */
public final class CharacterReplacement {

    private CharacterReplacement() {
    }

    public static int characterReplacement(String s, int k) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        int[] freq = new int[26];
        int left = 0;
        int maxFreq = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            maxFreq = Math.max(maxFreq, ++freq[s.charAt(right) - 'A']);
            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
