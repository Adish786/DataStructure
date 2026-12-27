package com.datastructure.interview2026;

import java.util.HashMap;

public class LongestUniqueSubstringLength {

    public static int longestUniqueSubstringLength(String s) {
        if (s == null || s.length() == 0) return 0;

        HashMap<Character, Integer> map = new HashMap<>();
        int maxLen = 0;
        int start = 0; // left pointer of window

        for (int end = 0; end < s.length(); end++) {
            char c = s.charAt(end);
            // If char exists and its index is within current window, move start
            if (map.containsKey(c) && map.get(c) >= start) {
                start = map.get(c) + 1;
            }
            map.put(c, end);
            maxLen = Math.max(maxLen, end - start + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        String testString = "abcabcbb";
        int length = longestUniqueSubstringLength(testString);
        System.out.println("Length of the longest substring without repeating characters: " + length);
    }

}
