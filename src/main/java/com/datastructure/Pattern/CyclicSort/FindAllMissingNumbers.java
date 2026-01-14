package com.datastructure.Pattern.CyclicSort;

import java.util.ArrayList;
import java.util.List;

public class FindAllMissingNumbers {
    //TODO Find all missing numbers from [1..n].
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            int correct = nums[i] - 1;
            if (nums[i] != nums[correct]) {
                swap(nums, i, correct);
            } else {
                i++;
            }
        }

        List<Integer> result = new ArrayList<>();
        for (i = 0; i < nums.length; i++) {
            if (nums[i] != i + 1) {
                result.add(i + 1);
            }
        }
        return result;
    }
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        FindAllMissingNumbers famn = new FindAllMissingNumbers();
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println("Missing numbers: " + famn.findDisappearedNumbers(nums));
    }
}
