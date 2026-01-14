package com.datastructure.Pattern.SlidingWindows;

public class MaximumSumSubarrayOfSizeK {
    public static int findMaxSumSubarray(int k, int[] arr) {
        int maxSum = 0, windowSum = 0;
        int windowStart = 0;
        for (int windowEnd = 0; windowEnd < arr.length; windowEnd++) {
            windowSum += arr[windowEnd]; // add the next element
            // slide the window, we don't need to slide if we've not hit the required window size of 'k'
            if (windowEnd >= k - 1) {
                maxSum = Math.max(maxSum, windowSum); // update maxSum if needed
                windowSum -= arr[windowStart]; // subtract the element going out
                windowStart++; // slide the window ahead
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        int result = findMaxSumSubarray(k, arr);
        System.out.println("Maximum sum of a subarray of size " + k + " is: " + result); // Output: 9
    }
}
