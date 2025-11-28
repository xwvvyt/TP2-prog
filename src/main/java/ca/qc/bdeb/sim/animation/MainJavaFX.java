package ca.qc.bdeb.sim.animation;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.Random;

public class MainJavaFX extends Application {
    public static final double WIDTH = 1500, HEIGHT = 580;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        var root = new Pane();
        var scene = new Scene(root, WIDTH, HEIGHT);
        var canvas = new Canvas(WIDTH, HEIGHT);
        root.getChildren().add(canvas);
        var context = canvas.getGraphicsContext2D();

//        Flocon[] flocons = new Flocon[1000];
//
//        for (int i = 0; i < flocons.length; i++) {
//            Random rnd = new Random();
//            int choix = rnd.nextInt(3);
//
//            switch (choix) {
//                case 0 -> flocons[i] = new Flocon();
//                case 1 -> flocons[i] = new Grele();
//                case 2 -> flocons[i] = new FloconOscillant();
//            }
//        }

        Partie partie = new Partie();

        var timer = new AnimationTimer() {
            long dernierTemps = System.nanoTime();
            @Override
            public void handle(long temps) {
                double deltaTemps = (temps - dernierTemps) * 1e-9;
                partie.update(deltaTemps);
                partie.draw(context, partie.getCamera());
                dernierTemps = temps;
            }
        };
        timer.start();

        //***********************************************************************************************//
        scene.setOnKeyPressed((e) -> {
            if (e.getCode() == KeyCode.Z) {
                // Z pour lancer un journal vers le haut

            } else {
                Input.setKeyPressed(e.getCode(), true);
            }
        });
        //**********************************************************************************************//
        scene.setOnKeyPressed((e) -> {
            if (e.getCode() == KeyCode.X) {
                // X pour lancer un journal vers l’avant
                Platform.exit();
            } else {
                Input.setKeyPressed(e.getCode(), true);
            }
        });
        //*********************************************************************************************//





        scene.setOnKeyPressed((e) -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                // Ferme JavaFX
                Platform.exit();
            } else {

                Input.setKeyPressed(e.getCode(), true);
            }
        });
        scene.setOnKeyReleased((e) -> {
            Input.setKeyPressed(e.getCode(), false);
        });

        primaryStage.setScene(scene);
        primaryStage.setTitle("Animations!");
        primaryStage.show();
    }
}