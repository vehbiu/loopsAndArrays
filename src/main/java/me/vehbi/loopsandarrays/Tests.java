package me.vehbi.loopsandarrays;

import me.vehbi.loopsandarrays.util.Color;
import me.vehbi.loopsandarrays.util.dice.Dice;
import me.vehbi.loopsandarrays.util.math.Math;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Tests {
    private final boolean debug;

    public Tests(boolean debug) {
        this.debug = debug;
    }

    private void log(String msg) {
        if (!debug) return;
        System.out.println(msg);
    }

    private void success(String msg) {
        log(Color.ANSI_GREEN + msg + Color.ANSI_RESET);
    }

    private void fail(String msg) {
        log(Color.ANSI_RED + msg + Color.ANSI_RESET);
    }

    /* 1 */
    /* 1a */
    public void testGetMultiplesOf() {
//        assert Arrays.equals(Math.getMultiplesOf(3, 4), new int[]{3, 6, 9, 12});
//        assert Arrays.equals(Math.getMultiplesOf(0, 123), new int[]{});
//        assert Arrays.equals(Math.getMultiplesOf(-3, 123), new int[]{});
    }

    /* 1b */
    public void testIsEvenOdd() {
        assert Math.isEven(2);
        assert Math.isOdd(3);
        assert Math.isEven(0);
        assert Math.isEven(-2);
        assert Math.isOdd(-1);

    }

    public static void testGetSumsOfDie() {
        assert Dice.getSumsOfDie(6, 1, 1).length == 1;
        assert Dice.getSumsOfDie(6, 1, 1)[0] >= 1;
        assert Dice.getSumsOfDie(6, 1, 1)[0] <= 6;
        assert Dice.getSumsOfDie(6, 1, 2).length == 2;
    }
}
