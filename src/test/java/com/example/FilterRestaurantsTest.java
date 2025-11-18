package com.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FilterRestaurantsTest {

    @Test
    void case1() {
        int[][] restaurants = {{1, 4, 1, 40, 10}, {2, 8, 0, 50, 5}, {3, 8, 1, 30, 4}, {4, 10, 0, 10, 3}, {5, 1, 1, 15, 1}};
        int veganFriendly = 1;
        int maxPrice = 50;
        int maxDistance = 10;
        List<Integer> expected = List.of(3, 1, 5);
        assertEquals(expected, FilterRestaurants.filterRestaurants(restaurants, veganFriendly, maxPrice, maxDistance));
    }

    @Test
    void case2() {
        int[][] restaurants = {{1, 4, 1, 40, 10}, {2, 8, 0, 50, 5}, {3, 8, 1, 30, 4}, {4, 10, 0, 10, 3}, {5, 1, 1, 15, 1}};
        int veganFriendly = 0;
        int maxPrice = 50;
        int maxDistance = 10;
        List<Integer> expected = List.of(4, 3, 2, 1, 5);
        assertEquals(expected, FilterRestaurants.filterRestaurants(restaurants, veganFriendly, maxPrice, maxDistance));
    }

    @Test
    void case3() {
        int[][] restaurants = {{1, 4, 1, 40, 10}, {2, 8, 0, 50, 5}, {3, 8, 1, 30, 4}, {4, 10, 0, 10, 3}, {5, 1, 1, 15, 1}};
        int veganFriendly = 0;
        int maxPrice = 30;
        int maxDistance = 3;
        List<Integer> expected = List.of(4, 5);
        assertEquals(expected, FilterRestaurants.filterRestaurants(restaurants, veganFriendly, maxPrice, maxDistance));
    }
}