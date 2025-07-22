package com.project.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class CoursesView {

    private int currentPage = 0;
    private final String[] contentPages = {
        "Welcome to Zodiac Basics!\n\n" +
        "Astrology is the ancient study of celestial bodies and their influence on human behavior. " +
        "The zodiac is divided into twelve signs, each associated with certain traits and tendencies. " +
        "These signs are further classified into elements like fire, earth, air, and water.\n\n" +
        "The origins of zodiac study date back to Babylonian astronomy. Western astrology focuses on sun signs, " +
        "while Vedic astrology emphasizes moon signs.\n\n" +
        "Understanding your zodiac sign can help you better understand your personality and approach to life, love, and career. " +
        "Each sign has unique ruling planets, symbols, and myths associated with it.\n\n" +
        "This course will guide you through all the basics to advanced concepts in an interactive and visual format. " +
        "Let’s begin the cosmic journey!",

        "Page 2 Content: Fire Signs (Aries, Leo, Sagittarius) are passionate, dynamic, and temperamental. " +
        "They get angry quickly but forgive easily. They are adventurous, energetic, and love being the center of attention.",

        "Page 3 Content: Earth Signs (Taurus, Virgo, Capricorn) are grounded, loyal, and stable. They value material security and are dependable and practical."
        // Add more pages as needed
    };

    public void start(Stage stage) {
        stage.setTitle("Zodiac Basics");

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #001f3f;");

        // Top bar with Back Button
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER_LEFT);

        Button backButton = new Button("← Back");
        backButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        backButton.setStyle("-fx-background-color: #003366; -fx-text-fill:#ffff;");
        backButton.setOnAction(e -> stage.close());

        topBar.getChildren().add(backButton);
        root.setTop(topBar);

        // Title
        Label titleLabel = new Label("Zodiac Basics");
        titleLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 22));
       titleLabel.setTextFill(Color.WHITE);

        // Scrollable content area
        Label contentLabel = new Label(contentPages[currentPage]);
        contentLabel.setWrapText(true);
        contentLabel.setFont(Font.font("Arial", 15));
        contentLabel.setTextFill(Color.LIGHTGRAY);
        contentLabel.setPadding(new Insets(10));

        ScrollPane scrollPane = new ScrollPane(contentLabel);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(250);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        // Page indicator
        Label pageIndicator = new Label("Page 1 of " + contentPages.length);
        pageIndicator.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        pageIndicator.setTextFill(Color.LIGHTSKYBLUE);

        // Navigation buttons
        Button prevButton = new Button("Previous");
        Button nextButton = new Button("Next");

        prevButton.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
        nextButton.setFont(Font.font("Arial", FontWeight.NORMAL, 13));

        prevButton.setDisable(true); // Initially disabled

        prevButton.setOnAction(e -> {
            if (currentPage > 0) {
                currentPage--;
                contentLabel.setText(contentPages[currentPage]);
                pageIndicator.setText("Page " + (currentPage + 1) + " of " + contentPages.length);
            }
            nextButton.setDisable(currentPage == contentPages.length - 1);
            prevButton.setDisable(currentPage == 0);
        });

        nextButton.setOnAction(e -> {
            if (currentPage < contentPages.length - 1) {
                currentPage++;
                contentLabel.setText(contentPages[currentPage]);
                pageIndicator.setText("Page " + (currentPage + 1) + " of " + contentPages.length);
            }
            nextButton.setDisable(currentPage == contentPages.length - 1);
            prevButton.setDisable(currentPage == 0);
        });

        HBox navButtons = new HBox(15, prevButton, nextButton);
        navButtons.setAlignment(Pos.CENTER);

        VBox centerBox = new VBox(15, titleLabel, scrollPane, pageIndicator, navButtons);
        centerBox.setAlignment(Pos.TOP_CENTER);
        centerBox.setPadding(new Insets(10));

        root.setCenter(centerBox);

        Scene scene = new Scene(root, 500, 400);
        stage.setScene(scene);
        stage.show();
    }
}
