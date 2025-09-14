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
        mainLayout.getChildren().addAll(
            createNavbar(), 
            createBackIconRow(), 
            createScrollableForm(stage), 
            createFooter()
        );

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        root.setCenter(scrollPane);

        Scene scene = new Scene(root, 1534, 800);
        stage.setScene(scene);
        stage.setTitle("Career Suggestion");
        stage.show();
        return stage;
    }

    private HBox createBackIconRow() {
        ImageView backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/left-arrow.png")));
        backIcon.setFitWidth(40);
        backIcon.setFitHeight(40);
        backIcon.setCursor(javafx.scene.Cursor.HAND);

        backIcon.setOnMouseEntered(e -> {
        backIcon.setFitWidth(36);
        backIcon.setFitHeight(36);
    });

    backIcon.setOnMouseExited(e -> {
        backIcon.setFitWidth(30);
        backIcon.setFitHeight(30);
    });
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
        box.setPadding(new Insets(20, 0, 0, 40));
        return box;
    }

    private Node createScrollableForm(Stage stage) {
        VBox formCard = new VBox(25);
        formCard.setPadding(new Insets(50));
        formCard.setAlignment(Pos.CENTER);
        formCard.setMaxWidth(850);
        formCard.setStyle("-fx-background-color: #1d2342ff;" +
                "-fx-background-radius: 25;" +
                "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 25;");

        Label title = new Label("CAREER SUGGESTION FORM");
        title.setFont(Font.font("Georgia", FontWeight.BOLD, 30));
        title.setTextFill(Color.web("#f8b500"));

        TextField nameField = createStyledTextField("Enter your name");
        nameField.setPrefHeight(45);

        Spinner<Integer> ageSpinner = new Spinner<>(1, 100, 18);
        ageSpinner.setEditable(true);
        ageSpinner.setStyle("-fx-font-size: 18px; -fx-pref-height: 45px;");

        DatePicker dobPicker = new DatePicker();
        dobPicker.setStyle("-fx-font-size: 18px; -fx-pref-height: 45px;");

        TimePicker birthTimePicker = new TimePicker();
        birthTimePicker.setStyle("-fx-font-size: 18px;");

        ComboBox<String> eduLevel = new ComboBox<>();
        eduLevel.getItems().addAll("High School", "Undergraduate", "Postgraduate", "Doctorate");
        eduLevel.setPromptText("Select education level");
        eduLevel.setStyle("-fx-font-size: 18px; -fx-pref-height: 45px;");

        TextField currentField = createStyledTextField("Current career field");
        currentField.setPrefHeight(45);

        TextArea obstaclesArea = new TextArea();
        obstaclesArea.setPromptText("Obstacles faced in current field");
        obstaclesArea.setPrefRowCount(5);
        obstaclesArea.setStyle("-fx-font-size: 18px; -fx-background-color: white;");

        TextField gemstoneUsed = createStyledTextField("Gemstones currently used (if any)");
        gemstoneUsed.setPrefHeight(45);

        Button submitBtn = new Button("GET CAREER SUGGESTION");
        submitBtn.setStyle("-fx-background-color: #f8b500; -fx-text-fill: #1b0d2d; " +
                "-fx-font-size: 20px; -fx-font-weight: bold; " +
                "-fx-pref-width: 350px; -fx-pref-height: 50px; " +
                "-fx-background-radius: 10;");
        submitBtn.setOnAction(e -> handleFormSubmission(stage, nameField, dobPicker, birthTimePicker, 
                eduLevel, currentField, obstaclesArea, gemstoneUsed));

        HBox ageDobBox = new HBox(150,
                createFieldGroup("AGE", ageSpinner),
                createFieldGroup("DATE OF BIRTH", dobPicker));
        ageDobBox.setAlignment(Pos.CENTER_LEFT);

        HBox birthEduBox = new HBox(150,
                createFieldGroup("BIRTH TIME", birthTimePicker),
                createFieldGroup("EDUCATION LEVEL", eduLevel));
        birthEduBox.setAlignment(Pos.CENTER_LEFT);

        formCard.getChildren().addAll(
                title,
                createFieldGroup("FULL NAME", nameField),
                ageDobBox,
                birthEduBox,
                createFieldGroup("CURRENT CAREER FIELD", currentField),
                createFieldGroup("OBSTACLES FACED", obstaclesArea),
                createFieldGroup("GEMSTONES USED (IF ANY)", gemstoneUsed),
                submitBtn);

        VBox wrapper = new VBox(formCard);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.setPadding(new Insets(40, 40, 60, 40));
        return wrapper;
    }

    private void handleFormSubmission(Stage stage, TextField nameField, DatePicker dobPicker, 
            TimePicker birthTimePicker, ComboBox<String> eduLevel, TextField currentField, 
            TextArea obstaclesArea, TextField gemstoneUsed) {
        if (nameField.getText().trim().isEmpty() ||
            dobPicker.getValue() == null ||
            birthTimePicker.getTime().isEmpty() ||
            eduLevel.getValue() == null ||
            currentField.getText().trim().isEmpty() ||
            obstaclesArea.getText().trim().isEmpty()) {

            showAlert("Please fill all required fields!");
        } else {
            String prompt = buildPrompt(nameField, dobPicker, birthTimePicker, eduLevel, 
                    currentField, obstaclesArea, gemstoneUsed);

            new Thread(() -> {
                String aiResponse = GeminiAPI.askGeminiText(prompt);
                Platform.runLater(() -> showResponsePopup(stage, aiResponse));
            }).start();
        }
    }

    private String buildPrompt(TextField nameField, DatePicker dobPicker, TimePicker birthTimePicker,
            ComboBox<String> eduLevel, TextField currentField, TextArea obstaclesArea, 
            TextField gemstoneUsed) {
        return "You are a Vedic astrologer and career counselor. Based on the following information, suggest a suitable career path:\n\n" +
                "Name: " + nameField.getText().trim() + "\n" +
                "Date of Birth: " + dobPicker.getValue().toString() + "\n" +
                "Birth Time: " + birthTimePicker.getTime() + "\n" +
                "Education Level: " + eduLevel.getValue() + "\n" +
                "Current Career Field: " + currentField.getText().trim() + "\n" +
                "Obstacles Faced: " + obstaclesArea.getText().trim() + "\n" +
                "Gemstones Used: " + gemstoneUsed.getText().trim() + "\n\n" +
                "Provide a personalized, motivating career suggestion based on astrological and psychological insights.";
    }

    private void showResponsePopup(Stage stage, String aiResponse) {
        Stage popupStage = new Stage();
        popupStage.setTitle("Career Suggestion");

        TextArea textArea = new TextArea(aiResponse);
        textArea.setWrapText(true);
        textArea.setEditable(false);
        textArea.setStyle("-fx-font-size: 18px; -fx-padding: 30px;");
        textArea.setPrefWidth(1200);
        textArea.setPrefHeight(650);

        ScrollPane scrollPane = new ScrollPane(textArea);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setPadding(new Insets(20));

        Button closeBtn = new Button("CLOSE");
        closeBtn.setStyle("-fx-background-color: #f8b500; -fx-text-fill: #1b0d2d; " +
                "-fx-font-size: 18px; -fx-pref-width: 200px; -fx-pref-height: 45px;");
        closeBtn.setOnAction(ev -> popupStage.close());

        VBox popupLayout = new VBox(30, scrollPane, closeBtn);
        popupLayout.setPadding(new Insets(30));
        popupLayout.setAlignment(Pos.CENTER);
        popupLayout.setStyle("-fx-background-color: #f5f5f5;");

        Scene popupScene = new Scene(popupLayout, 1300, 800);
        popupStage.setScene(popupScene);
        popupStage.initOwner(stage);
        popupStage.show();
    }

    private TextField createStyledTextField(String prompt) {
        TextField textField = new TextField();
        textField.setPromptText(prompt);
        textField.setStyle("-fx-background-color: white; -fx-font-size: 18px;");
        return textField;
    }

    private VBox createFieldGroup(String labelText, Node field) {
        Label label = new Label(labelText);
        label.setTextFill(Color.WHITE);
        label.setFont(Font.font("Georgia", FontWeight.BOLD, 18));
        return new VBox(10, label, field);
    }

    private static class TimePicker extends HBox {
        private final ComboBox<String> hourCombo;
        private final ComboBox<String> minuteCombo;

        public TimePicker() {
            this.setSpacing(15);
            this.setAlignment(Pos.CENTER_LEFT);

            hourCombo = new ComboBox<>();
            hourCombo.setStyle("-fx-font-size: 18px; -fx-pref-width: 100px;");
            for (int i = 0; i < 24; i++) {
                hourCombo.getItems().add(String.format("%02d", i));
            }
            hourCombo.setPromptText("HH");

            minuteCombo = new ComboBox<>();
            minuteCombo.setStyle("-fx-font-size: 18px; -fx-pref-width: 100px;");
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

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(40);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #1b0d2d;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 60, 20, 60));

        ImageView logo = createCircularImage("assets/images/Homelogo.jpg", 25);
        Circle border = new Circle(25);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.GOLDENROD);
        border.setStrokeWidth(3);
        StackPane homelogo = new StackPane(border, logo);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 24));
        brandName.setStyle("-fx-text-fill: GOLDENROD;");

        HBox logoTextBox = new HBox(15, homelogo, brandName);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);

        ImageView profileImage = createCircularImage("assets/images/profileIcon.png", 25);
         profileImage.setOnMouseEntered(e -> {
            profileImage.setScaleX(1.2);
            profileImage.setScaleY(1.2);
        });

        profileImage.setOnMouseExited(e -> {
            profileImage.setScaleX(1.0);
            profileImage.setScaleY(1.0);
        });
        profileImage.setOnMouseClicked((MouseEvent e) -> {
            try {
                Stage currentStage = (Stage) profileImage.getScene().getWindow();
                CustomerProfile customerPage = new CustomerProfile();
                customerPage.showCustomerProfile(currentStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        
        Circle whiteBorder = new Circle(25);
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
        VBox footer = new VBox(30);
        footer.setPadding(new Insets(50, 50, 30, 50));
        footer.setStyle("-fx-background-color:  #1b0d2d;");
        footer.setAlignment(Pos.CENTER);

        HBox content = new HBox(150);
        content.setAlignment(Pos.TOP_CENTER);

        VBox contactBox = new VBox(15);
        Label title = new Label("Antara");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
       // title.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");
        title.setTextFill(Color.GOLD);
        contactBox.getChildren().addAll(
                title,
                createLabel("Maharashtra"),
                createLabel("Pune, Narhe 411041"),
                createLabel("Phone: 9999999999"),
                createLabel("Email: Antara@gmail.com")
        );

        HBox socialIcons = new HBox(15);
        socialIcons.setAlignment(Pos.CENTER_LEFT);
        socialIcons.getChildren().addAll(
                createSocialIcon("instagram.png"),
                createSocialIcon("facebook.png"),
                createSocialIcon("twitter.png"),
                createSocialIcon("linkedin.png")
        );
        contactBox.getChildren().add(socialIcons);

        VBox linksBox = new VBox(15);
        Label linksTitle = new Label("Useful links");
        linksTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));
       // linksTitle.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");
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

        VBox servicesBox = new VBox(15);
        Label servicesTitle = new Label("Help & Support");
        servicesTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        //servicesTitle.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");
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
        copyright.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");
        copyright.setPadding(new Insets(30, 0, 0, 0));

        footer.getChildren().addAll(content, copyright);
        return footer;
    }

    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");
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
        imageView.setFitWidth(30);
        imageView.setFitHeight(30);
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