package me.vehbi.loopsandarrays.util.math;
import java.util.ArrayList;

public final class PrimeUtil {
    /**
     * Check if a number is prime.
     * @param num number to check
     * @return true if prime, false if not
     */
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        if (num <= 3) return true;
        for (int i = 2; i <= java.lang.Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    /**
     * Get all primes between two numbers.
     * @param start inclusive
     * @param end inclusive
     * @return ArrayList of primes
     */
    public static ArrayList<Integer> getPrimesBetween(int start, int end) {
        ArrayList<Integer> primes = new ArrayList<>();
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) primes.add(i);
        }
        return primes;
    }

    /**
     * Get number of primes between two numbers.
     * @param start inclusive
     * @param end inclusive
     * @return number of primes
     */
    public static int numOfPrimesBetween(int start, int end) {
        return getPrimesBetween(start, end).size();
    }

    /**
     * Check if a number can be factored into two primes.
     * @param num number to check
     * @return true if it can be factored into two primes, false if not
     */
    public static boolean doesNumberFactorInto2Primes(int num) {
        ArrayList<Integer> primes = getPrimesBetween(2, num);
        for (int prime: primes) {
            if (isPrime(num - prime)) return true;
        }
        return false;
    }

    public static int genPrimeNumberBasedOnXLengthIntegers(int length) {
        // idk i forgot but I did it in class
        return 0;
    }

    /**
     * Find all prime numbers in an ArrayList.
     * @param nums ArrayList of numbers
     * @return int[] of prime numbers
     */
    public static int[] findPrimeNumbers(ArrayList<Integer> nums) {
        int[] primes = new int[nums.size()];
        int i = 0;
        for (int num: nums) {
            if (isPrime(num)) primes[i++] = num;
        }
        return primes;
    }

    /**
     * Find all non-prime numbers in an ArrayList.
     * @param nums ArrayList of numbers
     * @return int[] of non-prime numbers
     */
    public static int[] findNonPrimeNumbers(ArrayList<Integer> nums) {
        int[] nonPrimes = new int[nums.size()];
        int i = 0;
        for (int num: nums) {
            if (!isPrime(num)) nonPrimes[i++] = num;
        }
        return nonPrimes;
    }
}