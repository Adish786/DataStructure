package com.datastructure.intervew;

public class Factorial {
    public static int calculateFactorialMemo(int nums){
        if(nums==0 || nums ==1){
            return 1;
        }
        return nums * calculateFactorialMemo(nums-1);
    }

    public static int factorialTabulation(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = i * dp[i - 1];
        }
        return dp[n];
    }

    public static void main(String[] args) {
        int[] examples = {5, 7, 1};
        for (int number : examples) {
            int factorial = calculateFactorialMemo(number);
            System.out.println("Factorial of " + number + ": " + factorial);
        }
            for (int number : examples) {
                int factorial = factorialTabulation(number);
                System.out.println("Factorial of " + number + ": " + factorial);
            }
    }
}
