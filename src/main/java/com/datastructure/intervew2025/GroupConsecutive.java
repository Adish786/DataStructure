package com.datastructure.intervew2025;

import java.util.*;
import java.util.stream.*;

public class GroupConsecutive {
    public static void main(String[] args) {
        int[] arr = {1, 2, 10, 14};
        //   O/P {0=[1, 2], 10=[10, 14]}
        Map<Integer, List<Integer>> result = new LinkedHashMap<>();

        List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());

        int key = list.get(0);
        List<Integer> temp = new ArrayList<>();
        temp.add(key);

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) - list.get(i - 1) == 1) {
                temp.add(list.get(i));           // same consecutive group
            } else {
                result.put(key - (temp.size() - 1), new ArrayList<>(temp));  // store group
                temp.clear();
                key = list.get(i);
                temp.add(key);                   // start new group
            }
        }

        // put last group
        result.put(key - (temp.size() - 1), temp);

        System.out.println(result);
    }
}

