// package declaration
package com.project.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.InputStream;

public class CustomerProfile {

    
    public Stage customerProfile(Stage primaryStage) {
        BorderPane root = new BorderPane();

        VBox fullContent = new VBox();
        fullContent.getChildren().addAll(createNavbar(), createTopBar(), createContent(), createFooter());

        ScrollPane scrollPane = new ScrollPane(fullContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: white;");

        root.setCenter(scrollPane);

        Scene scene = new Scene(root, 1290, 650);
        primaryStage.setTitle("Customer Profile Page");
        primaryStage.setScene(scene);
        primaryStage.show();
        return primaryStage;
    }

    private HBox createTopBar() {
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(20));
        topBar.setSpacing(20);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPrefHeight(150);

        BackgroundImage backgroundImage = new BackgroundImage(
                new Image("blueStone.jpg", 1290, 150, false, true),
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT
        );
        topBar.setBackground(new Background(backgroundImage));

        Image profileImg = new Image("assets/images/deliverylogo.png");
        ImageView profileView = new ImageView(profileImg);
        profileView.setFitWidth(60);
        profileView.setFitHeight(60);
        profileView.setClip(new Circle(30, 30, 30));

        Label nameLabel = new Label("Shreya Deshmukh");
        nameLabel.setFont(Font.font("Georgia", 30));
        nameLabel.setTextFill(Color.web("#e6c36b"));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        topBar.getChildren().addAll(profileView, nameLabel, spacer);
        return topBar;
    }

    private VBox createContent() {
        VBox contentBox = new VBox();
        contentBox.setSpacing(30);
        contentBox.setAlignment(Pos.TOP_CENTER);
        contentBox.setPadding(new Insets(40));
        contentBox.setStyle("-fx-background-color: white;");

        HBox cardRow1 = new HBox(40);
        cardRow1.setAlignment(Pos.CENTER);
        String[] cardTitles1 = {"Orders", "Wishlist", "Cart", "Help Center"};
        for (String title : cardTitles1) {
            cardRow1.getChildren().add(createCard(title));
        }

        HBox cardRow2 = new HBox(40);
        cardRow2.setAlignment(Pos.CENTER);
        String[] cardTitles2 = {"Settings", "Create Avatar"};
        for (String title : cardTitles2) {
            cardRow2.getChildren().add(createCard(title));
        }

        contentBox.getChildren().addAll(cardRow1, cardRow2);
        return contentBox;
    }

    private VBox createCard(String title) {
        VBox card = new VBox(30);
        card.setMaxHeight(150);
        card.setAlignment(Pos.CENTER);
        card.setSpacing(10);
        card.setPadding(new Insets(20));
        card.setPrefSize(200, 150);
        card.setStyle(
                "-fx-background-color: WHITE;" +
                "-fx-border-color: #ffd700; -fx-border-radius: 12;" +
                "-fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0.2, 0, 4);"
        );

        Label cardLabel = new Label(title);
        cardLabel.setFont(Font.font("Georgia", 20));
        cardLabel.setTextFill(Color.web("BLACK"));

        card.getChildren().add(cardLabel);

        if (title.equalsIgnoreCase("Help Center")) {
            card.setOnMouseClicked(e -> {
                Stage popup = new Stage();
                popup.initOwner(card.getScene().getWindow());
                popup.setTitle("Help Center");

                Label callIcon = new Label("📞");
                callIcon.setFont(Font.font("Verdana", 60));

                Label number = new Label("Call Us: +91 9876543210");
                number.setFont(Font.font("Verdana", 18));
                number.setTextFill(Color.web("#222222"));

                VBox layout = new VBox(20, callIcon, number);
                layout.setPadding(new Insets(30));
                layout.setAlignment(Pos.CENTER);
                layout.setStyle("-fx-background-color: white; -fx-border-color: #cccccc; -fx-border-radius: 10;");

                Scene popupScene = new Scene(layout, 320, 220);
                popup.setScene(popupScene);

                Stage mainStage = (Stage) card.getScene().getWindow();
                popup.setX(mainStage.getX() + (mainStage.getWidth() - 320) / 2);
                popup.setY(mainStage.getY() + (mainStage.getHeight() - 220) / 2);

                popup.show();
            });
        }

        if (title.equalsIgnoreCase("Settings")) {
            card.setOnMouseClicked(e -> {
                Stage popup = new Stage();
                popup.initOwner(card.getScene().getWindow());
                popup.setTitle("Profile Details");

                VBox layout = new VBox(20);
                layout.setPadding(new Insets(30));
                layout.setAlignment(Pos.TOP_CENTER);
                layout.setStyle("-fx-background-color: white; -fx-border-color: #dddddd; -fx-border-radius: 10;");

                Label heading = new Label("Profile Details");
                heading.setFont(Font.font("Verdana", FontWeight.BOLD, 22));
                heading.setTextFill(Color.web("#1c1c1c"));

                Separator separator = new Separator();

                GridPane grid = new GridPane();
                grid.setVgap(10);
                grid.setHgap(30);
                grid.setAlignment(Pos.CENTER_LEFT);
                grid.setPadding(new Insets(20, 10, 20, 10));

                String[][] profileData = {
                        {"Full Name", "shreya deshmukh"},
                        {"Mobile Number", "7721981545"},
                        {"Email ID", "- not added -"},
                        {"Gender", "FEMALE"},
                        {"Date of Birth", "- not added -"},
                        {"Location", "- not added -"},
                        {"Alternate Mobile", "8805034596"},
                        {"Hint Name", "- not added -"}
                };

                TextField[] valueFields = new TextField[profileData.length];

                for (int i = 0; i < profileData.length; i++) {
                    Label key = new Label(profileData[i][0]);
                    key.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
                    key.setTextFill(Color.web("#333"));

                    TextField valueField = new TextField(profileData[i][1]);
                    valueField.setEditable(false);
                    valueField.setStyle("-fx-background-color: transparent; -fx-text-fill: #333;");
                    valueField.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));

                    valueFields[i] = valueField;

                    grid.add(key, 0, i);
                    grid.add(valueField, 1, i);
                }

                Button editBtn = new Button("EDIT");
                editBtn.setStyle("-fx-background-color: #ff416c; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
                editBtn.setMinWidth(200);

                Button saveBtn = new Button("SAVE");
                saveBtn.setStyle("-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
                saveBtn.setMinWidth(200);
                saveBtn.setVisible(false);
            

                editBtn.setOnAction(ev -> {
                    for (TextField field : valueFields) {
                        field.setEditable(true);
                        field.setStyle("-fx-background-color: #f9f9f9; -fx-text-fill: #000;");
                    }
                    editBtn.setVisible(false);
                    saveBtn.setVisible(true);
                });

                saveBtn.setOnAction(ev -> {
                    for (TextField field : valueFields) {
                        field.setEditable(false);
                        field.setStyle("-fx-background-color: transparent; -fx-text-fill: #333;");
                    }
                    editBtn.setVisible(true);
                    saveBtn.setVisible(false);

                    System.out.println("Updated Profile:");
                    for (int i = 0; i < profileData.length; i++) {
                        System.out.println(profileData[i][0] + ": " + valueFields[i].getText());
                    }
                });

                VBox buttonBox = new VBox(10, editBtn, saveBtn);
                buttonBox.setAlignment(Pos.CENTER);
                VBox.setMargin(buttonBox, new Insets(30, 0, 0, 0));

                layout.getChildren().addAll(heading, separator, grid, buttonBox);


                Scene popupScene = new Scene(layout, 450, 550);
                popup.setScene(popupScene);

                Stage mainStage = (Stage) card.getScene().getWindow();
                popup.setX(mainStage.getX() + (mainStage.getWidth() - 450) / 2);
                popup.setY(mainStage.getY() + (mainStage.getHeight() - 550) / 2);

                popup.show();
            });
        }

        return card;
    }

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #0B0F2A ;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 40, 40));

        ImageView logo = createCircularImage("assets/images/Homelogo.jpg", 40);

        Circle border = new Circle(20);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.GOLDENROD);
        border.setStrokeWidth(3);

        StackPane homelogo = new StackPane();
        homelogo.getChildren().addAll(border, logo);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 20));
        brandName.setStyle("-fx-text-fill: GOLDENROD;");

        HBox logoTextBox = new HBox(10);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);
        logoTextBox.getChildren().addAll(homelogo, brandName);

        HBox searchBox = new HBox();
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.setSpacing(5);
        searchBox.setStyle("-fx-background-color: white; -fx-padding: 5px; -fx-background-radius: 10px;");

        ImageView searchIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/54/54481.png"));
        searchIcon.setFitWidth(20);
        searchIcon.setFitHeight(20);

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search...");
        searchBar.setPrefWidth(400);
        searchBar.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        searchBox.getChildren().addAll(searchIcon, searchBar);

        ImageView profileImage = createCircularImage("assets/images/profileIcon.png", 40);
        Circle whiteBorder = new Circle(20);
        whiteBorder.setFill(Color.TRANSPARENT);
        whiteBorder.setStroke(Color.GOLDENROD);
        whiteBorder.setStrokeWidth(3);

        StackPane profile = new StackPane();
        profile.getChildren().addAll(whiteBorder, profileImage);

        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, searchBox, spacerRight, profile);
        return navbar;
    }

    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30));
        footer.setStyle("-fx-background-color: #0B0F2A ;");
        footer.setAlignment(Pos.CENTER);

        HBox content = new HBox(120);
        content.setAlignment(Pos.TOP_CENTER);

        VBox contactBox = new VBox(10);
        Label title = new Label("Antara");
        title.setFont(Font.font("Arial", 18));
        title.setTextFill(Color.GOLD);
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
                createSocialIcon("instagram.png"),
                createSocialIcon("facebook.png"),
                createSocialIcon("twitter.png"),
                createSocialIcon("linkedin.png")
        );
        contactBox.getChildren().add(socialIcons);

        VBox linksBox = new VBox(10);
        Label linksTitle = new Label("Useful Links");
        linksTitle.setFont(Font.font("Arial", 18));
        linksTitle.setTextFill(Color.GOLD);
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
        servicesTitle.setTextFill(Color.GOLD);
        servicesBox.getChildren().addAll(
                servicesTitle,
                createLabel("Certified Stone"),
                createLabel("How to choose a Stone"),
                createLabel("Shipping Info"),
                createLabel("Customer Support"),
                createLabel("Graphic Design")
        );

        content.getChildren().addAll(contactBox, linksBox, servicesBox);
        Label copyright =
                new Label("© Copyright Antara. All Rights Reserved");
        copyright.setStyle("-fx-text-fill: white;");
        copyright.setPadding(new Insets(20));

        footer.getChildren().addAll(content, copyright);
        return footer;
    }

    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setTextFill(Color.WHITE);
        return label;
    }

    private ImageView createSocialIcon(String iconFile) {
        String path = "/assets/images/" + iconFile;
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

    private ImageView createCircularImage(String path, double size) {
        Image image = new Image("file:" + path);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(size);
        imageView.setFitHeight(size);
        imageView.setClip(new Circle(size / 2, size / 2, size / 2));
        return imageView;
    }
}
