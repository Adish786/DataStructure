package com.datastructure.Pattern.SlidingWindows;

import java.util.Arrays;

public class PermutationInString {
    public boolean checkInclusion(String s1, String s2) {
        int[] s1Count = new int[26];
        int[] windowCount = new int[26];
        for (char c : s1.toCharArray()) s1Count[c - 'a']++;
        int left = 0, right = 0, k = s1.length();
        while (right < s2.length()) {
            windowCount[s2.charAt(right) - 'a']++;
            if (right - left + 1 > k) {
                windowCount[s2.charAt(left) - 'a']--;
                left++;
            }
            if (Arrays.equals(s1Count, windowCount)) return true;
            right++;
        }
        return false;
    }

    public static void main(String[] args) {
        PermutationInString pis = new PermutationInString();
        String s1 = "ab";
        String s2 = "eidbaooo";
        System.out.println(pis.checkInclusion(s1, s2)); // true
    }

}
