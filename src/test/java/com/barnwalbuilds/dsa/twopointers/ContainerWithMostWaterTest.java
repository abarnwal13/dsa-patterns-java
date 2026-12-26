package com.barnwalbuilds.dsa.twopointers;

import java.util.Arrays;

/** Plain-main tests: no test framework needed to verify the examples. */
public final class ContainerWithMostWaterTest {

    private static int passed = 0;

    public static void main(String[] args) {
        check(new int[]{4, 9, 2, 7, 5}, 16);
        check(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}, 49);
        check(new int[]{1, 1}, 1);
        check(new int[]{5}, 0);
        check(new int[]{}, 0);

        System.out.println("All " + passed + " ContainerWithMostWater tests passed.");
    }

    private static void check(int[] height, int expected) {
        int actual = ContainerWithMostWater.maxArea(height);
        if (actual != expected) {
            throw new AssertionError(
                    Arrays.toString(height) + ": expected " + expected + " but got " + actual);
        }
        passed++;
        System.out.println("PASS " + Arrays.toString(height) + " -> " + actual);
    }
}
