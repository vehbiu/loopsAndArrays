package me.vehbi.loopsandarrays.util.dice;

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


}
