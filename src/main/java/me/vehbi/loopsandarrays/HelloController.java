package me.vehbi.loopsandarrays;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.text.Text;
import me.vehbi.loopsandarrays.util.math.Math;

import java.util.Arrays;

public class HelloController {
    public Text multiplesOfResult;
    public TextField multiplesOfInput;
    public TextField getMultiplesOfNum;
    public TextField getMultiplesOfMax;
    public TextField isEvenNum;
    public Text isEvenResult;
    public TextField isOddNum;
    public Text isOddResult;
    public TextField getFactorialNum;
    public TextField getPrimeFactorsNum;
    public Text getFactorialResult;
    public Text getPrimeFactorsResult;
    public TextField isDivisible;
    public Text isDivisibleResult;
    public TextField isDivisibleNum1;
    public TextField isDivisibleNum2;
    public TextField divideNum1;
    public TextField divideNum2;
    public Text divideResult;
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    public void runMultiplesOf() {
        System.out.println("Running runMulltiplesof");
        try {
            int num = Integer.parseInt(getMultiplesOfNum.getText());
            int max = Integer.parseInt(getMultiplesOfMax.getText());
            int[] multiples = Math.getMultiplesOf(num, max);
            multiplesOfResult.setText(Arrays.toString(multiples));
        } catch (Exception e) {
            multiplesOfResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }

    }

    public void runIsOdd(KeyEvent keyEvent) {
        try {
            int num = Integer.parseInt(isOddNum.getText());
            isOddResult.setText(String.valueOf(Math.isOdd(num)));
        } catch (Exception e) {
            isOddResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public void runIsEven(KeyEvent keyEvent) {
        try {
            int num = Integer.parseInt(isEvenNum.getText());
            isEvenResult.setText(String.valueOf(Math.isEven(num)));
        } catch (Exception e) {
            isEvenResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public void runGetFactorial(KeyEvent keyEvent) {
        try {
            int num = Integer.parseInt(getFactorialNum.getText());
            getFactorialResult.setText(String.valueOf(Math.getFactorial(num)));
        } catch (Exception e) {
            getFactorialResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public void runGetPrimeFactors(KeyEvent keyEvent) {
        try {
            int num = Integer.parseInt(getPrimeFactorsNum.getText());
            getPrimeFactorsResult.setText(String.valueOf(Math.getPrimeFactors(num)));
        } catch (Exception e) {
            getPrimeFactorsResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public void runIsDivisibleNum(KeyEvent keyEvent) {
        try {
            int n1 = Integer.parseInt(isDivisibleNum1.getText());
            int n2 = Integer.parseInt(isDivisibleNum2.getText());
            isDivisibleResult.setText(String.valueOf(Math.isDivisible(n1, n2)));
        } catch (Exception e) {
            isDivisibleResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public void runDivideDecimal(ActionEvent actionEvent) {
        try {
            int n1 = Integer.parseInt(divideNum1.getText());
            int n2 = Integer.parseInt(divideNum2.getText());
            divideResult.setText(String.valueOf(Math.divide(n1, n2, Math.DivideMethod.DECIMAL)));
        } catch (Exception e) {
            divideResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public void runDivideReducedProperFraction(ActionEvent actionEvent) {
        try {
            int n1 = Integer.parseInt(divideNum1.getText());
            int n2 = Integer.parseInt(divideNum2.getText());
            divideResult.setText(String.valueOf(Math.divide(n1, n2, Math.DivideMethod.REDUCED_PROPER)));
        } catch (Exception e) {
            divideResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public void runDivideReducedImproperFraction(ActionEvent actionEvent) {
        try {
            int n1 = Integer.parseInt(divideNum1.getText());
            int n2 = Integer.parseInt(divideNum2.getText());
            divideResult.setText(String.valueOf(Math.divide(n1, n2, Math.DivideMethod.REDUCED_IMPROPER)));
        } catch (Exception e) {
            divideResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}