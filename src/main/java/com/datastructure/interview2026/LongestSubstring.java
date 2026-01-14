package com.datastructure.interview2026;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LongestSubstring {
    public static void main(String[] args) {
        String s = "abcabcbb";
       // System.out.println(longestSubstringBrute(s)); // Output: 3
        s.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet()
                .stream().filter(e->e.getValue()>1).map(Map.Entry::getKey).forEach(System.out::println);
    }
    public static int longestSubstringBrute(String s){
        int maxLength=0;
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                if(allUnique(s,i,j)){
                    maxLength=Math.max(maxLength,j-i+1);
                }
            }
        }
        return maxLength;
    }
    private static boolean allUnique(String s, int start, int end) {
        Set<Character> set = new HashSet<>();
        for (int i = start; i < end; i++) {
            if(!set.add(s.charAt(i))) return false;
        }
        return  true;
    }


}
