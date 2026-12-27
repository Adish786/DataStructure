package com.datastructure.interview2026;

import java.util.HashMap;
import java.util.Map;

public class CheckPalindromePossibility {
  public  static boolean checkPalindromePossibility(String str) {
        // Create frequency array for 26 lowercase letters
        int[] freq = new int[26];
        // Count frequency of each character
        for (char c : str.toCharArray()) {
            freq[c - 'a']++;
        }
        // Count characters with odd frequency
        int oddCount = 0;
        for (int count : freq) {
            if (count % 2 != 0) {
                oddCount++;
            }
        }
        // Palindrome can be formed if at most 1 character has odd frequency
        return oddCount <= 1;
    }
    public static boolean checkPalindromePossibility2(String str){
        Map<Character,Integer> freq = new HashMap<>();
        for(char c : str.toCharArray()){
            freq.put(c,freq.getOrDefault(c,0)+1);
        }
        int oddCount = 0;
        for(int count : freq.values()){
            if(count % 2 != 0){
                oddCount++;
            }
        }
        return oddCount <= 1;
    }

    public static void main(String[] args) {
        System.out.println(checkPalindromePossibility("abdybayd")); // true
        System.out.println(checkPalindromePossibility("bangalore"));  // false
        String str = "bangalore";
        System.out.println(checkPalindromePossibility2(str));  // false
    }
}
