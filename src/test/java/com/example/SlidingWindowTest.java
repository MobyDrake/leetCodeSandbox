package com.example;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SlidingWindowTest {

    @Test
    void findMaxAverage() {
        int[] array = {1, 12, -5, -6, 50, 3};
        assertThat(SlidingWindow.findMaxAverage(array, 4)).isEqualTo(12.75);
    }

    @Test
    void findMaxAverage2() {
        int[] array = {5};
        assertThat(SlidingWindow.findMaxAverage(array, 1)).isEqualTo(5);
    }

    @Test
    void maxSubArraySum() {
        int[] array = {5};
        assertThat(SlidingWindow.maxSubArraySum(array, 1)).isEqualTo(5);
    }

    @Test
    void maxSubArraySum2() {
        int[] array = {3, 2, 7, 5, 9, 6, 2};
        assertThat(SlidingWindow.maxSubArraySum(array, 3)).isEqualTo(21);
    }
}