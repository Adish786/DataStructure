package com.datastructure.interview2026;

public class MoveZeroes {
    public void moveZeroes(int[] nums) {
        int nonZeroIndex = 0;
        // Move all non-zero elements to the front
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[nonZeroIndex++] = nums[i];
            }
        }
        // Fill the remaining positions with zeros
        while (nonZeroIndex < nums.length) {
            nums[nonZeroIndex++] = 0;
        }
    }

    public static void main(String[] args) {
        MoveZeroes solution = new MoveZeroes();
        int[] nums = {0, 1, 0, 3, 12};
        solution.moveZeroes(nums);
        // Print the modified array
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}