package com.project.view;

import javafx.animation.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SplashScreen extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Load splash/logo image
        Image logoImage = new Image(getClass().getResource("/assets/finallogo1.png").toExternalForm());

        ImageView imageView = new ImageView(logoImage);
        imageView.setPreserveRatio(false);
        imageView.setFitWidth(1534);  // Changed from 1290 to 1534
        imageView.setFitHeight(800);  // Changed from 650 to 800

        StackPane root = new StackPane(imageView);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #1b0d2d, #361c4f);");

        Scene splashScene = new Scene(root, 1534, 800);  // Changed dimensions

        primaryStage.setScene(splashScene);
        primaryStage.setTitle("Splash Screen");
        primaryStage.show();

        // Create scale + fade animations
        ScaleTransition scale = new ScaleTransition(Duration.seconds(1.5), imageView);
        scale.setFromX(1.0);
        scale.setFromY(1.0);
        scale.setToX(1.2);
        scale.setToY(1.2);

        FadeTransition fade = new FadeTransition(Duration.seconds(1.5), imageView);
        fade.setFromValue(1.0);
        fade.setToValue(0.0);

        ParallelTransition animation = new ParallelTransition(scale, fade);
        animation.setDelay(Duration.seconds(1));

        animation.setOnFinished(e -> {
            try {
                // Directly replace content to avoid white flicker
                ChooseRolePage choosePage = new ChooseRolePage();
                choosePage.start(primaryStage);  // reuse same stage and scene
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        animation.play();
    }
}