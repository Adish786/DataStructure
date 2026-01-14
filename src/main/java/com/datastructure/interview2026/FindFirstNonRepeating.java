package com.datastructure.interview2026;

import java.util.Collections;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFirstNonRepeating {
    public static char firstNonRepeatingChar(String str) {
        int[] charCount = new int[256]; // Assuming ASCII character set
        // First pass: count occurrences of each character
        for (char c : str.toCharArray()) {
            charCount[c]++;
        }
        // Second pass: find the first character with a count of 1
        for (char c : str.toCharArray()) {
            if (charCount[c] == 1) {
                return c;
            }
        }
        // If no non-repeating character is found, return a special value
        return '\0'; // Null character indicates no non-repeating character
    }
    public static Character firstNonRepeatingCharUsingJava8(String str){
      //  return str.chars().mapToObj(i->(char)i).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(entry->entry.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(null);
        Map<Character, Long> charCountMap = str.chars()
                .mapToObj(i -> (char) i)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return str.chars()
                .mapToObj(i -> (char) i)
                .filter(c -> charCountMap.get(c) == 1)
                .findFirst()
                .orElse(null);

    }

    public static void main(String[] args) {
        String input = "swiss";
        char result = firstNonRepeatingChar(input);
        if (result != '\0') {
            System.out.println("The first non-repeating character is: " + result);
        } else {
            System.out.println("No non-repeating character found.");
        }
        System.out.println(" The first non-repeating character is:  "+ firstNonRepeatingCharUsingJava8(input));
    }
}
