package com.datastructure.graind75.easy;

public class BinarySearch {
    public int search(int[] nums, int target) {
        int left =0;
        int right=nums.length-1;
        while (left<=right ){
            int mid=left+(right -left)/2;
            if(nums[mid]==target){
                return mid;
            }else if(nums[mid]>target){
                right=mid-1;
            }else{
                left =mid+1;
            }
        }
        return -1;

    }

    public static void main(String[] args) {
        BinarySearch binarySearch = new BinarySearch();
        int[] nums = {-1,0,3,5,9,12};
        int target = 9;
        int result = binarySearch.search(nums, target);
        System.out.println("Index of target " + target + " is: " + result);
    }
}
