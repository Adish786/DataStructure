package com.datastructure.Pattern.CyclicSort;

import java.util.ArrayList;
import java.util.List;

public class FindAllDuplicateNumber {
    public List<Integer> findDuplicates(int[] nums) {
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
                result.add(nums[i]);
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
        FindAllDuplicateNumber fadn = new FindAllDuplicateNumber();
        int[] nums = {4,3,2,7,8,2,3,1};
        System.out.println("Duplicate numbers: " + fadn.findDuplicates(nums));
    }
}
