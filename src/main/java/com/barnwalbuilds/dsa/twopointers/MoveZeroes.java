package com.barnwalbuilds.dsa.twopointers;

/**
 * Move zeroes (LeetCode 283).
 * https://leetcode.com/problems/move-zeroes/
 *
 * Clarifying questions:
 * 1. Keep order of non-zero numbers? Yes.
 * 2. Negative numbers are non-zero, keep them in front? Yes.
 *
 * WHY:
 * We need to move all zeroes to the end.
 * That means all non-zero numbers should come to the front.
 * Order of non-zero numbers should stay the same.
 *
 * Approach 1: Swap
 * left = position of zero that needs to be replaced.
 * right = moves forward to find next non-zero number.
 *
 * If both left and right point to non-zero numbers, move both forward.
 * Left stops when it finds zero.
 * Right keeps moving until it finds non-zero number.
 * Swap zero at left with non-zero number at right.
 * Then left moves forward to find next zero.
 *
 * Example:
 * [4, 0, 7, 0, 9, 3]
 * left and right both see 4, so move both.
 * Left stops at index 1 because value is 0.
 * Right finds 7 at index 2. Swap: [4, 7, 0, 0, 9, 3].
 * Left stops at index 2 because value is 0.
 * Right finds 9 at index 4. Swap: [4, 7, 9, 0, 0, 3].
 * Left stops at index 3 because value is 0.
 * Right finds 3 at index 5. Swap: [4, 7, 9, 3, 0, 0].
 *
 * Approach 2: Write and read
 * read = checks every number.
 * write = next place where non-zero number should go.
 *
 * If read finds non-zero number, copy it to write place.
 * Then move write.
 * If read finds zero, skip it.
 * After reading all numbers, fill remaining places with zero.
 *
 * Example:
 * [4, 0, 7, 0, 9, 3]
 * read finds 4, write it at index 0. write becomes 1.
 * read finds 0, skip.
 * read finds 7, write it at index 1. write becomes 2.
 * read finds 0, skip.
 * read finds 9, write it at index 2. write becomes 3.
 * read finds 3, write it at index 3. write becomes 4.
 * Now array front part is [4, 7, 9, 3].
 * Fill index 4 and 5 with zero: [4, 7, 9, 3, 0, 0].
 *
 * Approach 2 is cleaner because there is no swap.
 * Same write/read logic also solves Remove Element.
 *
 * Brute force:
 * Create new array, copy non-zero numbers, then fill zeroes.
 * Time O(n), space O(n).
 *
 * Better:
 * Two pointers in same array.
 * Time O(n), space O(1).
 */
public final class MoveZeroes {

    private MoveZeroes() {
    }

    public static void moveZeroes(int[] nums) {
        moveZeroesWriteRead(nums);
    }

    public static void moveZeroesSwap(int[] nums) {
        int left = 0;
        int right = 0;

        while (right < nums.length) {
            if (nums[left] != 0 && nums[right] != 0) {
                left++;
                right++;
            } else if (nums[left] == 0 && nums[right] != 0) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
                right++;
            } else {
                right++;
            }
        }

    }

    public static void moveZeroesWriteRead(int[] nums) {
        int write = 0;

        for (int read = 0; read < nums.length; read++) {
            if (nums[read] != 0) {
                nums[write] = nums[read];
                write++;
            }
        }


        while (write < nums.length) {
            nums[write] = 0;
            write++;
        }

    }
}
