package com.datastructure.Pattern.Binary;

public class NumberOf1Bits {
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            count += n & 1;
            n >>>= 1; // Use unsigned right shift to handle negative numbers correctly
        }
        return count;
    }
    public static int hammingWeight2(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1); // removes the lowest set bit
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 00000000000000000000000000001011;
        System.out.println(hammingWeight2(n)); // Output: 3
        NumberOf1Bits obj = new NumberOf1Bits();
        System.out.println(obj.hammingWeight(n)); // Output: 3

    }

}
