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
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

import com.project.config.FirebaseIntialization;
import com.project.controller.FirebaseInitilizationAuth;


public class CustomerLoginPage extends Application {
    Stage primStage;
    Scene page1Scene, page2Scene;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        
        // Set background image with gradient overlay (adjust path to your image)
        root.setStyle(
            "-fx-background-image: url('/assets/images/HomeBackground.jpg');" +  // Replace with your image path
            "-fx-background-size: cover;" +                        // Ensures full coverage
            "-fx-background-position: center center;" +            // Centers the image
            "-fx-background-repeat: no-repeat;" +                  // Prevents tiling
            "-fx-background-color: linear-gradient(to bottom, rgba(27, 13, 45, 0.85), rgba(54, 28, 79, 0.85));" // Semi-transparent overlay
        );

        VBox loginCard = createStyledCard();
        loginCard.setAlignment(Pos.CENTER);

        Label title = new Label("Customer Login");
        title.setFont(Font.font("Georgia", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#f8b500"));

        // Profile Icon Image
        Image image = new Image(getClass().getResource("/Assets/proicon.png").toExternalForm());
        ImageView profileIcon = new ImageView(image);
        profileIcon.setFitWidth(80);
        profileIcon.setFitHeight(80);
        profileIcon.setClip(new Circle(40, 40, 40));
        Label profilePic = new Label();
        profilePic.setGraphic(profileIcon);
        profilePic.setAlignment(Pos.CENTER);

        // Email Field
        Label emailLabel = new Label("Email");
        emailLabel.setTextFill(Color.WHITE);
        TextField emailField = new TextField();
        emailField.setPromptText("Enter Email");
        emailField.setPrefWidth(300); // Adjusted width

        // Password Field
        Label passwordLabel = new Label("Password");
        passwordLabel.setTextFill(Color.WHITE);
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");
        passwordField.setPrefWidth(300); // Adjusted width

        // Forgot Password Link
        Hyperlink forgotLink = new Hyperlink("Forgot Password?");
        forgotLink.setTextFill(Color.web("#f8b500"));

        // Login Button
        Button loginBtn = new Button("Login");
        loginBtn.setStyle("-fx-background-color: #f8b500; -fx-text-fill: #1b0d2d;");
        loginBtn.setPrefWidth(300); // Adjusted width
        loginBtn.setOnAction(e -> {
            String email = emailField.getText().trim();
            String password = passwordField.getText().trim();

            if (email.isEmpty() || password.isEmpty()) {
                showAlert("Error", "Please fill in all fields.");
            } else if (!isValidEmail(email)) {
                showAlert("Invalid Email", "Please enter a valid email address.");
            } else if (!isStrongPassword(password)) {
                showAlert("Weak Password", "Password must be at least 8 characters with uppercase, lowercase, digit, and special character.");
            } else if (email.equals("admin@gmail.com") && password.equals("Admin@123")) {
                // Admin login
                SessionContext.isAdmin = true;
                Stage primaryStage = (Stage) ((Node) e.getSource()).getScene().getWindow();
                HomeView hv = new HomeView();
                hv.createHomeView(primaryStage);
            } else {
                boolean success = FirebaseInitilizationAuth.AuthsignIn(email, password);
                if (!success) {
                    showAlert("Login Failed", "Invalid email or password.");
                } else {
                    // Customer login
                    session.loggedInEmail = email;
                    SessionContext.isAdmin = false;
                    Stage primaryStage = (Stage) ((Node) e.getSource()).getScene().getWindow();
                    HomeView hv = new HomeView();
                    hv.createHomeView(primaryStage);
                }
            }
        });

        // Register Link
        Hyperlink register = new Hyperlink("Don't have an account? Register");
        register.setTextFill(Color.web("#f8b500"));
        register.setOnAction(e -> showRegistrationForm(stage));

        // Back Button
        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #f8b500;");
        backBtn.setOnAction(e -> {
            try {
                new ChooseRolePage().start(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Layout Setup
        VBox emailBox = new VBox(5, emailLabel, emailField);
        emailBox.setAlignment(Pos.CENTER_LEFT);

        VBox passwordBox = new VBox(5, passwordLabel, passwordField);
        passwordBox.setAlignment(Pos.CENTER_LEFT);

        HBox forgotBox = new HBox(forgotLink);
        forgotBox.setAlignment(Pos.CENTER);

        HBox loginBox = new HBox(loginBtn);
        loginBox.setAlignment(Pos.CENTER);

        HBox registerBox = new HBox(register);
        registerBox.setAlignment(Pos.CENTER);

        HBox backBox = new HBox(backBtn);
        backBox.setAlignment(Pos.CENTER);

        loginCard.getChildren().addAll(
            profilePic,
            title,
            emailBox,
            passwordBox,
            forgotBox,
            loginBox,
            registerBox,
            backBox
        );

        root.setCenter(loginCard);

        Scene scene1 = new Scene(root, 1534, 800); // Changed to 1534x800
        stage.setScene(scene1);
        stage.setTitle("Customer Login");
        stage.show();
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

        VBox regCard = createStyledCard();
        regCard.setAlignment(Pos.CENTER);

        Image profileImg = new Image(getClass().getResource("/Assets/proicon.png").toExternalForm());
        ImageView profileIcon = new ImageView(profileImg);

        profileIcon.setFitWidth(80);
        profileIcon.setFitHeight(80);
        profileIcon.setClip(new Circle(40, 40, 40));
        Label profilePic = new Label();
        profilePic.setGraphic(profileIcon);
        profilePic.setAlignment(Pos.CENTER);

        Label title = new Label("Customer Registration");
        title.setFont(Font.font("Georgia", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#f8b500"));

        Label nameLabel = new Label("Full Name");
        nameLabel.setTextFill(Color.WHITE);
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your full name");
        nameField.setPrefWidth(300); // Adjusted width

        Label emailLabel = new Label("Email");
        emailLabel.setTextFill(Color.WHITE);
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email address");
        emailField.setPrefWidth(300); // Adjusted width

        Label passLabel = new Label("Password");
        passLabel.setTextFill(Color.WHITE);
        PasswordField passField = new PasswordField();
        passField.setPromptText("Create a password");
        passField.setPrefWidth(300); // Adjusted width

        Label confirmLabel = new Label("Confirm Password");
        confirmLabel.setTextFill(Color.WHITE);
        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Re-enter password");
        confirmField.setPrefWidth(300); // Adjusted width

        Label addressLabel = new Label("Address");
        addressLabel.setTextFill(Color.WHITE);
        TextField addressField = new TextField();
        addressField.setPromptText("Enter your address");
        addressField.setPrefWidth(300); // Adjusted width

        Label genderLabel = new Label("Gender");
        genderLabel.setTextFill(Color.WHITE);
        TextField genderField = new TextField();
        genderField.setPromptText("Enter your gender");
        genderField.setPrefWidth(300); // Adjusted width

        Button registerBtn = new Button("Register");
        registerBtn.setStyle("-fx-background-color: #f8b500; -fx-text-fill: #1b0d2d;");
        registerBtn.setPrefWidth(300); // Adjusted width
       // In the registration section of CustomerLoginPage.java (around line 200)
registerBtn.setOnAction(e -> {
    String email = emailField.getText().trim();
    String password = passField.getText().trim();
    String confirm = confirmField.getText().trim();
    
    if (email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
        showAlert("Error", "All fields are required.");
    } else if (!isValidEmail(email)) {
        showAlert("Invalid Email", "Please enter a valid email address.");
    } else if (!isStrongPassword(password)) {
        showAlert("Weak Password", "Password must be at least 8 characters with uppercase, lowercase, digit, and special character.");
    } else if (!password.equals(confirm)) {
        showAlert("Password Mismatch", "Passwords do not match.");
    } else {
        // Attempt to register the user
        boolean success = FirebaseInitilizationAuth.AuthsignUp(email, password);
        
        if (success) {
            // Prepare customer data for Firebase
            Map<String, Object> customerData = new HashMap<>();
            customerData.put("CustomerName", nameField.getText());
            customerData.put("CustomerEmail", email);
            customerData.put("password", password);
            customerData.put("address", addressField.getText());
            customerData.put("gender", genderField.getText());
            customerData.put("role", "User");  // Default role
            customerData.put("status", "Active");  // Default status
            
            // Add to Firebase
            FirebaseInitilizationAuth firebase = new FirebaseInitilizationAuth();
            firebase.addUserToFirebase("Customer", email, customerData);
            
            // Also add to Users collection for UsersRolesView
            Map<String, Object> userData = new HashMap<>();
            userData.put("user", nameField.getText());
            userData.put("email", email);
            userData.put("role", "User");
            userData.put("status", "Active");
            FirebaseInitilizationAuth firebase2 = new FirebaseInitilizationAuth();
            firebase2.addUserToFirebase("Users", email, userData);
            
            showAlert("Success", "Registration successful!");
            start(stage); // Return to login
        } else {
            showAlert("Error", "Registration failed. Please try again.");
        }
        
        // Clear fields
        nameField.clear();
        emailField.clear();
        passField.clear();
        confirmField.clear();
        addressField.clear();
        genderField.clear();
    }
});

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #f8b500;");
        backBtn.setOnAction(e -> start(stage));

        VBox nameBox = new VBox(5, nameLabel, nameField);
        nameBox.setAlignment(Pos.CENTER_LEFT);

        VBox emailBox = new VBox(5, emailLabel, emailField);
        emailBox.setAlignment(Pos.CENTER_LEFT);

        VBox passBox = new VBox(5, passLabel, passField);
        passBox.setAlignment(Pos.CENTER_LEFT);

        VBox confirmBox = new VBox(5, confirmLabel, confirmField);
        confirmBox.setAlignment(Pos.CENTER_LEFT);

        VBox addressBox = new VBox(5, addressLabel, addressField);
        addressBox.setAlignment(Pos.CENTER_LEFT);

        VBox GenderBox = new VBox(5, genderLabel, genderField);
        GenderBox.setAlignment(Pos.CENTER_LEFT);

        HBox registerBox = new HBox(registerBtn);
        registerBox.setAlignment(Pos.CENTER);

        HBox backBox = new HBox(backBtn);
        backBox.setAlignment(Pos.CENTER);

        regCard.getChildren().addAll(
                profilePic,
                title,
                nameBox,
                emailBox,
                passBox,
                confirmBox,
                addressBox,
                GenderBox,
                registerBox,
                backBox
        );

        root.setCenter(regCard);

        Scene scene = new Scene(root, 1534, 800); // Changed to 1534x800
        stage.setScene(scene);
    }

    private VBox createStyledCard() {
        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setMaxWidth(450); // Slightly increased width
        card.setMaxHeight(600); // Slightly increased height
        card.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.1);" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                        "-fx-border-width: 1;" +
                        "-fx-border-radius: 20;"
        );
        return card;
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private boolean isValidEmail(String email) {
        String regex = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
        return Pattern.matches(regex, email);
    }

    private boolean isStrongPassword(String password) {
        String strongRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
        return Pattern.matches(strongRegex, password);
    }
}