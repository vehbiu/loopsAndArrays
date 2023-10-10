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

    /**
     * Check if a word is contained in an array
     * @param arr array to check
     * @param word word to check
     * @return true if the word is contained in the array, false otherwise
     */
    public static boolean contains(String[] arr, String word) {
        for (String s : arr) {
            if (s.equals(word))  return true;
//            if (s.indexOf(word) != -1) {
//                return true;
//            }
        }
        return false;
    };

    // get position of word in array
    /**
     * Get the position of a word in an array
     * @param arr array to check
     * @param word word to check
     * @return position of the word in the array, -1 if not found
     */
    public static int indexOf(String[] arr, String word) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(word)) {
                return i;
            }
        }
        return -1;
    };

    // c. Find all words that match a search criteria (partial word)
    /**
     * Find all words that match a search criteria (partial word)
     * @param arr array to check
     * @param word word to check
     * @return ArrayList of words that match the search criteria
     */
    public static ArrayList<String> findPartial(String[] arr, String word) {
        ArrayList<String> found = new ArrayList<>();
        for (String s : arr) {
            if (s.indexOf(word) != -1) {
                found.add(s);
            }
        }
        return found;
    };

}
