package com.datastructure.interview2026;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LongestIncreasingSubsequence {
    public static void main(String[] args) {
        int[] nums = {10,9,2,5,3,7,101,18};
        System.out.println(lengthOfLIS(nums));
    }


    public static int lengthOfLIS(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int n : nums) {
            int idx = Collections.binarySearch(list, n);
            if (idx < 0) idx = -(idx + 1);
            if (idx == list.size())
                list.add(n);
            else
                list.set(idx, n);
        }
        return list.size();
    }
}
