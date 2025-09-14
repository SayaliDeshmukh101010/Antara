package com.project.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class payment  {

    public Stage paymentGateway(Stage primaryStage) {
        showUPIPopup();
        return primaryStage;
    }

    public void showUPIPopup() {
    Stage popup = new Stage();
    popup.initModality(Modality.APPLICATION_MODAL);
    popup.initStyle(StageStyle.UNDECORATED); // Removed system close button

    BorderPane mainRoot = new BorderPane();
    mainRoot.setStyle("-fx-background-color: #ffffff; -fx-border-color: #cccccc; -fx-border-radius: 10; -fx-background-radius: 10;");
    mainRoot.setPadding(new Insets(20));

    VBox root = new VBox(20);
    root.setAlignment(Pos.CENTER);

    // ❌ Custom Close Button
    Label closeLabel = new Label("❌");
    closeLabel.setStyle("-fx-font-size: 18; -fx-text-fill: #888;");
    closeLabel.setOnMouseEntered(e -> closeLabel.setStyle("-fx-font-size: 18; -fx-text-fill: red; -fx-cursor: hand;"));
    closeLabel.setOnMouseExited(e -> closeLabel.setStyle("-fx-font-size: 18; -fx-text-fill: #888;"));
    closeLabel.setOnMouseClicked(e -> popup.close());

    HBox closeBar = new HBox(closeLabel);
    closeBar.setAlignment(Pos.TOP_RIGHT);
    closeBar.setPadding(new Insets(0, 0, 10, 0));

    // Title
    Label title = new Label("Add your payment method");
    title.setFont(Font.font("Verdana", 20));
    title.setTextFill(Color.web("#333"));

    // Buttons
    HBox buttonBox = new HBox(20);
    buttonBox.setAlignment(Pos.CENTER);

    ButtonWithIcon paytm = new ButtonWithIcon("Paytm", "assets/images/payment/paytm.jpg");
    ButtonWithIcon phonepe = new ButtonWithIcon("PhonePe", "assets/images/payment/phonepay.jpeg");
    ButtonWithIcon gpay = new ButtonWithIcon("Gpay", "assets/images/payment/gpay.jpg");

    buttonBox.getChildren().addAll(paytm, phonepe, gpay);

    // UPI ID input
    VBox upiBox = new VBox(10);
    upiBox.setAlignment(Pos.CENTER);
    Label upiLabel = new Label("Enter UPI ID:");
    upiLabel.setFont(Font.font(15)); // Updated
    TextField upiInput = new TextField();
    upiInput.setPromptText("example@upi");
    upiInput.setMaxWidth(250);
    root.requestFocus();
    upiBox.getChildren().addAll(upiLabel, upiInput);

    // Cash on Delivery option
    RadioButton codOption = new RadioButton("Cash on Delivery");
    codOption.setFont(Font.font(15)); // Updated
    codOption.setAlignment(Pos.CENTER_LEFT);

    // Place Order Button
    Button placeOrderBtn = new Button("Place Order");
    placeOrderBtn.setPrefWidth(250); // Updated
    placeOrderBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 24 10 24; -fx-background-radius: 5;");
    placeOrderBtn.setOnMouseEntered(e -> placeOrderBtn.setStyle("-fx-background-color: #1976D2; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 10 10 10; -fx-background-radius: 5;"));
    placeOrderBtn.setOnMouseExited(e -> placeOrderBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 10 10 10; -fx-background-radius: 5;"));

    placeOrderBtn.setOnAction(e -> showOrderConfirmedScene(popup));

    // Add elements to root
    root.getChildren().addAll(closeBar, title, buttonBox, upiBox, codOption);
    mainRoot.setCenter(root);

    HBox buttonContainer = new HBox(placeOrderBtn);
    buttonContainer.setAlignment(Pos.CENTER);
    buttonContainer.setPadding(new Insets(10, 0, 0, 0));
    mainRoot.setBottom(buttonContainer);

    Scene scene = new Scene(mainRoot, 400, 500);
    popup.setScene(scene);
    popup.show();
}

public void showOrderConfirmedScene(Stage stage) {
    VBox confirmBox = new VBox(20);
    confirmBox.setAlignment(Pos.CENTER);
    confirmBox.setPadding(new Insets(20));

    // ❌ Custom close button
    Label closeLabel = new Label("❌");
    closeLabel.setStyle("-fx-font-size: 18; -fx-text-fill: #888;");
    closeLabel.setOnMouseEntered(e -> closeLabel.setStyle("-fx-font-size: 18; -fx-text-fill: red; -fx-cursor: hand;"));
    closeLabel.setOnMouseExited(e -> closeLabel.setStyle("-fx-font-size: 18; -fx-text-fill: #888;"));
    closeLabel.setOnMouseClicked(e -> stage.close());

    HBox topBar = new HBox(closeLabel);
    topBar.setAlignment(Pos.TOP_RIGHT);
    topBar.setPadding(new Insets(10, 10, 0, 0));

    ImageView confirmedImage = new ImageView(new Image("/assets/confirm.png")); 
    confirmedImage.setFitHeight(150);
    confirmedImage.setFitWidth(150);

    Label confirmText = new Label("Order Confirmed !!");
    confirmText.setFont(Font.font("Verdana", 18));
    confirmText.setTextFill(Color.web("#4CAF50"));

    // Main layout with top bar and content
    BorderPane layout = new BorderPane();
    layout.setTop(topBar);
    layout.setCenter(confirmBox);

    confirmBox.getChildren().addAll(confirmedImage, confirmText);

    Scene confirmScene = new Scene(layout, 400, 500);
    stage.setScene(confirmScene);
}

    // Custom Button class
    class ButtonWithIcon extends StackPane {
        public ButtonWithIcon(String text, String iconPath) {
            VBox box = new VBox(5);
            box.setAlignment(Pos.CENTER);
            ImageView imageView = new ImageView(new Image(iconPath));
            imageView.setFitHeight(40);
            imageView.setFitWidth(40);

            Label label = new Label(text);
            label.setFont(Font.font("Arial", 15));

            box.getChildren().addAll(imageView, label);
            getChildren().add(box);
            setPadding(new Insets(10));
            setStyle("-fx-background-color: #f2f2f2; -fx-border-color: #dddddd; -fx-border-radius: 10; -fx-background-radius: 10;");

            setOnMouseEntered((MouseEvent e) -> setStyle("-fx-background-color: #e0e0e0; -fx-border-color: #aaaaaa; -fx-border-radius: 10; -fx-background-radius: 10;"));
            setOnMouseExited((MouseEvent e) -> setStyle("-fx-background-color: #f2f2f2; -fx-border-color: #dddddd; -fx-border-radius: 10; -fx-background-radius: 10;"));
        }
    }
}
