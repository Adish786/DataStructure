package com.datastructure.Pattern.MergeIntervals;

import java.util.Arrays;

public class MeetingRoomsl {
    //TODO Check if a person can attend all meetings.
    public boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < intervals[i - 1][1]) {
                return false; // Overlap found
            }
        }
        return true;
    }

    public static void main(String[] args) {
        MeetingRoomsl meetingRooms = new MeetingRoomsl();
        int[][] intervals = { { 0, 30 }, { 5, 10 }, { 15, 20 } };
        boolean result = meetingRooms.canAttendMeetings(intervals);
        System.out.println("Can attend all meetings: " + result); // Output: false

    }
}
