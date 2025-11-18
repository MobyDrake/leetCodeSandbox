package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SmallestNumberBitTest {

    @Test
    void case1() {
        assertEquals(7, SmallestNumberBit.smallestNumber(5));
    }

    @Test
    void case2() {
        assertEquals(15, SmallestNumberBit.smallestNumber(10));
    }

    @Test
    void case3() {
        assertEquals(3, SmallestNumberBit.smallestNumber(3));
    }
}