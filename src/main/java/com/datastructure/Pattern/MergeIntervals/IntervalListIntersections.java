package com.datastructure.Pattern.MergeIntervals;

import java.util.ArrayList;
import java.util.List;

public class IntervalListIntersections {
    //TODO Find the intersection of two interval lists.
    public int[][] intervalIntersection(int[][] A, int[][] B) {
        List<int[]> result = new ArrayList<>();
        int i = 0, j = 0;
        while (i < A.length && j < B.length) {
            int start = Math.max(A[i][0], B[j][0]);
            int end = Math.min(A[i][1], B[j][1]);

            if (start <= end) result.add(new int[]{start, end});

            if (A[i][1] < B[j][1]) i++;
            else j++;
        }
        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {
        IntervalListIntersections solution = new IntervalListIntersections();
        int[][] A = {{0, 2}, {5, 10}, {13, 23}, {24, 25}};
        int[][] B = {{1, 5}, {8, 12}, {15, 24}, {25, 26}};
        int[][] result = solution.intervalIntersection(A, B);
        System.out.println("Interval Intersections:");
        for (int[] interval : result) {
            System.out.println("[" + interval[0] + ", " + interval[1] + "]");
        }
    }
}
