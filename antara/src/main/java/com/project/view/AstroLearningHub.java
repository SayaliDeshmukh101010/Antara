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
        funFactsLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 24));
        funFactsLabel.setTextFill(Color.BLACK);

        HBox funFactsRow = new HBox(20);
        funFactsRow.setAlignment(Pos.CENTER);

        VBox factCard1 = createFunFactCard("\u2648 Aries are known for their energy!", "assets\\fun-fact.png");
        VBox factCard2 = createFunFactCard("\uD83C\uDF15 Full moons can influence sleep.", "assets\\fun-fact.png");
        VBox factCard3 = createFunFactCard("\uD83D\uDD2D Astrology existed in Babylon.", "assets\\fun-fact.png");
        VBox factCard4 = createFunFactCard("\uD83C\uDF0C Your rising sign changes every 2 hours!", "assets\\fun-fact.png");

        funFactsRow.getChildren().addAll(factCard1, factCard2, factCard3, factCard4);

        VBox cardsContainer = new VBox(20);
        cardsContainer.setAlignment(Pos.CENTER);

        VBox coursesCard = createYellowGlowCard("Astro Related Courses",
                "Tap to explore short astrology courses!",
                "assets\\book.png");
        coursesCard.setOnMouseClicked(e -> showCoursesPopup());

        VBox didYouKnowCard = createYellowGlowCard("Did You Know",
                "Astrology was once a core subject in ancient universities.\n" +
                        "Doctors used astrology to understand planetary imbalances.\n" +
                        "NASA acknowledges the moon's effect on tides.\n" +
                        "Your star sign may have shifted due to Earth's wobble!",
                "assets\\faq.png");

        cardsContainer.getChildren().addAll(coursesCard, didYouKnowCard);

        root.getChildren().addAll(funFactsLabel, funFactsRow, cardsContainer);
        root.getChildren().add(createFooter());

        // ✅ Make the entire screen scrollable
        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        //scrollPane.setStyle("-fx-background: white;");

        Scene scene = new Scene(scrollPane, 1290, 650);
        stage.setTitle("Astro Learning Hub");
        stage.setScene(scene);
        stage.show();
        return stage;
    }

    private HBox createBackIconRow() {
    ImageView backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/left_arrow_white.png")));
    backIcon.setFitWidth(30);
    backIcon.setFitHeight(30);
    backIcon.setCursor(javafx.scene.Cursor.HAND);
    backIcon.setOnMouseClicked(e -> {
        System.out.println("🔙 Back icon clicked");
        try {
        Stage currentStage = (Stage) backIcon.getScene().getWindow();
        HomeView home = new HomeView();
        home.createHomeView(currentStage); // Navigate to HomeView (must extend Application or similar)
    } catch (Exception ex) {
        ex.printStackTrace();
    }
        // Add navigation logic here
    });

    HBox box = new HBox(backIcon);
    box.setAlignment(Pos.TOP_LEFT);
    box.setPadding(new Insets(0, 0, 0, 20)); // Adjust left padding if needed
    return box;
}

    private VBox createYellowGlowCard(String titleText, String bodyText, String iconPath) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setPrefWidth(1000);
        card.setAlignment(Pos.TOP_LEFT);
        card.setStyle("-fx-background-color: white;"
                + "-fx-border-color: yellow;"
                + "-fx-border-width: 2;"
                + "-fx-border-radius: 10;"
                + "-fx-background-radius: 10;"
                + "-fx-effect: dropshadow(gaussian, yellow, 10, 0.3, 0, 0);");

        ImageView icon = new ImageView(new Image(iconPath));
        icon.setFitWidth(30);
        icon.setFitHeight(30);

        Label title = new Label(titleText);
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 18));
        title.setTextFill(Color.BLACK);

        Label body = new Label(bodyText);
        body.setFont(Font.font("Arial", 13));
        body.setTextFill(Color.BLACK);
        body.setWrapText(true);

        card.getChildren().addAll(icon, title, body);
        return card;
    }

    private VBox createFunFactCard(String factText, String iconPath) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(15));
        card.setPrefSize(220, 140);
        card.setAlignment(Pos.TOP_LEFT);
        card.setStyle("-fx-background-color: white;"
                + "-fx-border-color: yellow;"
                + "-fx-border-width: 2;"
                + "-fx-background-radius: 15;"
                + "-fx-border-radius: 15;"
                + "-fx-effect: dropshadow(gaussian, yellow, 10, 0.2, 0, 0);");

        ImageView icon = new ImageView(new Image(iconPath));
        icon.setFitWidth(28);
        icon.setFitHeight(28);

        Label fact = new Label(factText);
        fact.setFont(Font.font("Arial", FontWeight.BOLD, 13));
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

        VBox popupRoot = new VBox(20);
        popupRoot.setPadding(new Insets(20));
        popupRoot.setStyle("-fx-background-color: #021B3A;");

        Button backBtn = new Button("\u2190 Back");
        backBtn.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        backBtn.setStyle("-fx-background-color:  #021B3A; -fx-text-fill: white;");
        backBtn.setOnAction(e -> popupStage.close());

        Label coursesLabel = new Label("Courses");
        coursesLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 18));
        coursesLabel.setTextFill(Color.WHITE);

        FlowPane coursePane = new FlowPane(15, 15);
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
            coursePane.getChildren().add(createCourseCard(data[0], data[1]));
        }

        popupRoot.getChildren().addAll(backBtn, coursesLabel, coursePane);
        scrollPane.setContent(popupRoot);

        Scene popupScene = new Scene(scrollPane, 800, 600);
        popupStage.setScene(popupScene);
        popupStage.showAndWait();
    }

    private VBox createCourseCard(String courseTitle, String rating) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(15));
        card.setPrefSize(180, 140);
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: white;"
                + "-fx-border-color: yellow;"
                + "-fx-border-width: 2;"
                + "-fx-background-radius: 10;"
                + "-fx-border-radius: 10;"
                + "-fx-effect: dropshadow(gaussian, yellow, 8, 0.3, 0, 0);");

        Label title = new Label(courseTitle);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        title.setTextFill(Color.BLACK);

        Label ratingLabel = new Label("Rating: " + rating + " ★");
        ratingLabel.setFont(Font.font("Arial", 12));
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
        pages.add("You’ve completed " + courseTitle + "!");

        final int[] index = {0};

        VBox pageRoot = new VBox(20);
        pageRoot.setPadding(new Insets(20));
        pageRoot.setStyle("-fx-background-color: #021B3A;");
        pageRoot.setPrefWidth(550);

        Label titleLabel = new Label(courseTitle);
        titleLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 18));
        titleLabel.setTextFill(Color.AQUA);

        TextArea contentArea = new TextArea(pages.get(index[0]));
        contentArea.setWrapText(true);
        contentArea.setEditable(false);
        contentArea.setPrefHeight(300);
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

        HBox buttonRow = new HBox(15, backBtn, prevBtn, nextBtn);
        buttonRow.setAlignment(Pos.CENTER);

        pageRoot.getChildren().addAll(titleLabel, scrollPane, buttonRow);

        Scene scene = new Scene(pageRoot, 600, 450);
        courseStage.setScene(scene);
        courseStage.showAndWait();
    }

    private void showCompletionDialog(String courseTitle) {
        Dialog<String> dialog = new Dialog<>();
        dialog.setTitle("Course Completed");

        ButtonType closeType = new ButtonType("Close", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().add(closeType);

        VBox box = new VBox(10);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(15));

        Label msg = new Label("\u2705 You completed " + courseTitle + " successfully!");
        msg.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        msg.setTextFill(Color.GREEN);

        box.getChildren().addAll(msg);
        dialog.getDialogPane().setContent(box);

        dialog.showAndWait();
    }

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        //navbar.setStyle("-fx-background-color:#1d2342ff;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 40, 40));

        ImageView logo = createCircularImage("assets/images/Homelogo.jpg", 30);
        Circle border = new Circle(20);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.GOLDENROD);
        border.setStrokeWidth(3);
        StackPane homelogo = new StackPane(border, logo);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 30));
        brandName.setStyle("-fx-text-fill: GOLDENROD;");

        HBox logoTextBox = new HBox(10, homelogo, brandName);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);

        

//         ImageView profileImage = createCircularImage("assets/images/profileIcon.png", 40);
//         profileImage.setCursor(Cursor.HAND);

// // ✅ Set click handler to navigate to CustomerProfile page
// profileImage.setOnMouseClicked((MouseEvent e) -> {
//     try {
//         Stage currentStage = (Stage) profileImage.getScene().getWindow(); // Get current window
//         CustomerProfile customerPage = new CustomerProfile();
//         customerPage.showCustomerProfile(currentStage); // Replace scene with CustomerProfile view
//     } catch (Exception ex) {
//         ex.printStackTrace();
//     }
// });

        Circle whiteBorder = new Circle(20);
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
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30));
        //footer.setStyle("-fx-background-color: rgba(255, 255, 255, 0.08);");
        footer.setAlignment(Pos.CENTER);

        HBox content = new HBox(120);
        content.setAlignment(Pos.TOP_CENTER);

        VBox contactBox = new VBox(10);
        Label title = new Label("Antara");
        title.setFont(Font.font("Arial", 18));
        title.setTextFill(Color.WHITE);
        contactBox.getChildren().addAll(
                title,
                createLabel("Maharashtra"),
                createLabel("Pune, Narhe 411041"),
                createLabel("Phone: 9999999999"),
                createLabel("Email: Antara@gmail.com")
        );

        HBox socialIcons = new HBox(10);
        socialIcons.setAlignment(Pos.CENTER_LEFT);
        socialIcons.getChildren().addAll(
                createSocialIcon("assets\\calendar.png"),
                createSocialIcon("assets\\calendar.png"),
                createSocialIcon("assets\\calendar.png"),
                createSocialIcon("assets\\calendar.png")
        );
        contactBox.getChildren().add(socialIcons);

        VBox linksBox = new VBox(10);
        Label linksTitle = new Label("Useful Links");
        linksTitle.setFont(Font.font("Arial", 18));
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

        VBox servicesBox = new VBox(10);
        Label servicesTitle = new Label("Help & Support");
        servicesTitle.setFont(Font.font("Arial", 18));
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
        copyrightLabel.setPadding(new Insets(20));

        footer.getChildren().addAll(content, copyrightLabel);
        return footer;
    }

    private Label createLabel(String text) {
        Label label = new Label(text);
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
        imageView.setFitWidth(24);
        imageView.setFitHeight(24);
        return imageView;
    }
}
