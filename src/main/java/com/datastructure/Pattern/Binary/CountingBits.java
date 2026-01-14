package com.datastructure.Pattern.Binary;

public class CountingBits {
    public int[] countBits(int n) {
        int[] result = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            result[i] = result[i >> 1] + (i & 1);
        }
        return result;
    }
    public static int[] countBits2(int n) {
        int[] res = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            res[i] = res[i & (i - 1)] + 1; // drop lowest set bit
        }
        return res;
    }

    public static void main(String[] args) {
        int n = 5;
        int[] result = countBits2(n);
        for (int count : result) {
            System.out.print(count + " ");
        }
        CountingBits cb = new CountingBits();
        int[] result1 = cb.countBits(n);
        System.out.println("-------------");
        for (int count : result1) {
            System.out.print(count + " ");
        }

    }

}
