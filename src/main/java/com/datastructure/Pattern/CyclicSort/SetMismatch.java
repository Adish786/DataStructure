package com.datastructure.Pattern.CyclicSort;

public class SetMismatch {
    //TODO Set Mismatch (One Duplicate, One Missing)
    public int[] findErrorNums(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            int correct = nums[i] - 1;
            if (nums[i] != nums[correct]) {
                swap(nums, i, correct);
            } else {
                i++;
            }
        }

        for (i = 0; i < nums.length; i++) {
            if (nums[i] != i + 1) {
                return new int[]{nums[i], i + 1}; // {duplicate, missing}
            }
        }
        return new int[]{-1, -1};
    }
    private void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

    public static void main(String[] args) {
        SetMismatch sm = new SetMismatch();
        int[] nums = {1, 2, 2, 4};
        int[] result = sm.findErrorNums(nums);
        System.out.println("Duplicate: " + result[0] + ", Missing: " + result[1]); // Output: Duplicate: 2, Missing: 3

    }
}
