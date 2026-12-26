package com.barnwalbuilds.dsa.twopointers;

import java.util.Arrays;

/** Plain-main tests: no test framework needed to verify the examples. */
public final class MoveZeroesTest {

    private static int passed = 0;

    public static void main(String[] args) {
        checkBoth(new int[]{4, 0, 7, 0, 9, 3}, new int[]{4, 7, 9, 3, 0, 0});
        checkBoth(new int[]{0, 0, 5, 6}, new int[]{5, 6, 0, 0});
        checkBoth(new int[]{8, 2, 5}, new int[]{8, 2, 5});
        checkBoth(new int[]{0, 0, 0}, new int[]{0, 0, 0});
        checkBoth(new int[]{-3, 0, 4, 0, -2}, new int[]{-3, 4, -2, 0, 0});
        checkBoth(new int[]{}, new int[]{});

        System.out.println("All " + passed + " MoveZeroes tests passed.");
    }

    private static void checkBoth(int[] input, int[] expected) {
        int[] swapNums = Arrays.copyOf(input, input.length);
        MoveZeroes.moveZeroesSwap(swapNums);
        check("swap", swapNums, expected);

        int[] writeReadNums = Arrays.copyOf(input, input.length);
        MoveZeroes.moveZeroesWriteRead(writeReadNums);
        check("write/read", writeReadNums, expected);
    }

    private static void check(String approach, int[] nums, int[] expected) {
        if (!Arrays.equals(nums, expected)) {
            throw new AssertionError(
                    approach + ": expected " + Arrays.toString(expected)
                            + " but got " + Arrays.toString(nums));
        }
        passed++;
        System.out.println("PASS " + approach + " " + Arrays.toString(nums));
    }
}
