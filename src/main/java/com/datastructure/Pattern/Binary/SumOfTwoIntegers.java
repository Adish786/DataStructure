package com.datastructure.Pattern.Binary;

public class SumOfTwoIntegers {
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = a & b;
            a = a ^ b;
            b = carry << 1;
        }
        return a;
    }
    public static int getSum2(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1; // carry bits
            a = a ^ b;               // sum without carry
            b = carry;              // propagate carry
        }
        return a;
    }

    public static void main(String[] args) {
        SumOfTwoIntegers sumOfTwoIntegers = new SumOfTwoIntegers();
        int a = 5;
        int b = 7;
        System.out.println("Sum of " + a + " and " + b + " is: " + sumOfTwoIntegers.getSum(a, b));
        System.out.println("Sum of " + a + " and " + b + " using getSum2 is: " + getSum2(a, b));

    }

}
