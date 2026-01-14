package com.datastructure.Pattern.Binary;

public class MissingNumber {
    public int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result <<= 1;       // shift result left
            result |= (n & 1); // copy last bit of n
            n >>= 1;           // shift n right
        }
        return result;
    }

    public static void main(String[] args) {
        MissingNumber solution = new MissingNumber();
        int n = 43261596;
        int reversed = solution.reverseBits(n);
        System.out.println("Reversed bits of " + n + " is: " + reversed);

    }
}
