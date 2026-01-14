package com.datastructure.Pattern.CyclicSort;

public class CyclicSort {
    //TODO: Sort numbers from 1..n without extra space.
    public void cyclicSort(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            int correctIndex = nums[i] - 1;
            if (nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        CyclicSort cs = new CyclicSort();
        int[] nums = {3, 5, 2, 1, 4};
        cs.cyclicSort(nums);
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}
