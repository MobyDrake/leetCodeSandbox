package com.example;

import java.util.Arrays;

public class SlidingWindow {

    public static double findMaxAverage(int[] nums, int k) {
        if (k > nums.length) {
            return 0;
        }
        double windowSum = Arrays.stream(nums, 0, k).sum();
        double maxSum = windowSum;
        int left;
        int right;
        for (int i = 0; i < nums.length - k; i++) {
            left = nums[i];
            right = i + k;
            windowSum = windowSum - left + nums[right];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum / k;
    }

    public static double maxSubArraySum(int[] array, int subArraySize) {
        if (subArraySize > array.length) {
            return 0;
        }
        double windowSum = Arrays.stream(array, 0, subArraySize).sum();
        double maxSum = windowSum;
        int left;
        int right;
        for (int i = 0; i < array.length - subArraySize; i++) {
            left = array[i];
            right = i + subArraySize;
            windowSum = windowSum - left + array[right];
            if (maxSum < windowSum) {
                maxSum = windowSum;
            }
        }

        return maxSum;
    }
}
