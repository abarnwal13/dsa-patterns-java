package com.barnwalbuilds.dsa.slidingwindow;

/**
 * Maximum sum of any subarray of exactly k elements (fixed-size window).
 *
 * Clarifying questions:
 * 1. Window length exactly k? Yes.
 * 2. Negative numbers allowed? Yes.
 *
 * Pattern signal: fixed length k, contiguous, optimize a sum.
 * Build the first window, then slide: add the entering element,
 * subtract the leaving one. O(n) time, O(1) extra space.
 * Works with negative numbers because we never shrink the window.
 */
public final class MaximumSumSubarraySizeK {

    private MaximumSumSubarraySizeK() {
    }

    public static long maxSumFixedWindow(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("k must be between 1 and nums.length");
        }
        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        long best = windowSum;
        for (int right = k; right < nums.length; right++) {
            windowSum += nums[right] - nums[right - k];
            best = Math.max(best, windowSum);
        }
        return best;
    }
}
