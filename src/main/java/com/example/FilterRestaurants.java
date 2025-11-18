package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/**
 * 1333
 */
public class FilterRestaurants {

    /**
     * Given the array restaurants where  restaurants[i] = [id, rating, veganFriendly, price, distance]. You have to filter the restaurants using three filters.
     * The veganFriendly filter will be either true (meaning you should only include restaurants with veganFriendly set to true) or false (meaning you can include any restaurant).
     * In addition, you have the filters maxPrice and maxDistance which are the maximum value for price and distance of restaurants you should consider respectively.
     * Return the array of restaurant IDs after filtering, ordered by rating from highest to lowest. For restaurants with the same rating, order them by id from highest to lowest. For simplicity veganFriendlyi and veganFriendly take value 1 when it is true, and 0 when it is false.
     *
     * @param restaurants array with [id, rating, veganFriendly, price, distance]
     * @param veganFriendly meaning should only include restaurants with veganFriendly
     * @param maxPrice the maximum value for price of restaurants
     * @param maxDistance the maximum value for distance of restaurants
     * @return Return the array of restaurant IDs after filtering, ordered by rating from highest to lowest
     */
    public static List<Integer> filterRestaurants(int[][] restaurants, int veganFriendly, int maxPrice, int maxDistance) {
        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> a[1] == b[1] ? b[0] - a[0] : b[1] - a[1]);
        for (int[] restaurant : restaurants) {
            if (veganFriendly == 1 && restaurant[2] != 1) {
                continue;
            }
            if (restaurant[3] <= maxPrice && restaurant[4] <= maxDistance) {
                queue.offer(new int[]{restaurant[0], restaurant[1]});
            }
        }
        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            result.add(queue.poll()[0]);
        }
        return result;
    }
}
