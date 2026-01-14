package com.datastructure.interview2026;

/**
 * Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
 * Output: 6
 * Explanation: The above elevation map (black section) is represented by array [0,1,0,2,1,0,1,3,2,1,2,1]. In this case, 6 units of rain water (blue section) are being trapped.
 */
public class TrappingRainWater {
    public int trap(int[] h) {
        int l = 0, r = h.length - 1;
        int lmax = 0, rmax = 0, res = 0;
        while (l < r) {
            if (h[l] < h[r]) {
                lmax = Math.max(lmax, h[l]);
                res += lmax - h[l++];
            } else {
                rmax = Math.max(rmax, h[r]);
                res += rmax - h[r--];
            }
        }
        return res;
    }
    public static void main(String[] args) {
        TrappingRainWater solution = new TrappingRainWater();
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        int result = solution.trap(height);
        System.out.println("Trapped Rain Water: " + result); // Output: 6

    }
}
