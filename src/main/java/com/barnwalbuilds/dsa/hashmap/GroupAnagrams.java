package com.barnwalbuilds.dsa.hashmap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Group Anagrams (LeetCode 49)
 * https://leetcode.com/problems/group-anagrams/
 *
 * Clarifying questions:
 * - Return groups in any order? Yes.
 * - Words inside one group in any order? Yes.
 * - Only lowercase English letters? LeetCode says yes.
 * - Empty string can come? Yes. Empty strings group together.
 *
 * WHY:
 * Anagram words use same letters, same number of times.
 * Order of letters is different.
 *
 * Sort letters of each word. Sorted word becomes group key.
 * "eat" -> "aet"
 * "tea" -> "aet"
 * "ate" -> "aet"
 * Same key means same group.
 *
 * Map key = sorted letters.
 * Map value = list of original words with those letters.
 *
 * For each word, make key, get list for key, add original word.
 * If list does not exist, create empty list first.
 *
 * Example ["eat", "tea", "tan", "ate", "nat", "bat"]:
 * "aet" -> ["eat", "tea", "ate"]
 * "ant" -> ["tan", "nat"]
 * "abt" -> ["bat"]
 *
 * Time: O(n * k log k), n words, each word length k sorted.
 * Space: O(n * k), map stores all words.
 */
public class GroupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> keyToStrings = new HashMap<>();

        for (String s : strs) {
            String key = getKey(s);
            keyToStrings.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(keyToStrings.values());
    }

    private String getKey(String s) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
