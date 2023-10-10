package me.vehbi.loopsandarrays;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Text;
import me.vehbi.loopsandarrays.util.ArrayUtil;
import me.vehbi.loopsandarrays.util.cipher.AtBash;
import me.vehbi.loopsandarrays.util.cipher.Caesar;
import me.vehbi.loopsandarrays.util.dice.Dice;
import me.vehbi.loopsandarrays.util.math.Math;

import java.util.Arrays;

public class HelloController {
    @FXML
    private Text multiplesOfResult;
    @FXML
    private TextField getMultiplesOfNum;
    @FXML
    private TextField getMultiplesOfMax;
    @FXML
    private TextField isEvenNum;
    @FXML
    private Text isEvenResult;
    @FXML
    private TextField isOddNum;
    @FXML
    private Text isOddResult;
    @FXML
    private TextField getFactorialNum;
    @FXML
    private TextField getPrimeFactorsNum;
    @FXML
    private Text getFactorialResult;
    @FXML
    private Text getPrimeFactorsResult;
    @FXML
    private Text isDivisibleResult;
    @FXML
    private TextField isDivisibleNum1;
    @FXML
    private TextField isDivisibleNum2;
    @FXML
    private TextField divideNum1;
    @FXML
    private TextField divideNum2;
    @FXML
    private Text divideResult;
    @FXML
    private TextField gcfNum;
    @FXML
    private Text gcfResult;
    @FXML
    private TextField gcfNum2;
    @FXML
    private TextField caesarEncodeData;
    @FXML
    private TextField caesarEncodeShift;
    @FXML
    private Text caesarEncodeResult;
    @FXML
    private TextField caesarDecodeShift;
    @FXML
    private TextField caesarDecodeData;
    @FXML
    private Text caesarDecodeResult;
    @FXML
    private ListView<String> caesarEncodeAllList;
    @FXML
    private TextField caesarEncodeAllText;
    @FXML
    private TextField atbashEncodeData;
    @FXML
    private Text atbashEncodeResult;
    @FXML
    private TextField atbashDecodeData;
    @FXML
    private Text atbashDecodeResult;
    @FXML
    private TextField isWordInThereWord;
    @FXML
    private Text isWordInThereResult;
    @FXML
    private TextField positionOfWord;
    @FXML
    private Text positionOfWordResult;
    @FXML
    private TextField wordToAdd;
    @FXML
    private ListView<String> words;
    @FXML
    private TextField searchPartialWordWord;
    @FXML
    private ListView<String> partialWorldOutcome;
    @FXML
    private TextField getSumsOfDieFaces;
    @FXML
    private TextField getSumsOfDieDice;
    @FXML
    private TextField getSumsOfDieRolls;
    @FXML
    private Text getSumsOfDieResult;
    @FXML
    private TextField getMaxMinAvgOfGetSumsOfDieFaces;
    @FXML
    private TextField getMaxMinAvgOfGetSumsOfDieDice;
    @FXML
    private TextField getMaxMinAvgOfGetSumsOfDieRolls;
    @FXML
    private Text getMaxMinAvgOfGetSumsOfDieResult;
    @FXML
    private TextField getSumFrequencyFaces;
    @FXML
    private TextField getSumFrequencyDice;
    @FXML
    private TextField getSumFrequencyRolls;
    @FXML
    private Text getSumFrequencyResult;
    @FXML
    private TextField runGetWeightedSumsOfDieFaces;
    @FXML
    private TextField getWeightedSumsOfDieDice;
    @FXML
    private TextField getWeightedSumsOfDieRolls;
    @FXML
    private Text getWeightedSumsOfDieResult;
    @FXML
    private TextField getWeightedSumsOfDieWeightedFace;

    @FXML
    private void initialize() {
        System.out.println("Initializing");
        words.getItems().addAll("hello", "world", "this", "is", "a", "test", "cortez", "john");
    }

    @FXML
    private void runMultiplesOf() {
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
    @FXML
    private void runIsOdd() {
        try {
            int num = Integer.parseInt(isOddNum.getText());
            isOddResult.setText(String.valueOf(Math.isOdd(num)));
        } catch (Exception e) {
            isOddResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runIsEven() {
        try {
            int num = Integer.parseInt(isEvenNum.getText());
            isEvenResult.setText(String.valueOf(Math.isEven(num)));
        } catch (Exception e) {
            isEvenResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
    @FXML
    private void runGetFactorial() {
        try {
            int num = Integer.parseInt(getFactorialNum.getText());
            getFactorialResult.setText(String.valueOf(Math.getFactorial(num)));
        } catch (Exception e) {
            getFactorialResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runGetPrimeFactors() {
        try {
            int num = Integer.parseInt(getPrimeFactorsNum.getText());
            getPrimeFactorsResult.setText(String.valueOf(Math.getPrimeFactors(num)));
        } catch (Exception e) {
            getPrimeFactorsResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runIsDivisibleNum() {
        try {
            int n1 = Integer.parseInt(isDivisibleNum1.getText());
            int n2 = Integer.parseInt(isDivisibleNum2.getText());
            isDivisibleResult.setText(String.valueOf(Math.isDivisible(n1, n2)));
        } catch (Exception e) {
            isDivisibleResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runDivideDecimal() {
        try {
            int n1 = Integer.parseInt(divideNum1.getText());
            int n2 = Integer.parseInt(divideNum2.getText());
            divideResult.setText(String.valueOf(Math.divide(n1, n2, Math.DivideMethod.DECIMAL)));
        } catch (Exception e) {
            divideResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runDivideReducedProperFraction() {
        try {
            int n1 = Integer.parseInt(divideNum1.getText());
            int n2 = Integer.parseInt(divideNum2.getText());
            divideResult.setText(String.valueOf(Math.divide(n1, n2, Math.DivideMethod.REDUCED_PROPER)));
        } catch (Exception e) {
            divideResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runDivideReducedImproperFraction() {
        try {
            int n1 = Integer.parseInt(divideNum1.getText());
            int n2 = Integer.parseInt(divideNum2.getText());
            divideResult.setText(String.valueOf(Math.divide(n1, n2, Math.DivideMethod.REDUCED_IMPROPER)));
        } catch (Exception e) {
            divideResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runGcf() {
        try {
            int n1 = Integer.parseInt(gcfNum.getText());
            int n2 = Integer.parseInt(gcfNum2.getText());
            gcfResult.setText(String.valueOf(Math.gcd(n1, n2)));
        } catch (Exception e) {
            gcfResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runCaesarEncode() {
        try {
            String data = caesarEncodeData.getText();
            int shift = Integer.parseInt(caesarEncodeShift.getText());
            caesarEncodeResult.setText(Caesar.encode(data, shift));
        } catch (Exception e) {
            caesarEncodeResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runCaesarDecode() {
        try {
            String data = caesarDecodeData.getText();
            int shift = Integer.parseInt(caesarDecodeShift.getText());
            caesarDecodeResult.setText(Caesar.decode(data, shift));
        } catch (Exception e) {
            caesarDecodeResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runCaesarEncodeAll() {
        try {
            String data = caesarEncodeAllText.getText();
            caesarEncodeAllList.getItems().clear();
            for (int i = 0; i < 26; i++) {
                caesarEncodeAllList.getItems().add(String.format(
                        "%s - %s", i, Caesar.encode(data, i)));
            }
        } catch (Exception e) {
            caesarEncodeAllList.getItems().add(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runAtbashDecode() {
        try {
            String data = atbashDecodeData.getText();
            atbashDecodeResult.setText(AtBash.decode(data));
        } catch (Exception e) {
            atbashDecodeResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runAtbashEncode() {
        try {
            String data = atbashEncodeData.getText();
            atbashEncodeResult.setText(AtBash.encode(data));
        } catch (Exception e) {
            atbashEncodeResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runPositionOfWord() {
        try {
            String word = positionOfWord.getText();
            String[] words = this.words.getItems().toArray(new String[0]);
            positionOfWordResult.setText(String.valueOf(ArrayUtil.indexOf(words, word)));
        } catch (Exception e) {
            positionOfWordResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runIsWordInThere() {
        try {
            String word = isWordInThereWord.getText();
            String[] words = this.words.getItems().toArray(new String[0]);
            isWordInThereResult.setText(String.valueOf(ArrayUtil.contains(words, word)));
        } catch (Exception e) {
            isWordInThereResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runAddWord() {
        try {
            String word = wordToAdd.getText();
            words.getItems().add(word);
        } catch (Exception e) {
            words.getItems().add(e.getClass().getSimpleName() + ": " + e.getMessage());
        }

    }

    @FXML
    private void runSearchPartialWorld() {
        try {
            String word = searchPartialWordWord.getText();
            String[] words = this.words.getItems().toArray(new String[0]);
            partialWorldOutcome.getItems().clear();
            partialWorldOutcome.getItems().addAll(ArrayUtil.findPartial(words, word));
        } catch (Exception e) {
            partialWorldOutcome.getItems().add(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runGetSumsOfDie() {
        try {
            int faces = Integer.parseInt(getSumsOfDieFaces.getText());
            int dice = Integer.parseInt(getSumsOfDieDice.getText());
            int rolls = Integer.parseInt(getSumsOfDieRolls.getText());
            int[] sums = Dice.getSumsOfDie(faces, dice, rolls);
            getSumsOfDieResult.setText(Arrays.toString(sums));
        } catch (Exception e) {
            getSumsOfDieResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runGetMaxMinAvgOfGetSumsOfDie() {
        try {
            int faces = Integer.parseInt(getMaxMinAvgOfGetSumsOfDieFaces.getText());
            int dice = Integer.parseInt(getMaxMinAvgOfGetSumsOfDieDice.getText());
            int rolls = Integer.parseInt(getMaxMinAvgOfGetSumsOfDieRolls.getText());
            Dice.MaxMinAvg maxMinAvg = Dice.getMaxMinAvgOfGetSumsOfDie(faces, dice, rolls);
            getMaxMinAvgOfGetSumsOfDieResult.setText(String.format(
                    "Max: %s, Min: %s, Avg: %s", maxMinAvg.max(), maxMinAvg.min(), maxMinAvg.avg()));
        } catch (Exception e) {
            getMaxMinAvgOfGetSumsOfDieResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runGetSumFrequency() {
        try {
            int faces = Integer.parseInt(getSumFrequencyFaces.getText());
            int dice = Integer.parseInt(getSumFrequencyDice.getText());
            int rolls = Integer.parseInt(getSumFrequencyRolls.getText());
            int[] sumFrequency = Dice.getSumFrequency(faces, dice, rolls);
            getSumFrequencyResult.setText(Arrays.toString(sumFrequency));
        } catch (Exception e) {
            getSumFrequencyResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @FXML
    private void runGetWeightedSumsOfDie() {
        try {
            int faces = Integer.parseInt(runGetWeightedSumsOfDieFaces.getText());
            int dice = Integer.parseInt(getWeightedSumsOfDieDice.getText());
            int rolls = Integer.parseInt(getWeightedSumsOfDieRolls.getText());
            int weightedFace = Integer.parseInt(getWeightedSumsOfDieWeightedFace.getText());
            int[] sums = Dice.getWeightedSumsOfDie(faces, dice, rolls, weightedFace);
            getWeightedSumsOfDieResult.setText(Arrays.toString(sums));
        } catch (Exception e) {
            getWeightedSumsOfDieResult.setText(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}