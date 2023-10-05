package me.vehbi.loopsandarrays;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import me.vehbi.loopsandarrays.util.cipher.AtBash;
import me.vehbi.loopsandarrays.util.cipher.Ceaser;
import me.vehbi.loopsandarrays.util.math.Math;

import java.io.IOException;
import java.util.ArrayList;

public class HelloApplication extends Application {
    public static void test() {
        Tests tests = new Tests(true);
        tests.testGetMultiplesOf();
        tests.testIsEvenOdd();
        tests.testGetMultiplesOf();
//        /* 1a - Multiples of the number */
////        assert Math.getMultiplesOf(1).equals(new ArrayList<Integer>() {{
////            add(1);
////        }});
////        assert Math.getMultiplesOf(5).equals(new ArrayList<Integer>() {{
////            add(1); add(5);
////        }});
////        assert Math.getMultiplesOf(10).equals(new ArrayList<Integer>() {{
////            add(1); add(2); add(5); add(10);
////        }});
//
//        /* 1ba - Even */
//        assert Math.isEven(2);
//        assert Math.isEven(4);
//        assert Math.isEven(6);
//        assert Math.isEven(8);
//        assert Math.isEven(-2);
//        assert Math.isEven(-4);
//        assert Math.isEven(-6);
//        assert Math.isEven(-8);
//        assert !Math.isEven(1);
//        assert !Math.isEven(3);
//        assert !Math.isEven(-1);
//        assert !Math.isEven(-3);
//
//        /* 1bb - Odd */
//        assert Math.isOdd(1);
//        assert Math.isOdd(3);
//        assert Math.isOdd(5);
//        assert Math.isOdd(7);
//        assert Math.isOdd(-1);
//        assert Math.isOdd(-3);
//        assert Math.isOdd(-5);
//        assert Math.isOdd(-7);
//        assert !Math.isOdd(2);
//        assert !Math.isOdd(4);
//        assert !Math.isOdd(-2);
//        assert !Math.isOdd(-4);
//
//        /* 1c - Factorial */
//        assert Math.getFactorial(1) == 1;
//        assert Math.getFactorial(2) == 2;
//        assert Math.getFactorial(3) == 6;
//        assert Math.getFactorial(4) == 24;
//        assert Math.getFactorial(5) == 120;
//        assert Math.getFactorial(6) == 720;
//        assert Math.getFactorial(7) == 5040;
//
//        /* 1d - Prime Factors */
//        assert Math.getPrimeFactors(1).equals(new ArrayList<Integer>() {{
//            add(1);
//        }});
//        assert Math.getPrimeFactors(2).equals(new ArrayList<Integer>() {{
//            add(2);
//        }});
//        assert Math.getPrimeFactors(3).equals(new ArrayList<Integer>() {{
//            add(3);
//        }});
//        assert Math.getPrimeFactors(-1).equals(new ArrayList<Integer>() {{
//            add(1);
//        }});
//
////        System.out.println(Math.getPrimeFactors((20)));
//
//        /* 2a - Is Divisible */
////        to check with expected output
//        int[][] isDivisibleToCheck = new int[][] {
//                {1, 1}, {2, 1}, {2, 2},  {4, 2},  {4, 1},  {1, 2}, {2, 3}, {4, 3}, {4, 5}};
//        for (int[] pair: isDivisibleToCheck) {
//            System.out.printf("isDivisible(%s,%s)", pair[0], pair[1]);
//            System.out.printf(" == %s\n", Math.isDivisible(pair[0], pair[1]));
//        }
//
//        /* 2b - a/b in decimal, reducded improper, or reducded proper */
//        assert Math.divide(1, 2, Math.DivideMethod.DECIMAL).equals("0.5");
//        assert Math.divide(1, 2, Math.DivideMethod.REDUCED_IMPROPER).equals("1/2");
//        assert Math.divide(1, 2, Math.DivideMethod.REDUCED_PROPER).equals("1/2");
//        assert Math.divide(3, 2, Math.DivideMethod.DECIMAL).equals("1.5");
//        assert Math.divide(3, 2, Math.DivideMethod.REDUCED_IMPROPER).equals("3/2");
//        assert Math.divide(3, 2, Math.DivideMethod.REDUCED_PROPER).equals("1 1/2");
//        System.out.println(Math.divide(3, 2, Math.DivideMethod.REDUCED_PROPER));
//
//        /* 2c - GCF */
//        assert Math.gcd(1, 1) == 1;
//        assert Math.gcd(2, 1) == 1;
//        assert Math.gcd(2, 2) == 2;
//        assert Math.gcd(4, 2) == 2;
//
//        /* 3a - Encode Ceaser */
//        assert Ceaser.encode("Test", 13).equals("Grfg");
//        assert Ceaser.encode("Test", 1).equals("Uftu");
//        assert Ceaser.encode("Test", 2).equals("Vguv");
//        assert Ceaser.encode("Test", 3).equals("Whvw");
//        assert Ceaser.encode("Test", -1).equals("Sdrs");
//
//        /* 3b - Decode Ceaser */
//        assert Ceaser.decode("Grfg", 13).equals("Test");
//        assert Ceaser.decode("Uftu", 1).equals("Test");
//        assert Ceaser.decode("Vguv", 2).equals("Test");
//        assert Ceaser.decode("Whvw", 3).equals("Test");
//        assert Ceaser.decode("Sdrs", -1).equals("Test");
//
//        /* 3c - Encode AtBash */
//        String[][] toCheckAtbash = new String[][] {
//                {"Test", "Gvhg"}, {"one two three four", "lmv gdl gsivv ulfi"}
//        };
//        for (String[] checking : toCheckAtbash) {
//            /* Check Encoding */
//            System.out.printf("Checking if AtBash.encode('%s') == '%s'", checking[0], checking[1]);
//            String result = AtBash.encode(checking[0]);
//            System.out.println(" - " + result.equals(checking[1]));
//            assert result.equals(checking[1]);
//
//            /* Check decoding - other way around */
//            System.out.printf("Checking if AtBash.decode('%s') == '%s'", checking[1], checking[0]);
//            String res = AtBash.decode(checking[1]);
//            System.out.println(" - " + res.equals(checking[0]));
//            assert res.equals(checking[0]);
//        }



    }
    @Override
    public void start(Stage stage) throws IOException {
        test();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}