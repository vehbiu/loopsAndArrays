package me.vehbi.loopsandarrays.util;

import java.util.ArrayList;

public final class ArrayUtil {
    /**
     * Get the sum of all elements in an array
     * @param arr array to get the sum of
     * @return sum of all elements in the array
     */
    public static int sum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    /**
     * Get the sum of all elements in an ArrayList
     * @param arr ArrayList to get the sum of
     * @return sum of all elements in the array
     */
    public static int sum(ArrayList<Integer> arr) {
        return sum(arr.stream().mapToInt(i -> i).toArray());
    }

    /**
     * Get the product of all elements in an array
     * @param arr array to get the product of
     * @return product of all elements in the array
     */
    public static int product(int[] arr) {
        int product = 1;
        for (int num : arr) {
            product *= num;
        }
        return product;
    }

    /**
     * Get the product of all elements in an ArrayList
     * @param arr ArrayList to get the product of
     * @return product of all elements in the ArrayList
     */
    public static int product(ArrayList<Integer> arr) {
        return product(arr.stream().mapToInt(i -> i).toArray());
    }

}
