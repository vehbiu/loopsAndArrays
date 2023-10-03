package me.vehbi.loopsandarrays.math;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Math {
    /**
     * Returns the numbers that multiply to the given number, if whole
     * @param num The number to get the multiples of
     * @return An array of numbers that multiply to the given number
     */
    public static ArrayList<Integer> getMultiplesOf(int num) {
        ArrayList<Integer> multiples = new ArrayList<>();
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                multiples.add(i);
            }
        }
        return multiples;
    };
    /**
     *  Check if a number is even
     * @param num number to check
     * @return true if number is even, false if number is odd
     */
    public static boolean isEven(int num) {
        return num % 2 == 0;
    };
    /**
     *  Check if a number is odd
     * @param num number to check
     * @return true if number is odd, false if number is even
     */
    public static boolean isOdd(int num) {
        return !isEven(num);
    }

    /**
     * Get the factorial of an integer
     * @param num number to check
    * @return factorial of the number
     */
    public static int getFactorial(int num) {
        int factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        };
        return factorial;
    };

    public static ArrayList<Integer> getPrimeFactors(int num) {
        ArrayList<Integer> primeFactors = new ArrayList<>();
        for (int i = 2; i <= num; i++) {
            System.out.printf("Checking %s\n", i);
//            is dividable and is a prime
            if (PrimeUtil.isPrime(i) && num % i == 0) {
                primeFactors.add(i);
            }
        }
        return primeFactors;
    }



}
