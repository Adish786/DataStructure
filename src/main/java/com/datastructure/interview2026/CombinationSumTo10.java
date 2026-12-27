package com.datastructure.interview2026;

import java.util.ArrayList;
import java.util.List;

public class CombinationSumTo10 {
    public static void main(String[] args) {
        int target = 10;
        int[] candidates = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println(combinationSum(candidates, target));
    }

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] candidates, int target, List<Integer> current, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (target < 0) {
            return;
        }
        for (int i = 0; i < candidates.length; i++) {
            current.add(candidates[i]);
            backtrack(candidates, target - candidates[i], current, result);
            current.remove(current.size() - 1);
        }
    }
}
