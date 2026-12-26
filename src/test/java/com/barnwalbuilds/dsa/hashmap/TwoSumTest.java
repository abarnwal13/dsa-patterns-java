package com.barnwalbuilds.dsa.hashmap;

import java.util.Arrays;

public class TwoSumTest {

    public static void main(String[] args) {
        TwoSum solution = new TwoSum();
        int passed = 0;

        passed += check(solution, new int[]{4, 7, 11, 15}, 18, new int[]{1, 2});
        passed += check(solution, new int[]{3, 3}, 6, new int[]{0, 1});
        passed += check(solution, new int[]{6, 3, 9}, 12, new int[]{1, 2});
        passed += check(solution, new int[]{-4, 7, 2}, 3, new int[]{0, 1});

        System.out.println("All " + passed + " TwoSum tests passed.");
    }

    private static int check(TwoSum solution, int[] nums, int target, int[] expected) {
        int[] actual = solution.twoSum(nums, target);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError("Expected " + Arrays.toString(expected)
                    + " but got " + Arrays.toString(actual));
        }
        System.out.println("PASS " + Arrays.toString(nums) + " target " + target
                + " -> " + Arrays.toString(actual));
        return 1;
    }
}
