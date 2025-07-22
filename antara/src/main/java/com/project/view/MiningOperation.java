package com.project.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.BoxBlur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.scene.control.ScrollPane;

public class MiningOperation {

    public static void show() {
        Stage popup = new Stage(StageStyle.TRANSPARENT);
        popup.initModality(Modality.APPLICATION_MODAL);

        // Main container for popup
        VBox container = new VBox(30);
        container.setAlignment(Pos.TOP_CENTER);
        container.setPadding(new Insets(30));
        container.setStyle("-fx-background-color: rgba(255,255,255,0.97); -fx-background-radius: 20;");
        container.setMaxWidth(1200);
        container.setMaxHeight(500);

        Label title = new Label("Mining Operation Flowchart");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#1A1A2E"));

        HBox stepsBox = new HBox(30);
        stepsBox.setPadding(new Insets(20));
        stepsBox.setAlignment(Pos.CENTER_LEFT);

        stepsBox.getChildren().addAll(
                createCard("Step 1", "Geological Survey", "assets/geogrphicalsurvey.png"),
                createCard("Step 2", "Site Preparation", "assets/site.png"),
                createCard("Step 3", "Extraction", "assets/extraction.png"),
                createCard("Step 4", "Processing", "assets/processing.png"),
                createCard("Step 5", "Transportation", "assets/transporation.png")
        );

        // Scroll pane to enable horizontal scrolling
        ScrollPane scrollPane = new ScrollPane(stepsBox);
        scrollPane.setFitToHeight(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
        scrollPane.setPrefViewportHeight(300);

        // Back/Close button
        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color: #1A1A2E; -fx-text-fill: white; -fx-padding: 8 20; -fx-background-radius: 10;");
        backBtn.setOnAction(e -> popup.close());

        container.getChildren().addAll(title, scrollPane, backBtn);

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);"); // Simulate background blur
        root.getChildren().add(container);
        StackPane.setAlignment(container, Pos.CENTER);

        Scene scene = new Scene(root, 1920, 650);
        scene.setFill(Color.TRANSPARENT);
        popup.setScene(scene);
        popup.showAndWait();
    }

    private static VBox createCard(String stepNo, String stepText, String imagePath) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(15));
        card.setStyle(
                "-fx-background-color: #ffffff; " +
                "-fx-background-radius: 15; " +
                "-fx-border-color: #cccccc; " +
                "-fx-border-radius: 15; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 8, 0, 0, 4);"
        );
        card.setPrefSize(200, 250);

        Label stepLabel = new Label(stepNo);
        stepLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        stepLabel.setTextFill(Color.web("#333"));

        ImageView imageView = new ImageView();
        try {
            imageView.setImage(new Image(imagePath));
        } catch (Exception e) {
            imageView.setImage(new Image("assets/default.png")); // fallback
        }
        imageView.setFitWidth(140);
        imageView.setFitHeight(120);
        imageView.setPreserveRatio(true);

        Label textLabel = new Label(stepText);
        textLabel.setWrapText(true);
        textLabel.setFont(Font.font("Arial", 13));
        textLabel.setTextFill(Color.web("#444"));
        textLabel.setMaxWidth(160);
        textLabel.setAlignment(Pos.CENTER);

        card.getChildren().addAll(stepLabel, imageView, textLabel);
        return card;
    }
}
