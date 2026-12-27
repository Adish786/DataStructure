package com.datastructure.interview2026;

import java.util.*;
import java.util.stream.Collectors;
/*
Write test cases and a function that rearranges an array so that all occurrences of a given priority product appear at the beginning.
Example:
Input: {"Milk", "Butter", "Bread", "Milk", "Cheese"}, Priority = "Milk"
Output: {"Milk", "Milk", "Butter", "Bread", "Cheese"}

 */
public final class ProductArranger {

    private ProductArranger() {}

    public static List<String> prioritize(List<String> products, String priority) {
        if (products == null) return Collections.emptyList();
        if (priority == null) return new ArrayList<>(products);

        // Stream approach — partitioningBy preserves encounter order in both buckets.
        Map<Boolean, List<String>> parts = products.stream()
                .collect(Collectors.partitioningBy(priority::equals));

        List<String> result = new ArrayList<>(products.size());
        result.addAll(parts.get(true));   // priority items, original order
        result.addAll(parts.get(false));  // everything else, original order
        return result;
        //Other ways
      //  products.stream().sorted(Comparator.comparing(p -> !priority.equals(p))).collect(Collectors.toList());
    }

    /** Convenience overload for arrays. */
    public static String[] prioritize(String[] products, String priority) {
        if (products == null) return new String[0];
        List<String> out = prioritize(Arrays.asList(products), priority);
        return out.toArray(new String[0]);
    }
}