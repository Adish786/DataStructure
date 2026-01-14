package com.datastructure.Pattern.MergeIntervals;

import java.util.Arrays;

public class NonOverlappingIntervals {
    //TODO Find the minimum number of intervals to remove to make the rest non-overlapping.
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
        int count = 0;
        int end = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < end) {
                count++; // Remove this interval
            } else {
                end = intervals[i][1];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        NonOverlappingIntervals solution = new NonOverlappingIntervals();
        int[][] intervals = { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 1, 3 } };
        int result = solution.eraseOverlapIntervals(intervals);
        System.out.println("Minimum number of intervals to remove: " + result); // Output: 1
    }

}
