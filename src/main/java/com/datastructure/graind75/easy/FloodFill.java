package com.datastructure.graind75.easy;

public class FloodFill {
    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        int originalColor = image[sr][sc];
        if (originalColor != newColor) {
            fill(image, sr, sc, originalColor, newColor);
        }
        return image;
    }

    private void fill(int[][] image, int sr, int sc, int originalColor, int newColor) {
        if (sr < 0 || sr >= image.length || sc < 0 || sc >= image[0].length) {
            return;
        }
        if (image[sr][sc] != originalColor) {
            return;
        }

        image[sr][sc] = newColor;

        fill(image, sr + 1, sc, originalColor, newColor);
        fill(image, sr - 1, sc, originalColor, newColor);
        fill(image, sr, sc + 1, originalColor, newColor);
        fill(image, sr, sc - 1, originalColor, newColor);
    }

    public static void main(String[] args) {
        FloodFill floodFill = new FloodFill();
        int[][] image = {
            {1, 1, 1},
            {1, 1, 0},
            {1, 0, 1}
        };
        int sr = 1;
        int sc = 1;
        int newColor = 2;

        int[][] result = floodFill.floodFill(image, sr, sc, newColor);

        for (int[] row : result) {
            for (int pixel : row) {
                System.out.print(pixel + " ");
            }
            System.out.println();
        }
    }
}
