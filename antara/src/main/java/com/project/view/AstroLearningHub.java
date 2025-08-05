package com.project.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class AstroLearningHub  {

    public Stage astroLearningHub(Stage stage) {
        VBox root = new VBox(30);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #000428;");
        root.setAlignment(Pos.TOP_CENTER);

        HBox navbar = createNavbar();
        root.getChildren().addAll(navbar, createBackIconRow());

        Label funFactsLabel = new Label("Fun Facts");
        funFactsLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 28)); // Increased font size
        funFactsLabel.setTextFill(Color.WHITE);

        HBox funFactsRow = new HBox(30); // Increased spacing
        funFactsRow.setAlignment(Pos.CENTER);

        VBox factCard1 = createFunFactCard("\u2648 Aries are known for their energy!", "assets\\fun-fact.png");
        VBox factCard2 = createFunFactCard("\uD83C\uDF15 Full moons can influence sleep.", "assets\\fun-fact.png");
        VBox factCard3 = createFunFactCard("\uD83D\uDD2D Astrology existed in Babylon.", "assets\\fun-fact.png");
        VBox factCard4 = createFunFactCard("\uD83C\uDF0C Your rising sign changes every 2 hours!", "assets\\fun-fact.png");

        // Set larger size for fact cards
        factCard1.setPrefSize(280, 160); // Increased from 220x140
        factCard2.setPrefSize(280, 160);
        factCard3.setPrefSize(280, 160);
        factCard4.setPrefSize(280, 160);

        funFactsRow.getChildren().addAll(factCard1, factCard2, factCard3, factCard4);

        VBox cardsContainer = new VBox(30); // Increased spacing
        cardsContainer.setAlignment(Pos.CENTER);

        VBox coursesCard = createYellowGlowCard("Astro Related Courses",
                "Tap to explore short astrology courses!",
                "assets\\book.png");
        coursesCard.setPrefWidth(1200); // Increased from 1000
        coursesCard.setOnMouseClicked(e -> showCoursesPopup());

        VBox didYouKnowCard = createYellowGlowCard("Did You Know",
                "Astrology was once a core subject in ancient universities.\n" +
                        "Doctors used astrology to understand planetary imbalances.\n" +
                        "NASA acknowledges the moon's effect on tides.\n" +
                        "Your star sign may have shifted due to Earth's wobble!",
                "assets\\faq.png");
        didYouKnowCard.setPrefWidth(1200); // Increased from 1000

        cardsContainer.getChildren().addAll(coursesCard, didYouKnowCard);

        root.getChildren().addAll(funFactsLabel, funFactsRow, cardsContainer);
        root.getChildren().add(createFooter());

        // Make the entire screen scrollable
        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);

        Scene scene = new Scene(scrollPane, 1534, 800); // Changed to 1534x800
        stage.setTitle("Astro Learning Hub");
        stage.setScene(scene);
        stage.show();
        return stage;
    }

    private HBox createBackIconRow() {
        ImageView backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/left-arrow.png")));
        backIcon.setFitWidth(40); // Increased from 30
        backIcon.setFitHeight(40); // Increased from 30
        backIcon.setCursor(Cursor.HAND);
        backIcon.setOnMouseClicked(e -> {
            try {
                Stage currentStage = (Stage) backIcon.getScene().getWindow();
                HomeView home = new HomeView();
                home.createHomeView(currentStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox box = new HBox(backIcon);
        box.setAlignment(Pos.TOP_LEFT);
        box.setPadding(new Insets(0, 0, 0, 30)); // Increased left padding
        return box;
    }

    private VBox createYellowGlowCard(String titleText, String bodyText, String iconPath) {
        VBox card = new VBox(15); // Increased spacing
        card.setPadding(new Insets(25)); // Increased padding
        card.setAlignment(Pos.TOP_LEFT);
        card.setStyle("-fx-background-color: white;"
                + "-fx-border-color: yellow;"
                + "-fx-border-width: 2;"
                + "-fx-border-radius: 10;"
                + "-fx-background-radius: 10;"
                + "-fx-effect: dropshadow(gaussian, yellow, 10, 0.3, 0, 0);");

        ImageView icon = new ImageView(new Image(iconPath));
        icon.setFitWidth(40); // Increased from 30
        icon.setFitHeight(40); // Increased from 30

        Label title = new Label(titleText);
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 22)); // Increased font size
        title.setTextFill(Color.BLACK);

        Label body = new Label(bodyText);
        body.setFont(Font.font("Arial", 15)); // Increased font size
        body.setTextFill(Color.BLACK);
        body.setWrapText(true);

        card.getChildren().addAll(icon, title, body);
        return card;
    }

    private VBox createFunFactCard(String factText, String iconPath) {
        VBox card = new VBox(15); // Increased spacing
        card.setPadding(new Insets(20)); // Increased padding
        card.setAlignment(Pos.TOP_LEFT);
        card.setStyle("-fx-background-color: white;"
                + "-fx-border-color: yellow;"
                + "-fx-border-width: 2;"
                + "-fx-background-radius: 15;"
                + "-fx-border-radius: 15;"
                + "-fx-effect: dropshadow(gaussian, yellow, 10, 0.2, 0, 0);");

        ImageView icon = new ImageView(new Image(iconPath));
        icon.setFitWidth(35); // Increased from 28
        icon.setFitHeight(35); // Increased from 28

        Label fact = new Label(factText);
        fact.setFont(Font.font("Arial", FontWeight.BOLD, 15)); // Increased font size
        fact.setTextFill(Color.BLACK);
        fact.setWrapText(true);

        card.getChildren().addAll(icon, fact);
        return card;
    }

    private void showCoursesPopup() {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Astro Courses");

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);

        VBox popupRoot = new VBox(25); // Increased spacing
        popupRoot.setPadding(new Insets(25)); // Increased padding
        popupRoot.setStyle("-fx-background-color: #021B3A;");

        Button backBtn = new Button("\u2190 Back");
        backBtn.setFont(Font.font("Arial", FontWeight.BOLD, 15)); // Increased font size
        backBtn.setStyle("-fx-background-color: #021B3A; -fx-text-fill: white;");
        backBtn.setOnAction(e -> popupStage.close());

        Label coursesLabel = new Label("Courses");
        coursesLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 22)); // Increased font size
        coursesLabel.setTextFill(Color.WHITE);

        FlowPane coursePane = new FlowPane(20, 20); // Increased spacing
        coursePane.setAlignment(Pos.CENTER);

        String[][] courseData = {
                {"Zodiac Basics", "4.5"},
                {"Birth Chart Reading", "4.2"},
                {"Lunar Phases", "4.7"},
                {"Planetary Influence", "4.4"},
                {"Astro Compatibility", "4.3"},
                {"Horoscope Making", "4.6"},
                {"Astro History", "4.1"},
                {"Retrogrades & Effects", "4.0"}
        };

        for (String[] data : courseData) {
            VBox courseCard = createCourseCard(data[0], data[1]);
            courseCard.setPrefSize(220, 160); // Increased from 180x140
            coursePane.getChildren().add(courseCard);
        }

        popupRoot.getChildren().addAll(backBtn, coursesLabel, coursePane);
        scrollPane.setContent(popupRoot);

        Scene popupScene = new Scene(scrollPane, 900, 700); // Increased size
        popupStage.setScene(popupScene);
        popupStage.showAndWait();
    }

    private VBox createCourseCard(String courseTitle, String rating) {
        VBox card = new VBox(10); // Increased spacing
        card.setPadding(new Insets(20)); // Increased padding
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: white;"
                + "-fx-border-color: yellow;"
                + "-fx-border-width: 2;"
                + "-fx-background-radius: 10;"
                + "-fx-border-radius: 10;"
                + "-fx-effect: dropshadow(gaussian, yellow, 8, 0.3, 0, 0);");

        Label title = new Label(courseTitle);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 16)); // Increased font size
        title.setTextFill(Color.BLACK);

        Label ratingLabel = new Label("Rating: " + rating + " ★");
        ratingLabel.setFont(Font.font("Arial", 14)); // Increased font size
        ratingLabel.setTextFill(Color.GRAY);

        Button startNowButton = new Button("Start Now");
        startNowButton.setStyle("-fx-background-color: #021B3A; -fx-text-fill: white;");
        startNowButton.setOnAction(e -> showCourseSwipePages(courseTitle));

        card.getChildren().addAll(title, ratingLabel, startNowButton);
        return card;
    }

    private void showCourseSwipePages(String courseTitle) {
        Stage courseStage = new Stage();
        courseStage.initModality(Modality.APPLICATION_MODAL);
        courseStage.setTitle(courseTitle);

        List<String> pages = new ArrayList<>();
        pages.add("Welcome to " + courseTitle + "!\n\nAstrology is the ancient study of the stars and their effect on our personalities and lives.");
        pages.add("Zodiac signs represent personality traits and are divided among fire, earth, air, and water elements.");
        pages.add("Each zodiac sign is ruled by a planet, which governs its energies and influences.");
        pages.add("Learn how to interpret sun, moon, and rising signs to understand yourself and others better.");
        pages.add("Discover how planetary movements like retrogrades affect human behavior.");
        pages.add("You've completed " + courseTitle + "!");

        final int[] index = {0};

        VBox pageRoot = new VBox(25); // Increased spacing
        pageRoot.setPadding(new Insets(25)); // Increased padding
        pageRoot.setStyle("-fx-background-color: #021B3A;");
        pageRoot.setPrefWidth(650); // Increased from 550

        Label titleLabel = new Label(courseTitle);
        titleLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 22)); // Increased font size
        titleLabel.setTextFill(Color.AQUA);

        TextArea contentArea = new TextArea(pages.get(index[0]));
        contentArea.setWrapText(true);
        contentArea.setEditable(false);
        contentArea.setPrefHeight(350); // Increased height
        contentArea.setStyle("-fx-control-inner-background: #032D58; -fx-text-fill: lightcyan;");

        ScrollPane scrollPane = new ScrollPane(contentArea);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-border-color: transparent;");

        Button prevBtn = new Button("Previous");
        Button nextBtn = new Button("Next");
        Button backBtn = new Button("\u2190 Back");
        backBtn.setStyle("-fx-background-color: #005b96; -fx-text-fill: white;");
        backBtn.setOnAction(e -> courseStage.close());

        nextBtn.setOnAction(e -> {
            if (index[0] < pages.size() - 1) {
                index[0]++;
                contentArea.setText(pages.get(index[0]));
                if (index[0] == pages.size() - 1) {
                    showCompletionDialog(courseTitle);
                }
            }
        });

        prevBtn.setOnAction(e -> {
            if (index[0] > 0) {
                index[0]--;
                contentArea.setText(pages.get(index[0]));
            }
        });

        HBox buttonRow = new HBox(20, backBtn, prevBtn, nextBtn); // Increased spacing
        buttonRow.setAlignment(Pos.CENTER);

        pageRoot.getChildren().addAll(titleLabel, scrollPane, buttonRow);

        Scene scene = new Scene(pageRoot, 1534, 800); // Increased size
        courseStage.setScene(scene);
        courseStage.showAndWait();
    }

    private void showCompletionDialog(String courseTitle) {
        Dialog<String> dialog = new Dialog<>();
        dialog.setTitle("Course Completed");

        ButtonType closeType = new ButtonType("Close", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().add(closeType);

        VBox box = new VBox(15); // Increased spacing
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(20)); // Increased padding

        Label msg = new Label("\u2705 You completed " + courseTitle + " successfully!");
        msg.setFont(Font.font("Arial", FontWeight.BOLD, 16)); // Increased font size
        msg.setTextFill(Color.GREEN);

        box.getChildren().addAll(msg);
        dialog.getDialogPane().setContent(box);

        dialog.showAndWait();
    }

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(40); // Increased spacing
        navbar.setAlignment(Pos.CENTER);
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(25, 50, 50, 50)); // Increased padding

        ImageView logo = createCircularImage("assets/images/Homelogo.jpg", 40); // Increased size
        Circle border = new Circle(25); // Increased size
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.GOLDENROD);
        border.setStrokeWidth(3);
        StackPane homelogo = new StackPane(border, logo);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 36)); // Increased font size
        brandName.setStyle("-fx-text-fill: GOLDENROD;");

        HBox logoTextBox = new HBox(15, homelogo, brandName); // Increased spacing
        logoTextBox.setAlignment(Pos.CENTER_LEFT);

        Circle whiteBorder = new Circle(25); // Increased size
        whiteBorder.setFill(Color.TRANSPARENT);
        whiteBorder.setStroke(Color.GOLDENROD);
        whiteBorder.setStrokeWidth(3);
        StackPane profile = new StackPane(whiteBorder);

        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, spacerRight, profile);
        return navbar;
    }

    private ImageView createCircularImage(String path, double size) {
        Image image;
        try {
            image = new Image(getClass().getResourceAsStream("/" + path));
            if (image.isError()) throw new Exception();
        } catch (Exception e) {
            System.out.println("Image not found or invalid: " + path);
            image = new Image("assets\\calendar.png");
        }

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(size);
        imageView.setFitHeight(size);
        imageView.setPreserveRatio(true);
        return imageView;
    }

    private VBox createFooter() {
        VBox footer = new VBox(25); // Increased spacing
        footer.setPadding(new Insets(40)); // Increased padding
        footer.setAlignment(Pos.CENTER);

        HBox content = new HBox(150); // Increased spacing
        content.setAlignment(Pos.TOP_CENTER);

        VBox contactBox = new VBox(15); // Increased spacing
        Label title = new Label("Antara");
        title.setFont(Font.font("Arial", 22)); // Increased font size
        title.setTextFill(Color.WHITE);
        contactBox.getChildren().addAll(
                title,
                createLabel("Maharashtra"),
                createLabel("Pune, Narhe 411041"),
                createLabel("Phone: 9999999999"),
                createLabel("Email: Antara@gmail.com")
        );

        HBox socialIcons = new HBox(15); // Increased spacing
        socialIcons.setAlignment(Pos.CENTER_LEFT);
        socialIcons.getChildren().addAll(
                createSocialIcon("assets\\calendar.png"),
                createSocialIcon("assets\\calendar.png"),
                createSocialIcon("assets\\calendar.png"),
                createSocialIcon("assets\\calendar.png")
        );
        contactBox.getChildren().add(socialIcons);

        VBox linksBox = new VBox(15); // Increased spacing
        Label linksTitle = new Label("Useful Links");
        linksTitle.setFont(Font.font("Arial", 22)); // Increased font size
        linksTitle.setTextFill(Color.WHITE);
        linksBox.getChildren().addAll(
                linksTitle,
                createLabel("About us"),
                createLabel("Gemstones"),
                createLabel("Talk with Astrologer"),
                createLabel("Kundli Reading"),
                createLabel("Astro learning hub"),
                createLabel("Career Guidance"),
                createLabel("Calculators")
        );

        VBox servicesBox = new VBox(15); // Increased spacing
        Label servicesTitle = new Label("Help & Support");
        servicesTitle.setFont(Font.font("Arial", 22)); // Increased font size
        servicesTitle.setTextFill(Color.WHITE);
        servicesBox.getChildren().addAll(
                servicesTitle,
                createLabel("Certified Stone"),
                createLabel("How to choose a Stone"),
                createLabel("Shipping Info"),
                createLabel("Customer Support"),
                createLabel("Graphic Design")
        );

        content.getChildren().addAll(contactBox, linksBox, servicesBox);
        Label copyrightLabel = new Label("©️ Copyright Antara. All Rights Reserved");
        copyrightLabel.setStyle("-fx-text-fill: white;");
        copyrightLabel.setPadding(new Insets(30)); // Increased padding

        footer.getChildren().addAll(content, copyrightLabel);
        return footer;
    }

    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", 14)); // Added font size
        label.setTextFill(Color.WHITE);
        return label;
    }

    private ImageView createSocialIcon(String iconFile) {
        String path = "antara\\src\\main\\resources\\assets" + iconFile;
        InputStream iconStream = getClass().getResourceAsStream(path);

        if (iconStream == null) {
            System.err.println("❌ Could not load image: " + path);
            return new ImageView();
        }

        Image image = new Image(iconStream);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(30); // Increased size
        imageView.setFitHeight(30); // Increased size
        return imageView;
    }
}