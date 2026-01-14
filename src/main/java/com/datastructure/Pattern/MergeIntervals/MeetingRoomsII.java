package com.datastructure.Pattern.MergeIntervals;

import java.util.Arrays;
import java.util.PriorityQueue;

public class MeetingRoomsII {
    //TODO Find the minimum number of meeting rooms required.
    public int minMeetingRooms(int[][] intervals) {
        if (intervals.length == 0) return 0;

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        PriorityQueue<Integer> heap = new PriorityQueue<>();

        for (int[] interval : intervals) {
            if (!heap.isEmpty() && heap.peek() <= interval[0]) {
                heap.poll(); // Reuse room
            }
            heap.offer(interval[1]);
        }
        return heap.size();
    }

    public static void main(String[] args) {
        MeetingRoomsII meetingRoomsII = new MeetingRoomsII();
        int[][] intervals = { { 0, 30 }, { 5, 10 }, { 15, 20 } };
        int result = meetingRoomsII.minMeetingRooms(intervals);
        System.out.println("Minimum number of meeting rooms required: " + result); // Output: 2

    }
}
