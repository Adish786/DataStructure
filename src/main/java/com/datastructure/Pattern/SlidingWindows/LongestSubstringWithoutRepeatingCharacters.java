package com.datastructure.Pattern.SlidingWindows;

public class LongestSubstringWithoutRepeatingCharacters {
    public  static int longestSubStringWithoutRepeatingCharacter(String s ){
        int windowStart = 0;
        int maxLength = 0;
        java.util.Map<Character, Integer> charIndexMap = new java.util.HashMap<>();

        for (int windowEnd = 0; windowEnd < s.length(); windowEnd++) {
            char rightChar = s.charAt(windowEnd);
            if (charIndexMap.containsKey(rightChar)) {
                windowStart = Math.max(windowStart, charIndexMap.get(rightChar) + 1);
            }
            charIndexMap.put(rightChar, windowEnd);
            maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
        }
        return maxLength;
    }
    public static void main(String[] args) {
        String s = "abcabcbb";
        int result = longestSubStringWithoutRepeatingCharacter(s);
        System.out.println("The length of the longest substring without repeating characters is: " + result);
    }

}
