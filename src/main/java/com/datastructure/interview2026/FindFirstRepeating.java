package com.datastructure.interview2026;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFirstRepeating {
    public static char firstRepeatingChar(String str) {
        int[] charCount = new int[256]; // Assuming ASCII character set
        // First pass: count occurrences of each character
        for (char c : str.toCharArray()) {
            charCount[c]++;
        }
        // Second pass: find the first character with a count greater than 1
        for (char c : str.toCharArray()) {
            if (charCount[c] > 1) {
                return c;
            }
        }
        // If no repeating character is found, return a special value
        return '\0'; // Null character indicates no repeating character
    }
    public static Character firstRepeatingCharUsingJava8(String str){
       //  return str.chars().mapToObj(i->(char)i).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(entry->entry.getValue()>1).map(Map.Entry::getKey).findFirst().orElse(null);
        Map<Character, Long> charCount = str.chars().mapToObj(i -> (char) i).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
            return str.chars().mapToObj(i->(char)i).filter(c->charCount.get(c)>1).findFirst().orElse(null);
    }

    public static void main(String[] args) {
        String input = "swiss";
        char result = firstRepeatingChar(input);
        if (result != '\0') {
            System.out.println("The first repeating character is: " + result);
        } else {
            System.out.println("No repeating character found.");
        }
    }
}
