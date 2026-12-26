package com.barnwalbuilds.dsa.twopointers;

/**
 * Container with most water (LeetCode 11).
 * https://leetcode.com/problems/container-with-most-water/
 *
 * Clarifying questions:
 * 1. Maximum area of one container, or total trapped water? One container.
 * 2. Water height decided by shorter line? Yes.
 *
 * WHY:
 * We need maximum water area between two lines.
 * Area = width x shorter height.
 * Width = right index - left index.
 * Shorter height decides water level because water will flow out
 * above shorter line.
 *
 * Start with left at first line and right at last line.
 * This gives maximum width.
 * Calculate area and save best area.
 *
 * Then move shorter pointer.
 * Why?
 * If we move taller pointer, width becomes smaller.
 * Shorter height stays same, so area cannot become bigger.
 * If we move shorter pointer, width becomes smaller, but we may
 * find taller line. That gives chance for bigger area.
 *
 * Example:
 * height = [4, 9, 2, 7, 5]
 * left=0 height=4, right=4 height=5
 * width=4, shorter height=4, area=16. Move left because 4 is shorter.
 * left=1 height=9, right=4 height=5
 * width=3, shorter height=5, area=15. Move right because 5 is shorter.
 * left=1 height=9, right=3 height=7
 * width=2, shorter height=7, area=14. Move right because 7 is shorter.
 * left=1 height=9, right=2 height=2
 * width=1, shorter height=2, area=2. Move right because 2 is shorter.
 * Best area = 16.
 *
 * Variants:
 * If question asks return best left and right indexes, save indexes
 * when best area changes.
 * If question asks return width and height also, save width and
 * shorter height with best area.
 * If question asks total trapped water, that is different problem.
 * Do not use this logic for total trapped water.
 *
 * Brute force:
 * Check every pair of lines.
 * Time O(n^2), space O(1).
 *
 * Better:
 * Two pointers from both ends. Move shorter pointer.
 * Time O(n), space O(1).
 */
public final class ContainerWithMostWater {

    private ContainerWithMostWater() {
    }

    public static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int best = 0;

        while (left < right) {
            int width = right - left;
            int waterHeight = Math.min(height[left], height[right]);
            int area = width * waterHeight;
            best = Math.max(best, area);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return best;
    }
}
