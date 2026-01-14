package com.datastructure.Pattern.SlidingWindows;

public class MinSubArrayLen {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0, sum = 0, minLen = Integer.MAX_VALUE;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {   // shrink window
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left++];
            }
        }
        return (minLen == Integer.MAX_VALUE) ? 0 : minLen;
    }
    public static void main(String[] args) {
        MinSubArrayLen solver = new MinSubArrayLen();
        int target = 7;
        int[] nums = {2,3,1,2,4,3};
        int result = solver.minSubArrayLen(target, nums);
        System.out.println("Minimum length of subarray: " + result); // Output: 2
    }

}
