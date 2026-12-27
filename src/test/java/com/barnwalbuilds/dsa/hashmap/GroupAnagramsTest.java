package com.barnwalbuilds.dsa.hashmap;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GroupAnagramsTest {

    public static void main(String[] args) {
        GroupAnagrams solution = new GroupAnagrams();
        int passed = 0;

        passed += check(solution,
                new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}, 3);
        passed += check(solution, new String[]{""}, 1);
        passed += check(solution, new String[]{"a"}, 1);
        passed += check(solution, new String[]{"listen", "silent", "hello"}, 2);

        System.out.println("All " + passed + " GroupAnagrams tests passed.");
    }

    private static int check(GroupAnagrams solution, String[] strs, int expectedGroups) {
        List<List<String>> actual = solution.groupAnagrams(strs);
        Set<String> seen = new HashSet<>();
        for (List<String> group : actual) {
            seen.addAll(group);
        }
        if (actual.size() != expectedGroups || seen.size() != strs.length) {
            throw new AssertionError("Expected " + expectedGroups + " groups but got " + actual);
        }
        System.out.println("PASS " + List.of(strs) + " -> " + actual);
        return 1;
    }
}
