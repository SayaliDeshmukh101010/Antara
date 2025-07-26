package com.project.view;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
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
import javafx.stage.Stage;

import java.io.InputStream;

import com.project.controller.GeminiAPI;

public class CareerSuggestionPage {

    public Stage careerSuggestionPage(Stage stage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#cdced2ff;");

        VBox mainLayout = new VBox();
        mainLayout.getChildren().addAll(createNavbar(), createBackIconRow(), createScrollableForm(stage), createFooter());

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        root.setCenter(scrollPane);

        Scene scene = new Scene(root, 1290, 650);
        stage.setScene(scene);
        stage.setTitle("Career Suggestion");
        stage.show();
        return stage;
    }

    private HBox createBackIconRow() {
        ImageView backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/left-arrow.png")));
        backIcon.setFitWidth(30);
        backIcon.setFitHeight(30);
        backIcon.setCursor(javafx.scene.Cursor.HAND);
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
        box.setPadding(new Insets(0, 0, 0, 20));
        return box;
    }

    private Node createScrollableForm(Stage stage) {
        VBox formCard = new VBox(15);
        formCard.setPadding(new Insets(30));
        formCard.setAlignment(Pos.CENTER);
        formCard.setMaxWidth(600);
        formCard.setStyle("-fx-background-color: #1d2342ff;" +
                "-fx-background-radius: 20;" +
                "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 20;");

        Label title = new Label("Career Suggestion Form");
        title.setFont(Font.font("Georgia", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#f8b500"));

        TextField nameField = createStyledTextField("Enter your name");
        Spinner<Integer> ageSpinner = new Spinner<>(1, 100, 18);
        ageSpinner.setEditable(true);

        DatePicker dobPicker = new DatePicker();
        TimePicker birthTimePicker = new TimePicker();

        ComboBox<String> eduLevel = new ComboBox<>();
        eduLevel.getItems().addAll("High School", "Undergraduate", "Postgraduate", "Doctorate");
        eduLevel.setPromptText("Select education level");

        TextField currentField = createStyledTextField("Current career field");
        TextArea obstaclesArea = new TextArea();
        obstaclesArea.setPromptText("Obstacles faced in current field");
        obstaclesArea.setPrefRowCount(3);
        obstaclesArea.setStyle("-fx-background-color: white;");

        TextField gemstoneUsed = createStyledTextField("Gemstones currently used (if any)");

        Button submitBtn = new Button("Submit");
        submitBtn.setStyle("-fx-background-color: #f8b500; -fx-text-fill: #1b0d2d;");
        submitBtn.setOnAction(e -> {
            if (nameField.getText().trim().isEmpty() ||
                dobPicker.getValue() == null ||
                birthTimePicker.getTime().isEmpty() ||
                eduLevel.getValue() == null ||
                currentField.getText().trim().isEmpty() ||
                obstaclesArea.getText().trim().isEmpty()) {

                showAlert("Please fill all required fields!");
            } else {
                String prompt = "You are a Vedic astrologer and career counselor. Based on the following information, suggest a suitable career path:\n\n" +
                        "Name: " + nameField.getText().trim() + "\n" +
                        "Date of Birth: " + dobPicker.getValue().toString() + "\n" +
                        "Birth Time: " + birthTimePicker.getTime() + "\n" +
                        "Education Level: " + eduLevel.getValue() + "\n" +
                        "Current Career Field: " + currentField.getText().trim() + "\n" +
                        "Obstacles Faced: " + obstaclesArea.getText().trim() + "\n" +
                        "Gemstones Used: " + gemstoneUsed.getText().trim() + "\n\n" +
                        "Provide a personalized, motivating career suggestion based on astrological and psychological insights.";

                new Thread(() -> {
                    String aiResponse = GeminiAPI.askGeminiText(prompt);
                    Platform.runLater(() -> {
                        Stage popupStage = new Stage();
                        popupStage.setTitle("Career Suggestion");

                        TextArea textArea = new TextArea(aiResponse);
                        textArea.setWrapText(true);
                        textArea.setEditable(false);
                        textArea.setStyle("-fx-font-size: 14px; -fx-padding: 20px;");
                        textArea.setPrefWidth(stage.getWidth());
                        textArea.setPrefHeight(stage.getHeight());

                        ScrollPane scrollPane = new ScrollPane(textArea);
                        scrollPane.setFitToWidth(true);
                        scrollPane.setFitToHeight(true);
                        scrollPane.setPadding(new Insets(20));

                        Button closeBtn = new Button("Close");
                        closeBtn.setStyle("-fx-background-color: #f8b500; -fx-text-fill: #1b0d2d;");
                        closeBtn.setOnAction(ev -> popupStage.close());

                        VBox popupLayout = new VBox(20, scrollPane, closeBtn);
                        popupLayout.setPadding(new Insets(20));
                        popupLayout.setAlignment(Pos.CENTER);

                        Scene popupScene = new Scene(popupLayout,800,500);
                        popupStage.setScene(popupScene);
                        popupStage.initOwner(stage);
                        popupStage.show();
                    });
                }).start();
            }
        });

        HBox ageDobBox = new HBox(100,
                createFieldGroup("Age", ageSpinner),
                createFieldGroup("Date of Birth", dobPicker));
        ageDobBox.setAlignment(Pos.CENTER_LEFT);

        HBox birthEduBox = new HBox(115,
                createFieldGroup("Birth Time", birthTimePicker),
                createFieldGroup("Education Level", eduLevel));
        birthEduBox.setAlignment(Pos.CENTER_LEFT);

        formCard.getChildren().addAll(
                title,
                createFieldGroup("Name", nameField),
                ageDobBox,
                birthEduBox,
                createFieldGroup("Current Career Field", currentField),
                createFieldGroup("Obstacles Faced", obstaclesArea),
                createFieldGroup("Gemstone Used", gemstoneUsed),
                submitBtn);

        VBox wrapper = new VBox(formCard);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.setPadding(new Insets(40));
        return wrapper;
    }

    private TextField createStyledTextField(String prompt) {
        TextField textField = new TextField();
        textField.setPromptText(prompt);
        textField.setStyle("-fx-background-color: white;");
        return textField;
    }

    private VBox createFieldGroup(String labelText, Node field) {
        Label label = new Label(labelText);
        label.setTextFill(Color.WHITE);
        label.setFont(Font.font("Georgia", FontWeight.NORMAL, 14));
        return new VBox(5, label, field);
    }

    private static class TimePicker extends HBox {
        private final ComboBox<String> hourCombo;
        private final ComboBox<String> minuteCombo;

        public TimePicker() {
            this.setSpacing(10);
            this.setAlignment(Pos.CENTER_LEFT);

            hourCombo = new ComboBox<>();
            for (int i = 0; i < 24; i++) {
                hourCombo.getItems().add(String.format("%02d", i));
            }
            hourCombo.setPromptText("HH");

            minuteCombo = new ComboBox<>();
            for (int i = 0; i < 60; i += 5) {
                minuteCombo.getItems().add(String.format("%02d", i));
            }
            minuteCombo.setPromptText("MM");

            this.getChildren().addAll(hourCombo, minuteCombo);
        }

        public String getTime() {
            String hour = hourCombo.getValue();
            String minute = minuteCombo.getValue();
            return (hour != null && minute != null) ? hour + ":" + minute : "";
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Validation Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // createNavbar(), createFooter(), createLabel(), createSocialIcon(), and createCircularImage() remain unchanged


    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color:#1d2342ff;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 40, 40));

        ImageView logo = createCircularImage("assets/images/Homelogo.jpg", 20);
        Circle border = new Circle(20);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.GOLDENROD);
        border.setStrokeWidth(3);
        StackPane homelogo = new StackPane(border, logo);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 20));
        brandName.setStyle("-fx-text-fill: GOLDENROD;");

        HBox logoTextBox = new HBox(10, homelogo, brandName);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);

        // HBox searchBox = new HBox(5);
        // searchBox.setAlignment(Pos.CENTER_LEFT);
        // searchBox.setStyle("-fx-background-color: white; -fx-padding: 5px; -fx-background-radius: 10px;");

        // ImageView searchIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/54/54481.png"));
        // searchIcon.setFitWidth(20);
        // searchIcon.setFitHeight(20);

        // TextField searchBar = new TextField();
        // searchBar.setPromptText("Search...");
        // searchBar.setPrefWidth(400);
        // searchBar.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        // searchBox.getChildren().addAll(searchIcon, searchBar);

        ImageView profileImage = createCircularImage("assets/images/profileIcon.png", 20);
        profileImage.setOnMouseClicked((MouseEvent e) -> {
    try {
        Stage currentStage = (Stage) profileImage.getScene().getWindow(); // Get current window
        CustomerProfile customerPage = new CustomerProfile();
        customerPage.showCustomerProfile(currentStage); // Replace scene with CustomerProfile view
    } catch (Exception ex) {
        ex.printStackTrace();
    }
});
        Circle whiteBorder = new Circle(20);
        whiteBorder.setFill(Color.TRANSPARENT);
        whiteBorder.setStroke(Color.GOLDENROD);
        whiteBorder.setStrokeWidth(3);
        StackPane profile = new StackPane(whiteBorder, profileImage);

        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, spacerRight, profile);
        return navbar;
    }

    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30));
        footer.setStyle("-fx-background-color: #1d2342ff;");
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
        Label copyright = new Label("© Copyright Antara. All Rights Reserved");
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
            return new ImageView(); // prevent crash
        }

        Image image = new Image(iconStream);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(24);
        imageView.setFitHeight(24);
        return imageView;
    }

    private ImageView createCircularImage(String imagePath, double radius) {
        Image image = new Image(imagePath);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(radius * 2);
        imageView.setFitHeight(radius * 2);
        imageView.setClip(new Circle(radius, radius, radius));
        return imageView;
    }

    
}
