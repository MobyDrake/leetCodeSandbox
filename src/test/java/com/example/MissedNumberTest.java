package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MissedNumberTest {

    @Test
    void missingNumber1() {
        int[] nums = new int[]{3, 0, 1};
        assertEquals(2, MissedNumber.missingNumber(nums));
    }
    @Test
    void missingNumber2() {
        int[] nums = new int[]{0, 1};
        assertEquals(2, MissedNumber.missingNumber(nums));
    }
    @Test
    void missingNumber3() {
        int[] nums = new int[]{9,6,4,2,3,5,7,0,1};
        assertEquals(8, MissedNumber.missingNumber(nums));
    }
}