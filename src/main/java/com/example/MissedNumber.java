package com.example;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class MissedNumber {

    public static int missingNumber(int[] nums) {
        int maxNum = nums.length;
        List<Integer> numberList = Arrays.stream(nums).boxed().sorted().toList();
        Iterator<Integer> iterator = numberList.stream().iterator();
        int currentNum = iterator.next();
        while (iterator.hasNext()) {
            Integer next = iterator.next();
            if (currentNum + 1 != next) {
                return currentNum + 1;
            } else {
                currentNum = next;
            }
        }
        return maxNum;
    }
}
