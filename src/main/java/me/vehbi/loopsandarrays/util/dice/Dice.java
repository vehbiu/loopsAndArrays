package me.vehbi.loopsandarrays.util.dice;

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

    public static int[] getSumFrequency(int faces, int dice, int rolls) {
        int[] sumFrequency = new int[faces * dice + 1];
        int[] sums = getSumsOfDie(faces, dice, rolls);

        for (int sum: sums) {
            sumFrequency[sum]++;
        }

        return Arrays.copyOfRange(sumFrequency, 1, sumFrequency.length);
    }

    public static int[] getWeightedSumsOfDie(int faces, int dice, int rolls, int weightedFace) {
        int[] sums = new int[rolls];
        for (int i = 0; i < rolls; i++) {
            int sum = 0;
            for (int j = 0; j < dice; j++) {
                if (j == 0) {
                    /* weighted */
                    sum += (int) (Math.random() * weightedFace) + 1;
                    continue;
                }
                sum += (int) (Math.random() * faces) + 1;
            }
            sums[i] = sum;
        }
        return sums;
    }

}
