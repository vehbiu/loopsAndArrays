package me.vehbi.loopsandarrays.util.math;
import me.vehbi.loopsandarrays.util.ArrayUtil;
import java.util.ArrayList;

public class Math {

    /**
     * Returns the multiples of given number
     * @param num The number to get the multiples of
     * @param max The maximum number to check
     * @return An array of numbers that multiply to the given number
     */
    public static int[] getMultiplesOf(int num, int max) {
        if (num < 1) return new int[0];
//        if (num < 1) throw new IllegalArgumentException("num must be greater than 0");
        int[] multiples = new int[max];
        for (int i = 1; i <= max; i++) {
            multiples[i- 1] = num * i;
        }
        return multiples;
    };

//    /**
//     * Returns the numbers that multiply to the given number, if whole
//     * @param num The number to get the multiples of
//     * @return An array of numbers that multiply to the given number
//     */
//    public static ArrayList<Integer> getMultiplesOf(int num) {
//        ArrayList<Integer> multiples = new ArrayList<>();
//        for (int i = 1; i <= num; i++) {
//            if (num % i == 0) {
//                multiples.add(i);
//            }
//        }
//        return multiples;
//    };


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
     * Get the factorial of an integer.
     * @param num number to check
    * @return factorial of the number, -1 if invalid
     */
    public static int getFactorial(int num) {
        if (num == 0) return 1;
        if (num < 1) return -1;
        int factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        };
        return factorial;
    };

    public static ArrayList<Integer> getPrimeFactors(int num) {
        ArrayList<Integer> primeFactors = new ArrayList<>();

        while (ArrayUtil.product(primeFactors) < num) {
            System.out.println(primeFactors);
            System.out.println(ArrayUtil.product(primeFactors));
            for (int i = 2; i <= num; i++) {

//                System.out.printf("Checking %s\n", i);
                if (PrimeUtil.isPrime(i) && num % i == 0) {
                    primeFactors.add(i);
                }
                if (ArrayUtil.product(primeFactors) == num) return primeFactors;
            }
//            System.out.println("Didnt work going for another loop");

        }
        return primeFactors;
    }


    /* Task #2 */

    /**
     * Check if `a` is divisible by `b`
     * @param a First number
     * @param b Second number
     * @return true if divisible, false otherwise
     */
    public static boolean isDivisible(int a, int b) {
//        if (b == 0) throw new IllegalArgumentException("b cannot be 0");
        if (b == 0) return false;
        return a % b == 0;
    }

//    /**
//     * Give a/b in decimal form
//     * @param a First number
//     * @param b Second number
//     * @return output decimal
//     */
//    public static float decimalFormOf(int a, int b) {
//        return (float) a / b;
//    }

    /**
     * Get the GCD of numbers `a` and `b`
     * @param a First number
     * @param b Second number
     * @return The GCD
     */
    public static int gcd(int a, int b) {
        int gcd = 1;
        for (int i = 1; i <= a && i <= b; i ++) {
            if ((a % i == 0) && (b % i == 0)) {
                gcd = i;
            }
        }
        return gcd;

    };

    /* 2b - a/b in decimal form, reduced improper fraction form, or reduced proper fraction form */
    public static enum DivideMethod {
        DECIMAL, REDUCED_IMPROPER, REDUCED_PROPER;
    }
    public static String divide(int a, int b, DivideMethod method) {
        switch (method) {
            case DECIMAL:
                return String.valueOf((double) a / b);
            case REDUCED_IMPROPER:
                return String.format("%s/%s", a / Math.gcd(a, b), b / Math.gcd(a, b));
            case REDUCED_PROPER:
                StringBuilder out = new StringBuilder();
                if (a / b != 0) {
                    out.append(a / b);
                    out.append(" ");
                }
                out.append(Math.divide(a % b, b, DivideMethod.REDUCED_IMPROPER));
                return out.toString();
            default:
                throw new IllegalArgumentException("Invalid `method` argument");
        }
    }




}
