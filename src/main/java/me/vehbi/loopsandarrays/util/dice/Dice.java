package me.vehbi.loopsandarrays.util.dice;

import me.vehbi.loopsandarrays.util.ArrayUtil;

import java.util.Arrays;
import java.util.stream.IntStream;

public final class Dice {
    public static int[] getSumsOfDie(int faces, int dice, int rolls) {
        int[] sums = new int[rolls];
        for (int i = 0; i < rolls; i++) {
            int sum = 0;
            for (int j = 0; j < dice; j++) {
                sum += (int) (Math.random() * faces) + 1;
            }
            sums[i] = sum;
        }
        return sums;
//        return IntStream.of(sums).sum();
    }

    public static record MaxMinAvg(int max, int min, double avg) {}

    public static MaxMinAvg getMaxMinAvgOfGetSumsOfDie(int faces, int dice, int rolls) {
        int[] sums = getSumsOfDie(faces, dice, rolls);
        /*
         * You probably don't want me using this, sadly
         * int max = IntStream.of(sums).max().getAsInt();
         * int min = IntStream.of(sums).min().getAsInt();
         * double avg = IntStream.of(sums).average().getAsDouble();
         */
        int max = sums[0];
        int min = sums[0];
        double avg = 0;
        for (int sum : sums) {
            if (sum > max) max = sum;
            if (sum < min) min = sum;
            avg += sum;
        }
        avg /= sums.length;
        return new MaxMinAvg(max, min, avg);
    }

    /**
     * Get the frequency of each sum, ex: if 2 dice and 6 faces, it will return 2-12
     * @param faces number of faces on the die
     * @param dice number of dice
     * @param rolls number of rolls
     * @return int[] of sums and their frequency
     */
    public static int[] getSumFrequency(int faces, int dice, int rolls) {
        int[] sums = getSumsOfDie(faces, dice, rolls);
        int[] freq = new int[(faces * dice) - dice + 1];
        for (int sum : sums) {
            freq[sum - dice]++;
        }
        return freq;

    }

    /* run die with one weighted side */
    public static int[] getWeightedSumOfDie(int faces, int rolls, double probOfWeighted, int weightedFace) {
        int[] sums = new int[rolls];
        for (int i = 0; i < rolls; i++) {
            int sum = 0;
            for (int j = 0; j < faces; j++) {
                if (Math.random() < probOfWeighted) {
                    /* weighted side */
                    sum += weightedFace;
                } else {
                    sum += (int) (Math.random() * faces) + 1;
                }
            }
            sums[i] = sum;
        }
        return sums;
    }


}
