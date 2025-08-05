package com.project.view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ChooseRolePage  {

  public Stage start(Stage primaryStage) {
    // Main layout
    BorderPane root = new BorderPane();
    
    // Set background image (replace "Assets/background.jpg" with your actual image path)
    root.setStyle("-fx-background-image: url('assets/images/HomeBackground.jpg');" +
                 "-fx-background-size: cover;" +
                 "-fx-background-position: center center;" +
                 "-fx-background-repeat: no-repeat;");

    // Center container
    HBox cardContainer = new HBox(70);
    cardContainer.setAlignment(Pos.CENTER);

    // Customer Login Card
    VBox customerCard = createCard(
            "Customer Login",
            "Assets/customericon.png"
    );

    // Work With Us Card
    VBox workWithUsCard = createCard(
            "Work With Us",
            "Assets/dileveryicon.png"
    );

    cardContainer.getChildren().addAll(customerCard, workWithUsCard);
    root.setCenter(cardContainer);

    Scene scene = new Scene(root, 1534, 800);  // Changed screen size here
    primaryStage.setScene(scene);
    primaryStage.setTitle("Choose Role - Antara");
    primaryStage.show();
    return primaryStage;
}

    private VBox createCard(String labelText, String imagePath) {
        VBox card = new VBox(20);
        card.setPrefSize(260, 260);
        card.setMaxSize(260, 260);
        card.setAlignment(Pos.CENTER);
        card.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #fceabb, #f8b500);" +
            "-fx-background-radius: 18px;" +
            "-fx-border-color: #ffd700;" +
            "-fx-border-width: 3px;" +
            "-fx-border-radius: 18px;"
        );

        DropShadow shadow = new DropShadow(20, Color.GOLDENROD);
        card.setEffect(shadow);

        // Image
        ImageView icon = new ImageView(new Image(imagePath));
        icon.setFitWidth(90);
        icon.setFitHeight(90);

        // Label
        Label label = new Label(labelText);
        label.setFont(Font.font("Georgia", FontWeight.BOLD, 20));
        label.setTextFill(Color.web("#4b2e83"));

        // Hover effect
        card.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> {
            card.setScaleX(1.05);
            card.setScaleY(1.05);
            card.setEffect(new Glow(0.5));
        });

        card.addEventHandler(MouseEvent.MOUSE_EXITED, e -> {
            card.setScaleX(1.0);
            card.setScaleY(1.0);
            card.setEffect(shadow);
        });

        // Click event with updated logic
        card.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
            try {
                Stage currentStage = (Stage) card.getScene().getWindow(); 
                if (labelText.equals("Customer Login")) {
                    new CustomerLoginPage().start(currentStage);
                } else if (labelText.equals("Work With Us")) {
                    new DeliveryPersonLoginPage().start(currentStage);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        card.getChildren().addAll(icon, label);
        return card;
    }
}