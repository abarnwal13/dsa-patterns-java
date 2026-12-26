package com.barnwalbuilds.dsa.hashmap;

import java.util.HashMap;
import java.util.Map;

/**
 * Two Sum (LeetCode 1)
 * https://leetcode.com/problems/two-sum/
 *
 * Clarifying questions:
 * - Return indexes or values? Indexes.
 * - Can the same element be used twice? No.
 * - Is exactly one answer guaranteed? Yes, in LeetCode version.
 * - Can numbers repeat? Yes. Example [3, 3], target 6 -> [0, 1].
 *
 * WHY:
 * We need to return indexes, so set is not enough.
 * Set can tell number exists, but it cannot tell its index.
 *
 * Map key = number we have seen.
 * Map value = index of that number.
 *
 * At current number num, partner needed is target - num.
 * Example target 18, num 7, needed 11.
 * If 11 is already in map, answer is index of 11 and current index.
 *
 * Check map before inserting current number.
 * If we insert first, same element can pair with itself.
 * Example [6, 3], target 12: num 6, needed 6.
 * Insert first would wrongly return [0, 0].
 * Correct answer needs two different elements.
 *
 * Example [4, 7, 11, 15], target 18:
 * i=0, num=4, needed=14, not in map, store 4 -> 0
 * i=1, num=7, needed=11, not in map, store 7 -> 1
 * i=2, num=11, needed=7, found at index 1, return [1, 2]
 *
 * Time: O(n), one pass.
 * Space: O(n), map can store every number.
 */
public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        int[] result = new int[2];

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int needed = target - num;

            if (indexMap.containsKey(needed)) {
                result[0] = indexMap.get(needed);
                result[1] = i;
                break;
            }

            indexMap.putIfAbsent(num, i);
        }

        return result;
    }
}
