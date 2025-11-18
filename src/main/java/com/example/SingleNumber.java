package com.example;

import java.util.Arrays;

public class SingleNumber {

    /**
     * Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
     * Constraints:
     *  1 <= nums.length <= 3 * 104
     *  -3 * 104 <= nums[i] <= 3 * 104
     *  Each element in the array appears twice except for one element which appears only once.
     */
    public static int singleNumber(int[] nums) {
        int singleNum  = 0;
        for (int num : nums) {
            singleNum ^= num;
        }
//        return singleNum;
        return Arrays.stream(nums).reduce(0, (x, y) -> x ^ y);
    }
}
