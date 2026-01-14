package com.datastructure.Pattern.FastAndSlowPointer;

public class HappyNumber {

    //TODO Happy Number (Cycle Detection)
    public boolean isHappy(int n) {
        int slow = n, fast = n;
        do {
            slow = next(slow);
            fast = next(next(fast));
        } while (slow != fast);

        return slow == 1;
    }

    private int next(int num) {
        int sum = 0;
        while (num > 0) {
            int d = num % 10;
            sum += d * d;
            num /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        HappyNumber hn = new HappyNumber();
        int n = 19;
        System.out.println(hn.isHappy(n)); // true
    }
}
