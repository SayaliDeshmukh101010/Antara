package com.project.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

import com.project.config.FirebaseIntialization;
import com.project.controller.FirebaseInitilizationAuth;

public class DeliveryPersonLoginPage extends Application {
    // public static String deliveryemail;
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        
        // Apply background image with gradient overlay (adjust path to your image)
        root.setStyle(
            "-fx-background-image: url('assets/images/HomeBackground.jpg');" +  // Replace with your image path
            "-fx-background-size: cover;" +                          // Ensure full coverage
            "-fx-background-position: center center;" +              // Center the image
            "-fx-background-repeat: no-repeat;" +                    // Prevent tiling
            "-fx-background-color: linear-gradient(to bottom, rgba(27, 13, 45, 0.8), rgba(54, 28, 79, 0.8));" // Semi-transparent gradient overlay
        );

        VBox loginCard = createLoginCard(stage);
        root.setCenter(loginCard);

        Scene scene = new Scene(root, 1534, 800);
        stage.setScene(scene);
        stage.setTitle("Delivery Login");
        stage.show();
    }


    private VBox createLoginCard(Stage stage) {
        VBox loginCard = createStyledCard();
        loginCard.setAlignment(Pos.CENTER);

        Label title = new Label("Delivery Person Login");
        title.setFont(Font.font("Georgia", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#f8b500"));

        ImageView profileIcon = new ImageView();
        try {
            InputStream iconStream = getClass().getResourceAsStream("/Assets/proicon.png");
            if (iconStream != null) {
                Image image = new Image(iconStream);
                profileIcon.setImage(image);
                profileIcon.setFitWidth(80);
                profileIcon.setFitHeight(80);
            } else {
                System.out.println("Icon not found in resources.");
            }
        } catch (Exception e) {
            System.out.println("Failed to load icon: " + e.getMessage());
        }

        Label emailLabel = new Label("Email");
        emailLabel.setTextFill(Color.WHITE);
        TextField emailField = new TextField();
        emailField.setPromptText("Enter Email");

   

        Label passwordLabel = new Label("Password");
        passwordLabel.setTextFill(Color.WHITE);
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");

        Hyperlink forgotLink = new Hyperlink("Forgot Password?");
        forgotLink.setTextFill(Color.web("#f8b500"));

        Button loginBtn = new Button("Login");
        loginBtn.setStyle("-fx-background-color: #f8b500; -fx-text-fill: #1b0d2d;");
        loginBtn.setOnAction(e -> {
    String email = emailField.getText();
    String password = passwordField.getText();

    if (email.isEmpty() || password.isEmpty()) {
        showAlert("Error", "All fields are required.");
    } else if (!isValidEmail(email)) {
        showAlert("Error", "Enter a valid email.");
    } else if (!isStrongPassword(password)) {
        showAlert("Error", "Password must contain at least 8 characters with uppercase, lowercase, number, and special character.");
    } else {
        boolean success = FirebaseInitilizationAuth.AuthsignIn(email, password);
        if (!success) {
            showAlert("Login Failed", "Invalid email or password.");
            return;
        }
        //String currentUserEmail = emailField.getText();

        System.out.println("Delivery Login clicked");
        Stage pstage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        session.loggedInEmail = email;
      
            DeliveryDashboardUI delivery = new DeliveryDashboardUI();
            delivery.deliveryDashboardUI(pstage);

    }
});


        Hyperlink register = new Hyperlink("Don't have an account? Register");
        register.setTextFill(Color.web("#f8b500"));
        register.setOnAction(e -> showRegistrationForm(stage));

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #f8b500;");
        backBtn.setOnAction(e -> {
            try {
                new ChooseRolePage().start(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox emailBox = new VBox(5, emailLabel, emailField);
        VBox passwordBox = new VBox(5, passwordLabel, passwordField);
        emailBox.setAlignment(Pos.CENTER_LEFT);
        passwordBox.setAlignment(Pos.CENTER_LEFT);

        VBox buttonBox = new VBox(10, forgotLink, loginBtn, register, backBtn);
        buttonBox.setAlignment(Pos.CENTER);

        loginCard.getChildren().addAll(
                profileIcon,
                title,
                emailBox,
                passwordBox,
                buttonBox
        );

        return loginCard;
    }

    private void showRegistrationForm(Stage stage) {
        BorderPane root = new BorderPane();
       root.setStyle(
            "-fx-background-image: url('assets/images/HomeBackground.jpg');" + // Different image
            "-fx-background-size: cover;" +
            "-fx-background-position: center center;" +
            "-fx-background-repeat: no-repeat;" +
            "-fx-background-color: linear-gradient(to bottom, rgba(39, 18, 63, 0.85), rgba(67, 34, 99, 0.85));" // Different gradient
        );

        VBox registrationCard = createRegistrationCard(stage);

        ScrollPane scrollPane = new ScrollPane(registrationCard);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setMaxWidth(420);

        VBox cardWrapper = createStyledCard2();
        cardWrapper.getChildren().add(scrollPane);

        root.setCenter(cardWrapper);

        Scene scene = new Scene(root, 1534, 800);
        stage.setScene(scene);
    }

    private VBox createRegistrationCard(Stage stage) {
        VBox regCardContent = new VBox(15);
        regCardContent.setPadding(new Insets(20));
        regCardContent.setAlignment(Pos.TOP_CENTER);

        ImageView profileIcon = new ImageView();
        try {
            InputStream iconStream = getClass().getResourceAsStream("/Assets/proicon.png");
            if (iconStream != null) {
                Image image = new Image(iconStream);
                profileIcon.setImage(image);
                profileIcon.setFitWidth(80);
                profileIcon.setFitHeight(80);
            }
        } catch (Exception e) {
            System.out.println("Failed to load icon: " + e.getMessage());
        }

        Label title = new Label("Delivery Person Registration");
        title.setFont(Font.font("Georgia", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#f8b500"));

        Label NLabel = new Label("Enter Name");
        TextField NField = new TextField();
        NField.setPromptText("enter Name");

        Label emailLabel = new Label("Email");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter Email");

        Label passwordLabel = new Label("Password");
        PasswordField passField = new PasswordField();
        passField.setPromptText("Enter Password");

        Label confirmLabel = new Label("Confirm Password");
        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Re-enter Password");

       Label ageLabel = new Label("Enter age");
       TextField ageField = new TextField();
       ageField.setPromptText("Enter Age");

       Label genderLabel = new Label("Select Gender");
       ComboBox<String> genderComboBox = new ComboBox<>();
        genderComboBox.getItems().addAll("Male", "Female", "Other");
        genderComboBox.setPromptText("Choose Gender");

        Label cityLabel = new Label("Enter city");
        TextField cityField = new TextField();
        cityField.setPromptText("enter city");

        Label VLabel = new Label("Enter Vehicle");
        TextField VField = new TextField();
        VField.setPromptText("Enter vehicle name");

        Label PhoneLabel = new Label("Enter Phone Number");
       TextField phoneField = new TextField();
        phoneField.setPromptText("Enter No");
      
       Button registerBtn = new Button("Register");
registerBtn.setStyle("-fx-background-color: #f8b500; -fx-text-fill: #1b0d2d;");
registerBtn.setOnAction(e -> {
    String email = emailField.getText();
    String password = passField.getText();
    String confirm = confirmField.getText();
    String name = NField.getText();
    
    if (email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
        showAlert("Error", "All fields are required.");
    } else if (!isValidEmail(email)) {
        showAlert("Error", "Enter a valid email.");
    } else if (!isStrongPassword(password)) {
        showAlert("Error", "Password must be strong (min 8 characters, uppercase, lowercase, number, symbol).");
    } else if (!password.equals(confirm)) {
        showAlert("Error", "Passwords do not match.");
    } else {
        try {
            // 1. First create authentication record
            boolean authSuccess = FirebaseInitilizationAuth.AuthsignUp(email, password);
            
            if (authSuccess) {
                // 2. Prepare delivery person data
                Map<String, Object> deliveryData = new HashMap<>();
                deliveryData.put("name", name);
                deliveryData.put("email", email);
                deliveryData.put("password", password);
                deliveryData.put("age", ageField.getText());
                deliveryData.put("Gender", genderComboBox.getValue());
                deliveryData.put("city", cityField.getText());
                deliveryData.put("Vehicle", VField.getText());
                
                // 3. Add to Delivery collection
                FirebaseInitilizationAuth firebaseAuth = new FirebaseInitilizationAuth();
                firebaseAuth.addUserToFirebase("Dilevery", email, deliveryData);
                
                // 4. Also add to Users collection with Delivery Person role
                Map<String, Object> userData = new HashMap<>();
                userData.put("name", name);
                userData.put("email", email);
                userData.put("role", "Delivery Person"); // Set role as Delivery Person
                userData.put("status", "Active");
                
                firebaseAuth.addUserToFirebase("Users", email, userData);
                
                showAlert("Success", "Registration successful!");
                start(stage);
            } else {
                showAlert("Error", "Registration failed. Please try again.");
            }
        } catch (Exception ex) {
            showAlert("Error", "An error occurred during registration.");
            ex.printStackTrace();
        }
        
        // Clear fields
        NField.clear();
        emailField.clear();
        passField.clear();
        confirmField.clear();
        ageField.clear();
        genderComboBox.getSelectionModel().clearSelection();
        cityField.clear();
        VField.clear();
        phoneField.clear();
    }
});

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #f8b500;");
        backBtn.setOnAction(e -> start(stage));

        VBox NBox = new VBox(5, NLabel, NField);
        NBox.setAlignment(Pos.CENTER_LEFT);

        VBox emailBox = new VBox(5, emailLabel, emailField);
        emailBox.setAlignment(Pos.CENTER_LEFT);

        VBox passwordBox = new VBox(5, passwordLabel, passField);
        passwordBox.setAlignment(Pos.CENTER_LEFT);

        VBox confirmBox = new VBox(5, confirmLabel, confirmField);
        confirmBox.setAlignment(Pos.CENTER_LEFT);

        VBox ageBox = new VBox(5, ageLabel, ageField);
        ageBox.setAlignment(Pos.CENTER_LEFT);

        VBox GBox = new VBox(5, genderLabel, genderComboBox);
        GBox.setAlignment(Pos.CENTER_LEFT);

        VBox VechicleBox = new VBox(5, VLabel, VField);
        VechicleBox.setAlignment(Pos.CENTER_LEFT);

        VBox cityBox = new VBox(5, cityLabel, cityField);
        cityBox.setAlignment(Pos.CENTER_LEFT);

        VBox PhoneBox = new VBox(5, PhoneLabel, phoneField);
        PhoneBox.setAlignment(Pos.CENTER_LEFT);

        regCardContent.getChildren().addAll(
                profileIcon,
                title,
                NBox,
                emailBox,
                passwordBox,
                confirmBox,
                ageBox,
                GBox,
                VechicleBox,
                cityBox,
                registerBtn,
                backBtn
        );

        return regCardContent;
    }

    private VBox createStyledCard() {
        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setMaxWidth(420);
        card.setMaxHeight(500);
        card.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.1);" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                        "-fx-border-width: 1;" +
                        "-fx-border-radius: 20;"
        );
        return card;
    }

    private VBox createStyledCard2() {
        VBox card = new VBox();
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setMaxWidth(520);
        card.setMaxHeight(550);
        card.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.1);" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                        "-fx-border-width: 1;" +
                        "-fx-border-radius: 20;"
        );
        return card;
    }

    private boolean isValidEmail(String email) {
        return Pattern.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$", email);
    }

    private boolean isStrongPassword(String password) {
        return password.length() >= 8 &&
                Pattern.compile("[A-Z]").matcher(password).find() &&
                Pattern.compile("[a-z]").matcher(password).find() &&
                Pattern.compile("[0-9]").matcher(password).find() &&
                Pattern.compile("[^a-zA-Z0-9]").matcher(password).find();
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
