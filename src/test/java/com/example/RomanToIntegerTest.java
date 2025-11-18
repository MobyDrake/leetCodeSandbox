package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RomanToIntegerTest {

    @Test
    void cas1() {
        assertEquals(3, RomanToInteger.romanToInt("III"));
    }

    @Test
    void cas2() {
        assertEquals(58, RomanToInteger.romanToInt("LVIII"));
    }

    @Test
    void cas3() {
        assertEquals(1994, RomanToInteger.romanToInt("MCMXCIV"));
    }
}