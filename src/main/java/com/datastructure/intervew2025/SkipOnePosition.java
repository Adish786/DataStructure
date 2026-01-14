package com.datastructure.intervew2025;

public class SkipOnePosition {
    public static void main(String[] args) {
        int a = 1234567;  //output = 7531  not allowed string char stream
        int result = 0;
        int position = 1;
        while (a > 0) {
            int digit = a % 10;
            // Check if position is odd (from right)
            if (position % 2 == 1) {
                result = result * 10 + digit;  // Changed this line
            }
            a /= 10;
            position++;
        }
        System.out.println(result); // Output: 7531
    }
}
