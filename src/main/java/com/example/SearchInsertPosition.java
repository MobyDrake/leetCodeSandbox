package com.example;

public class SearchInsertPosition {

    /**
     * Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.
     * You must write an algorithm with O(log n) runtime complexity.
     *
     * Constraints:
     * 1 <= nums.length <= 104
     * -104 <= nums[i] <= 104
     * nums contains distinct values sorted in ascending order.
     * -104 <= target <= 104
     */
    public static int searchInsert(int[] nums, int target) {
        int lowIndex = 0;
        int highIndex = nums.length - 1;

        while (lowIndex < highIndex) {
            int middleIndex = (lowIndex + highIndex) / 2;
            if (nums[middleIndex] == target) {
                return middleIndex;
            }
            if (nums[middleIndex] < target) {
                lowIndex = middleIndex + 1;
            }
            if (nums[middleIndex] > target) {
                highIndex = middleIndex - 1;
            }
        }
        return nums[lowIndex] >= target ? lowIndex : lowIndex + 1;
    }
}
