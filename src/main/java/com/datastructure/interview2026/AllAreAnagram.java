package com.datastructure.interview2026;

import java.util.*;

public class AllAreAnagram {
    static boolean allAreAnagrams(String[] arr) {
        if (arr.length < 2) return true;
        String first = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (!areAnagrams(first, arr[i])) return false;
        }
        return true;
    }
    private static boolean areAnagrams(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        int[] count = new int[256]; // Assuming ASCII
        for (char c : s1.toCharArray()) {
            count[c]++;
        }
        for (char c : s2.toCharArray()) {
            if (--count[c] < 0) return false;
        }
        return true;
}
  public  List<List<String>> groupAnagrams(String[] a) {
        Map<String,List<String>> m = new HashMap<>();
        for (String s : a) {
            char[] c = s.toCharArray();
            Arrays.sort(c);
            m.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(m.values());
    }

    public static void main(String[] args) {
        String[] testArray1 = {"listen", "silent", "enlist"};
        String[] testArray2 = {"hello", "world", "test"};
        System.out.println("All are anagrams (testArray1): " + allAreAnagrams(testArray1)); // true
        System.out.println("All are anagrams (testArray2): " + allAreAnagrams(testArray2)); // false
    }

}
