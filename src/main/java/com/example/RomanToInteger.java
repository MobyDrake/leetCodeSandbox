package com.example;


import java.util.Map;

/**
 * leetCode 13. Roman to Integer
 */
public class RomanToInteger {

    private static final Map<Character, Integer> romans = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000);

    /**
     *  `I` can be placed before `V` (5) and `X` (10) to make 4 and 9.
     *  `X` can be placed before `L` (50) and `C` (100) to make 40 and 90.
     *  `C` can be placed before `D` (500) and `M` (1000) to make 400 and 900.
     * LVIII -> 50
     * ('I', 'V', 'X', 'L', 'C', 'D', 'M')
     *  I - 1
     *  V - 5
     *  X - 10
     *  L - 50
     *  C - 100
     *  D - 500
     *  M - 1000
     *
     * @param s
     * @return
     */
    public static int romanToInt(String s) {
        int length = s.length();
        int result = 0;
        for (int i = length - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            int rome = romans.get(ch);
            if (i > 0) {
                char nextCh = s.charAt(i - 1);
                if (nextCh == 'I' && (ch == 'V' || ch == 'X')) {
                    rome -= 1;
                    i--;
                } else if (nextCh == 'X' && (ch == 'L' || ch == 'C')) {
                    rome -= 10;
                    i--;
                } else if (nextCh == 'C' && (ch == 'D' || ch == 'M')) {
                    rome -= 100;
                    i--;
                }
            }
            result += rome;
        }
        return result;
    }


    /**
     * better way -> Roman numerals are usually written largest to smallest from left to right,
     * that mean we can check 'currentValue < prevValue' -> doubleNum always left
     */
    public static int romanToInt2(String s) {
        int total = 0;
        int prevValue = 0;

        for(int i=s.length()-1; i>=0; i--){
            int currentValue = romans.get(s.charAt(i));
            if(currentValue < prevValue){
                total -= currentValue; //total = total-currentValue
            }else{
                total += currentValue; //total = total+currentValue
            }
            prevValue = currentValue;
        }
        return total;

    }
}
