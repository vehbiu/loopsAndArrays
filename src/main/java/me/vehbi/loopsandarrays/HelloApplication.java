package me.vehbi.loopsandarrays;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import me.vehbi.loopsandarrays.cipher.Ceaser;
import me.vehbi.loopsandarrays.math.Math;

import java.io.IOException;
import java.util.ArrayList;

public class HelloApplication extends Application {
    public static void test() {
        /* 1a - Multiples of the number */
        assert Math.getMultiplesOf(1).equals(new ArrayList<Integer>() {{
            add(1);
        }});
        assert Math.getMultiplesOf(5).equals(new ArrayList<Integer>() {{
            add(1); add(5);
        }});
        assert Math.getMultiplesOf(10).equals(new ArrayList<Integer>() {{
            add(1); add(2); add(5); add(10);
        }});

        System.out.println(Math.getPrimeFactors((20)));
//        System.out.println(Ceaser.encode("Test", 12));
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