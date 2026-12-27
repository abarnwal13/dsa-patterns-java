package com.barnwalbuilds.dsa.hashmap;

public class ValidAnagramTest {

    public static void main(String[] args) {
        ValidAnagram solution = new ValidAnagram();
        int passed = 0;

        passed += check(solution, "listen", "silent", true);
        passed += check(solution, "aacc", "ccac", false);
        passed += check(solution, "anagram", "nagaram", true);
        passed += check(solution, "rat", "car", false);
        passed += check(solution, "", "", true);

        System.out.println("All " + passed + " ValidAnagram tests passed.");
    }

    private static int check(ValidAnagram solution, String s, String t, boolean expected) {
        boolean actual = solution.isAnagram(s, t);
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + " for " + s + " / " + t
                    + " but got " + actual);
        }
        System.out.println("PASS " + s + " / " + t + " -> " + actual);
        return 1;
    }
}
