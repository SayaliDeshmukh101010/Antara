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
import java.util.regex.Pattern;

import com.project.controller.CustomerLoginController;
import com.project.controller.CustomerSignUpController;

public class CustomerLoginPage extends Application {
    Stage primStage;
        Scene page1Scene, page2Scene;

    @Override
    public void start(Stage stage) {

        
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #1b0d2d, #361c4f);");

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

        // Email
        Label emailLabel = new Label("Email");
        emailLabel.setTextFill(Color.WHITE);
        TextField emailField = new TextField();
        emailField.setPromptText("Enter Email");

        // Password
        Label passwordLabel = new Label("Password");
        passwordLabel.setTextFill(Color.WHITE);
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");

        // Forgot Password
        Hyperlink forgotLink = new Hyperlink("Forgot Password?");
        forgotLink.setTextFill(Color.web("#f8b500"));

        // Login Button
        Button loginBtn = new Button("Login");
        loginBtn.setStyle("-fx-background-color: #f8b500; -fx-text-fill: #1b0d2d;");
       loginBtn.setOnAction(e -> {
    String email = emailField.getText().trim();
    String password = passwordField.getText().trim();
    boolean success = CustomerLoginController.signIn(email, password);

    if (email.isEmpty() || password.isEmpty()) {
        showAlert("Error", "Please fill in all fields.");
    } else if (!isValidEmail(email)) {
        showAlert("Invalid Email", "Please enter a valid email address.");
    } else if (!isStrongPassword(password)) {
        showAlert("Weak Password", "Password must be at least 8 characters with uppercase, lowercase, digit, and special character.");
    } else if (!success) {
        showAlert("Login Failed", "Invalid email or password.");
    } else {
        System.out.println("Login successful");

        // ✅ FIX: Use different name or remove Stage keyword
        Stage primaryStage = (Stage) ((Node) e.getSource()).getScene().getWindow();

        HomeView hv = new HomeView();
        hv.createHomeView(primaryStage);  // call your home view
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

        Scene scene1 = new Scene(root, 1290, 650);
        stage.setScene(scene1);
        stage.setTitle("Customer Login");
        // stage.setScene(scene1);
        // page1Scene=scene1;
        // primStage=stage;
        // stage.show();
    }
    // private void initialize(){
    //         HomeView homeView=new HomeView();
    //         homeView.setStage(primStage);
    //         homeView.setScene(page2Scene);
    //     }

    private void showRegistrationForm(Stage stage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #1b0d2d, #361c4f);");

        VBox regCard = createStyledCard();
        regCard.setAlignment(Pos.CENTER);

        // ImageView profileIcon = new ImageView(new Image(new File("Assets/proicon.png").toURI().toString()));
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

        Label emailLabel = new Label("Email");
        emailLabel.setTextFill(Color.WHITE);
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email address");

        Label passLabel = new Label("Password");
        passLabel.setTextFill(Color.WHITE);
        PasswordField passField = new PasswordField();
        passField.setPromptText("Create a password");

        Label confirmLabel = new Label("Confirm Password");
        confirmLabel.setTextFill(Color.WHITE);
        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Re-enter password");

        Button registerBtn = new Button("Register");
        registerBtn.setStyle("-fx-background-color: #f8b500; -fx-text-fill: #1b0d2d;");
        registerBtn.setOnAction(e -> {
            String email = emailField.getText().trim();
            String password= passField.getText().trim();
            String confirm = confirmField.getText().trim();
            boolean sucess=CustomerSignUpController.signUp(email,password);

            if (email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                showAlert("Error", "All fields are required.");
            } else if (!isValidEmail(email)) {
                showAlert("Invalid Email", "Please enter a valid email address.");
            } else if (!isStrongPassword(password)) {
                showAlert("Weak Password", "Password must be at least 8 characters with uppercase, lowercase, digit, and special character.");
            } else if (!password.equals(confirm)) {
                showAlert("Password Mismatch", "Passwords do not match.");
            } else {
                System.out.println("Registered successfully!");
                start(stage); // return to login
            }
            // HomeView hv = new HomeView();
            // hv.createHomeView();
        });

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #f8b500;");
        backBtn.setOnAction(e -> start(stage));

        VBox emailBox = new VBox(5, emailLabel, emailField);
        emailBox.setAlignment(Pos.CENTER_LEFT);

        VBox passBox = new VBox(5, passLabel, passField);
        passBox.setAlignment(Pos.CENTER_LEFT);

        VBox confirmBox = new VBox(5, confirmLabel, confirmField);
        confirmBox.setAlignment(Pos.CENTER_LEFT);

        HBox registerBox = new HBox(registerBtn);
        registerBox.setAlignment(Pos.CENTER);

        HBox backBox = new HBox(backBtn);
        backBox.setAlignment(Pos.CENTER);

        regCard.getChildren().addAll(
                profilePic,
                title,
                emailBox,
                passBox,
                confirmBox,
                registerBox,
                backBox
        );

        root.setCenter(regCard);

        Scene scene = new Scene(root, 1290, 650);
        stage.setScene(scene);
    }

    private VBox createStyledCard() {
        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setMaxWidth(400);
        card.setMaxHeight(480);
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

    public static void main(String[] args) {
        launch(args);
    }
}
