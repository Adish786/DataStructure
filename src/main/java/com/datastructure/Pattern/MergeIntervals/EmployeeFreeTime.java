package com.datastructure.Pattern.MergeIntervals;

import java.util.ArrayList;
import java.util.List;

public class EmployeeFreeTime {
    public static List<int[]> employeeFreeTime(List<List<int[]>> schedule) {
        List<int[]> all = new ArrayList<>();
        for (List<int[]> emp : schedule) all.addAll(emp);

        all.sort((a, b) -> a[0] - b[0]);

        List<int[]> result = new ArrayList<>();
        int end = all.get(0)[1];

        for (int i = 1; i < all.size(); i++) {
            if (all.get(i)[0] > end) {
                result.add(new int[]{end, all.get(i)[0]});
            }
            end = Math.max(end, all.get(i)[1]);
        }
        return result;
    }

    public static void main(String[] args) {
        List<List<int[]>> schedule = new ArrayList<>();

        List<int[]> emp1 = new ArrayList<>();
        emp1.add(new int[]{1, 2});
        emp1.add(new int[]{5, 6});

        List<int[]> emp2 = new ArrayList<>();
        emp2.add(new int[]{1, 3});

        List<int[]> emp3 = new ArrayList<>();
        emp3.add(new int[]{4, 10});

        schedule.add(emp1);
        schedule.add(emp2);
        schedule.add(emp3);

        List<int[]> freeTimes = employeeFreeTime(schedule);
        for (int[] interval : freeTimes) {
            System.out.println("[" + interval[0] + ", " + interval[1] + "]");
        }
    }
}
