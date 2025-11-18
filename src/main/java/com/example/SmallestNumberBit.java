package com.example;

public class SmallestNumberBit {

    public static int smallestNumber(int n) {
        char[] bits = Integer.toBinaryString(n).toCharArray();
        return Integer.parseUnsignedInt("1".repeat(bits.length), 2);
    }
}
