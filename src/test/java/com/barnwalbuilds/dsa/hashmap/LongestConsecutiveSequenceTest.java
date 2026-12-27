package com.barnwalbuilds.dsa.hashmap;

import java.util.Arrays;

public class LongestConsecutiveSequenceTest {

    public static void main(String[] args) {
        LongestConsecutiveSequence solution = new LongestConsecutiveSequence();
        int passed = 0;

        passed += check(solution, new int[]{100, 4, 200, 1, 3, 2}, 4);
        passed += check(solution, new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}, 9);
        passed += check(solution, new int[]{9, 9, 9, 10, 11, 12}, 4);
        passed += check(solution, new int[]{}, 0);

        System.out.println("All " + passed + " LongestConsecutiveSequence tests passed.");
    }

    private static int check(LongestConsecutiveSequence solution, int[] nums, int expected) {
        int actual = solution.longestConsecutive(nums);
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + " for " + Arrays.toString(nums)
                    + " but got " + actual);
        }
        System.out.println("PASS " + Arrays.toString(nums) + " -> " + actual);
        return 1;
    }
}
