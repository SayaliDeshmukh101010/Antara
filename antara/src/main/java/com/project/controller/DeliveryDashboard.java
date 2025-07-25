package com.project.controller;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ButtonBar;
import java.util.Optional;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.SetOptions;
import com.project.config.FirebaseIntialization;
import com.project.view.ChooseRolePage;
import com.project.view.DeliveryDashboardUI;
import com.project.view.session;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

public class DeliveryDashboard {
     List<QueryDocumentSnapshot> documents;


    private VBox activeCards;
    private VBox completedCards;

    // private Map<String, String> profileData;
    // private String uploadedImagePath = null;
    // private ImageView sidebarImageView;

    private VBox contentArea;

    public DeliveryDashboard(VBox contentArea) {
        this.contentArea = contentArea;
    }

    public void loadLogout(){

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
    confirmAlert.setTitle("Confirm Logout");
    confirmAlert.setHeaderText(null);
    confirmAlert.setContentText("Do you want to log out?");
    
    ButtonType yesButton = new ButtonType("Yes", ButtonBar.ButtonData.YES);
    
    ButtonType noButton = new ButtonType("No", ButtonBar.ButtonData.NO);
    confirmAlert.getButtonTypes().setAll(yesButton, noButton);

    confirmAlert.showAndWait().ifPresent(response -> {
            if (response == yesButton) {
                 Stage currentStage = (Stage) contentArea.getScene().getWindow();
                
                    // ✅ Navigate to ChooseRolePage
                    ChooseRolePage choose= new ChooseRolePage();
                    choose.start(currentStage);
               
            }
        });
    }

    public void loadDashboard(){
        ToggleButton toggleStatus = new ToggleButton("Online");
        toggleStatus.setSelected(true);
        toggleStatus.setStyle("-fx-background-color: #4caf50; -fx-text-fill: white;");

        toggleStatus.selectedProperty().addListener((obs, wasSelected, isSelected) -> {
            if (isSelected) {
                toggleStatus.setText("Online");
                toggleStatus.setStyle("-fx-background-color: #4caf50; -fx-text-fill: white;");
                DeliveryDashboardUI.status.setText("Availability: Online");
                DeliveryDashboardUI.status.setTextFill(Color.LIGHTGREEN);
            } else {
                toggleStatus.setText("Offline");
                toggleStatus.setStyle("-fx-background-color: #e53935; -fx-text-fill: white;");
                DeliveryDashboardUI.status.setText("Availability: Offline");
                DeliveryDashboardUI.status.setTextFill(Color.RED);
            }
        });

        HBox statusToggleBox = new HBox(toggleStatus);
        statusToggleBox.setAlignment(Pos.TOP_RIGHT);
        statusToggleBox.setPadding(new Insets(10, 20, 0, 0));
        statusToggleBox.setPrefWidth(Double.MAX_VALUE);

        VBox box = new VBox(20);
        box.setAlignment(Pos.TOP_LEFT);
        box.setPadding(new Insets(40));
        box.setStyle("-fx-background-color: linear-gradient(to bottom, #0d0c1d, #1f1b2e);");

        Label title = new Label("Dashboard");
        title.setFont(Font.font("Georgia", 30));
        title.setTextFill(Color.web("#e6c36b")); // Golden color

        VBox orderCard = new VBox(15);
        orderCard.setPadding(new Insets(25));
        orderCard.setStyle("-fx-background-color: rgba(255, 255, 255, 0.08); -fx-background-radius: 14; -fx-border-color: #ffd700; -fx-border-radius: 14;");
        orderCard.setMaxWidth(1200);

        Label orderId = new Label("Order #12345");
        orderId.setFont(Font.font("Verdana", 20));
        orderId.setTextFill(Color.web("#e0e0e0"));

        Label product = new Label("Stone: Blue Sapphire");
        product.setTextFill(Color.web("#c5cae9"));

        Label location = new Label("Location: 789 Cedar St, Springfield");
        location.setTextFill(Color.web("#c5cae9"));

        Label timerLabel = new Label();
        timerLabel.setFont(Font.font("Arial", 16));
        timerLabel.setTextFill(Color.web("#ef9a9a"));

        int countdownSeconds = 1200;
        IntegerProperty timeLeft = new SimpleIntegerProperty(countdownSeconds);
        timerLabel.textProperty().bind(timeLeft.asString("⏳ Time Left: %d sec"));

        HBox timerBox = new HBox(timerLabel);
        timerBox.setAlignment(Pos.TOP_RIGHT);
        timerBox.setPrefWidth(Double.MAX_VALUE);

        HBox actions = new HBox(15);
        Button accept = new Button("Accept");
        Button reject = new Button("Reject");
        accept.setStyle("-fx-background-color: #512da8; -fx-text-fill: white;");
        reject.setStyle("-fx-background-color: #303f9f; -fx-text-fill: white;");
        actions.getChildren().addAll(accept, reject);
        actions.setAlignment(Pos.CENTER_RIGHT);

        Timeline countdown = new Timeline(new KeyFrame(Duration.seconds(1), e -> timeLeft.set(timeLeft.get() - 1)));
        countdown.setCycleCount(countdownSeconds);
        countdown.play();
        countdown.setOnFinished(e -> {
            accept.setDisable(true);
            reject.setDisable(true);
            timerLabel.setText("🔔 Time Out!");
        });

        orderCard.getChildren().addAll(timerBox, orderId, product, location, actions);
        box.getChildren().addAll(statusToggleBox, title, orderCard);
        contentArea.getChildren().setAll(box);
    
    }

    public void loadEmergency() {
        contentArea.getChildren().clear();

        VBox emergencyPage = new VBox(30);
        emergencyPage.setPadding(new Insets(30));
        emergencyPage.setStyle("-fx-background-color: linear-gradient(to bottom, #0d0c1d, #1f1b2e);");
        emergencyPage.setAlignment(Pos.TOP_CENTER);

        // === Title ===
        Label title = new Label("⏳ Emergency Center");
        title.setFont(Font.font("Georgia", 28));
        title.setTextFill(Color.web("#e6c36b"));

        // === Buttons: SOS and Call Supervisor ===
        HBox buttonBox = new HBox(30);
        buttonBox.setAlignment(Pos.CENTER);

        Button sosBtn = new Button("🚨 SOS");
        sosBtn.setPrefWidth(160);
        sosBtn.setPrefHeight(50);
        sosBtn.setFont(Font.font("Verdana", 14));
        sosBtn.setStyle("-fx-background-color: #512da8; -fx-text-fill: #e0e0e0; -fx-background-radius: 12;");
        sosBtn.setOnMouseEntered(e -> sosBtn.setStyle("-fx-background-color: #303f9f; -fx-text-fill: #ffffff; -fx-background-radius: 12;"));
        sosBtn.setOnMouseExited(e -> sosBtn.setStyle("-fx-background-color: #512da8; -fx-text-fill: #e0e0e0; -fx-background-radius: 12;"));

        Button callBtn = new Button("🔔 Call Supervisor");
        callBtn.setPrefWidth(180);
        callBtn.setPrefHeight(50);
        callBtn.setFont(Font.font("Verdana", 14));
        callBtn.setStyle("-fx-background-color: #512da8; -fx-text-fill: #e0e0e0; -fx-background-radius: 12;");
        callBtn.setOnMouseEntered(e -> callBtn.setStyle("-fx-background-color: #303f9f; -fx-text-fill: #ffffff; -fx-background-radius: 12;"));
        callBtn.setOnMouseExited(e -> callBtn.setStyle("-fx-background-color: #512da8; -fx-text-fill: #e0e0e0; -fx-background-radius: 12;"));

        buttonBox.getChildren().addAll(sosBtn, callBtn);

        // === Emergency Report Form ===
        VBox formBox = new VBox(20);
        formBox.setPadding(new Insets(30));
        formBox.setStyle("-fx-background-color: #2e2b4f; -fx-background-radius: 18; -fx-effect: dropshadow(gaussian, #00000088, 8, 0, 0, 2);");
        formBox.setAlignment(Pos.CENTER);
        formBox.setMaxWidth(380);

        Label formTitle = new Label("📝 Report Incident");
        formTitle.setFont(Font.font("Georgia", 22));
        formTitle.setTextFill(Color.web("#e6c36b"));

        // Incident Type
        VBox typeBox = new VBox(5);
        typeBox.setAlignment(Pos.CENTER_LEFT);
        Label typeLabel = new Label("Incident Type");
        typeLabel.setFont(Font.font("Arial", 14));
        typeLabel.setTextFill(Color.web("#c5cae9"));
        ComboBox<String> incidentType = new ComboBox<>();
        incidentType.getItems().addAll(
                "Accident",
                "Vehicle Breakdown",
                "Injury",
                "Package Damage",
                "Customer Misbehaviour",
                "Other"
        );
        incidentType.setPrefWidth(300);
        incidentType.setPromptText("Select type");
        typeBox.getChildren().addAll(typeLabel, incidentType);

        // Description
        VBox descBox = new VBox(5);
        descBox.setAlignment(Pos.CENTER_LEFT);
        Label descLabel = new Label("Description");
        descLabel.setFont(Font.font("Arial", 14));
        descLabel.setTextFill(Color.web("#c5cae9"));
        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Describe the incident...");
        descriptionArea.setPrefRowCount(4);
        descriptionArea.setPrefWidth(300);
        descriptionArea.setStyle("-fx-control-inner-background: #1f1b2e; -fx-text-fill: #e0e0e0;");
        descBox.getChildren().addAll(descLabel, descriptionArea);

        // Upload Label
        Label uploadLabel = new Label("Upload Image (Optional)");
        uploadLabel.setFont(Font.font("Arial", 14));
        uploadLabel.setTextFill(Color.web("#c5cae9"));

        // Upload Button
        Button uploadBtn = new Button("📤 Upload Image");
        uploadBtn.setFont(Font.font("Verdana", 13));
        uploadBtn.setStyle("-fx-background-color: #303f9f; -fx-text-fill: #ffffff; -fx-background-radius: 10;");
        uploadBtn.setOnMouseEntered(e -> uploadBtn.setStyle("-fx-background-color: #512da8; -fx-text-fill: white; -fx-background-radius: 10;"));
        uploadBtn.setOnMouseExited(e -> uploadBtn.setStyle("-fx-background-color: #303f9f; -fx-text-fill: white; -fx-background-radius: 10;"));

        uploadBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Upload Image");
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
            File file = fileChooser.showOpenDialog(new Stage());
            if (file != null) {
                System.out.println("Image uploaded: " + file.getAbsolutePath());
            }
        });

        // Submit Button
        Button submitBtn = new Button("Submit Report");
        submitBtn.setFont(Font.font("Verdana", 13));
        submitBtn.setStyle("-fx-background-color: #303f9f; -fx-text-fill: #ffffff; -fx-background-radius: 10;");
        submitBtn.setPrefWidth(220);
        submitBtn.setPrefHeight(35);
        submitBtn.setOnMouseEntered(e -> submitBtn.setStyle("-fx-background-color: #512da8; -fx-text-fill: white; -fx-background-radius: 10;"));
        submitBtn.setOnMouseExited(e -> submitBtn.setStyle("-fx-background-color: #303f9f; -fx-text-fill: white; -fx-background-radius: 10;"));

        VBox centerBtnBox = new VBox(15, uploadLabel, uploadBtn, submitBtn);
        centerBtnBox.setAlignment(Pos.CENTER);

        formBox.getChildren().addAll(formTitle, typeBox, descBox, centerBtnBox);

        emergencyPage.getChildren().addAll(title, buttonBox, formBox);
        contentArea.getChildren().add(emergencyPage);
    }

    public void loadOrders() {
        VBox ordersContainer = new VBox(30);
        ordersContainer.setPadding(new Insets(40));
        ordersContainer.setStyle("-fx-background-color: linear-gradient(to bottom, #0d0c1d, #1f1b2e);");
        ordersContainer.setAlignment(Pos.TOP_CENTER);

        // Section: Active Orders
        Label activeLabel = new Label("🔮 Active Orders");
        activeLabel.setFont(Font.font("Georgia", 24));
        activeLabel.setTextFill(Color.web("#e6c36b"));
        activeLabel.setAlignment(Pos.CENTER_LEFT);
        activeLabel.setMaxWidth(Double.MAX_VALUE);

        activeCards = new VBox(15);
        activeCards.getChildren().addAll(
            createOrderCard("ORD-001", "Pune", "In Progress", true),
            createOrderCard("ORD-002", "Mumbai", "In Progress", true)
        );
        checkEmptyState(activeCards, "✨ No active orders");

        // Section: Completed Orders
        Label completedLabel = new Label("🌌 Completed Orders");
        completedLabel.setFont(Font.font("Georgia", 24));
        completedLabel.setTextFill(Color.web("#e6c36b"));
        completedLabel.setAlignment(Pos.CENTER_LEFT);
        completedLabel.setMaxWidth(Double.MAX_VALUE);

        completedCards = new VBox(15);
        completedCards.getChildren().addAll(
            createOrderCard("ORD-003", "Nagpur", "Delivered", false),
            createOrderCard("ORD-004", "Nashik", "Delivered", false)
        );
        checkEmptyState(completedCards, "✨ No completed orders");

        ordersContainer.getChildren().addAll(activeLabel, activeCards, completedLabel, completedCards);
        contentArea.getChildren().setAll(ordersContainer);
    }

    private VBox createOrderCard(String orderId, String location, String status, boolean showMapButton) {
        VBox cardContainer = new VBox(10);
        cardContainer.setPadding(new Insets(15));
        cardContainer.setStyle("-fx-background-color: #2e294e; -fx-background-radius: 12; -fx-border-color: #ffd700; -fx-border-width: 1;");
        cardContainer.setAlignment(Pos.CENTER_LEFT);

        HBox topRow = new HBox(20);
        topRow.setAlignment(Pos.CENTER_LEFT);

        VBox leftInfo = new VBox(5);
        Label idLabel = new Label("Order ID: " + orderId);
        Label locLabel = new Label("Location: " + location);
        idLabel.setFont(Font.font("Georgia", 14));
        locLabel.setFont(Font.font("Georgia", 14));
        idLabel.setTextFill(Color.web("#e0e0e0"));
        locLabel.setTextFill(Color.web("#e0e0e0"));
        leftInfo.getChildren().addAll(idLabel, locLabel);

        VBox rightInfo = new VBox(5);
        rightInfo.setAlignment(Pos.CENTER_RIGHT);
        Label statusLabel = new Label(status);
        statusLabel.setFont(Font.font("Georgia", 14));
        statusLabel.setTextFill(status.equals("Delivered") ? Color.LIGHTGREEN : Color.web("#ef9a9a"));

        if (showMapButton) {
            Button mapButton = new Button("View Map");
            mapButton.setFont(Font.font("Verdana", 12));
            mapButton.setStyle("-fx-background-color: #303f9f; -fx-text-fill: white; -fx-background-radius: 8;");
            mapButton.setCursor(Cursor.HAND);
            mapButton.setOnMouseEntered(e -> mapButton.setStyle("-fx-background-color: #512da8; -fx-text-fill: white; -fx-background-radius: 8;"));
            mapButton.setOnMouseExited(e -> mapButton.setStyle("-fx-background-color: #303f9f; -fx-text-fill: white; -fx-background-radius: 8;"));
            rightInfo.getChildren().addAll(statusLabel, mapButton);
        } else {
            rightInfo.getChildren().add(statusLabel);
        }

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        topRow.getChildren().addAll(leftInfo, spacer, rightInfo);
        cardContainer.getChildren().add(topRow);

        if (showMapButton) {
            Button completedBtn = new Button("Mark as Completed");
            completedBtn.setFont(Font.font("Verdana", 13));
            completedBtn.setStyle("-fx-background-color: #303f9f; -fx-text-fill: white; -fx-background-radius: 8;");
            completedBtn.setCursor(Cursor.HAND);
            completedBtn.setOnMouseEntered(e -> completedBtn.setStyle("-fx-background-color: #512da8; -fx-text-fill: white; -fx-background-radius: 8;"));
            completedBtn.setOnMouseExited(e -> completedBtn.setStyle("-fx-background-color: #303f9f; -fx-text-fill: white; -fx-background-radius: 8;"));

            HBox completedBtnContainer = new HBox(completedBtn);
            completedBtnContainer.setAlignment(Pos.CENTER);

            completedBtn.setOnAction(e -> {
                activeCards.getChildren().remove(cardContainer);
                checkEmptyState(activeCards, "✨ No active orders");

                VBox completedCard = createOrderCard(orderId, location, "Delivered", false);
                completedCards.getChildren().add(completedCard);
                checkEmptyState(completedCards, "✨ No completed orders");
            });

            cardContainer.getChildren().add(completedBtnContainer);
        }

        return cardContainer;
    }

    private void checkEmptyState(VBox container, String message) {
        if (container.getChildren().isEmpty()) {
            Label emptyLabel = new Label(message);
            emptyLabel.setFont(Font.font("Georgia", 14));
            emptyLabel.setTextFill(Color.web("#c5cae9"));
            emptyLabel.setStyle("-fx-font-style: italic;");
            container.getChildren().add(emptyLabel);
        } else {
            container.getChildren().removeIf(node -> node instanceof Label && ((Label) node).getText().equals(message));
        }
    }

 // Profile Loading Code
public void loadProfile(VBox contentArea, ImageView sidebarImageView) {
    VBox profileContainer = new VBox(20);
    profileContainer.setPadding(new Insets(40));
    profileContainer.setAlignment(Pos.TOP_CENTER);
    profileContainer.setStyle("-fx-background-color: white; -fx-border-color: #dddddd; -fx-border-radius: 10;");

    Label heading = new Label("Profile Details");
    heading.setFont(Font.font("Verdana", FontWeight.BOLD, 22));
    heading.setTextFill(Color.web("#1c1c1c"));

    GridPane profileGrid = new GridPane();
    profileGrid.setVgap(10);
    profileGrid.setHgap(30);
    profileGrid.setAlignment(Pos.CENTER_LEFT);
    profileGrid.setPadding(new Insets(20, 10, 20, 10));

    // Create fields
    TextField nameField = new TextField();
    TextField mobileField = new TextField();
    TextField emailField = new TextField();
    TextField genderField = new TextField();
    TextField dobField = new TextField();
    TextField locationField = new TextField();
    TextField altMobileField = new TextField();
    TextField vehicleField = new TextField();
    TextField adharField = new TextField();

    // Initialize all fields with empty values
   // for (TextField field : new TextField[]{nameField, mobileField, emailField, genderField, 
                                         // dobField, locationField, altMobileField, vehicleField, adharField}) {
       // field.setText("- not added -");
   // }

    // Load data from Firebase for specific user
     try {
                  String currentUserEmail = session.loggedInEmail;
documents = getAllDocuments("Dilevery");

for (QueryDocumentSnapshot doc : documents) {
    if (doc.getString("email").equalsIgnoreCase(currentUserEmail)) {
        nameField.setText(doc.getString("name"));
        emailField.setText(doc.getString("email"));
        mobileField.setText(doc.getString("Mobile Number"));
        genderField.setText(doc.getString("Gender"));
        dobField.setText(doc.getString("DOB"));
        locationField.setText(doc.getString("city"));
        altMobileField.setText(doc.getString("Emergency Mobile"));
        vehicleField.setText(doc.getString("Vehicle"));
        adharField.setText(doc.getString("adhar no"));
        break; // ✅ Stop after finding the correct document
    }
}

                } catch (Exception ex) {
                    ex.printStackTrace();
                }


    // Set text fields to read-only initially
    TextField[] allFields = {
        nameField, mobileField, emailField, genderField,
        dobField, locationField, altMobileField, vehicleField, adharField
    };

    for (TextField tf : allFields) {
        tf.setEditable(false);
        tf.setStyle("-fx-background-color: transparent; -fx-text-fill: #333;");
        tf.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
    }

    // Add label + field row by row
    profileGrid.add(new Label("Name"), 0, 0);               profileGrid.add(nameField, 1, 0);
    profileGrid.add(new Label("Mobile Number"), 0, 1);      profileGrid.add(mobileField, 1, 1);
    profileGrid.add(new Label("Email ID"), 0, 2);           profileGrid.add(emailField, 1, 2);
    profileGrid.add(new Label("Gender"), 0, 3);             profileGrid.add(genderField, 1, 3);
    profileGrid.add(new Label("Date of Birth"), 0, 4);      profileGrid.add(dobField, 1, 4);
    profileGrid.add(new Label("City"), 0, 5);               profileGrid.add(locationField, 1, 5);
    profileGrid.add(new Label("Emergency Mobile"), 0, 6);   profileGrid.add(altMobileField, 1, 6);
    profileGrid.add(new Label("Vehicle"), 0, 7);            profileGrid.add(vehicleField, 1, 7);
    profileGrid.add(new Label("Aadhar No"), 0, 8);          profileGrid.add(adharField, 1, 8);

    // Buttons
    Button editBtn = new Button("EDIT");
    editBtn.setStyle("-fx-background-color: #ff416c; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
    editBtn.setMinWidth(200);

    Button saveBtn = new Button("SAVE");
    saveBtn.setStyle("-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
    saveBtn.setMinWidth(200);
    saveBtn.setVisible(false);

    editBtn.setOnAction(ev -> {
        for (TextField tf : allFields) {
            tf.setEditable(true);
            tf.setStyle("-fx-background-color: #f9f9f9; -fx-text-fill: #000;");
        }
        editBtn.setVisible(false);
        saveBtn.setVisible(true);
    });

    saveBtn.setOnAction(ev -> {
        for (TextField tf : allFields) {
            tf.setEditable(false);
            tf.setStyle("-fx-background-color: transparent; -fx-text-fill: #333;");
        }
        editBtn.setVisible(true);
        saveBtn.setVisible(false);

         System.out.println("Updated Profile:");
                    System.out.println("Full Name: " + nameField.getText());
                    System.out.println("Mobile Number: " + mobileField.getText());
                    System.out.println("Email ID: " + emailField.getText());
                    System.out.println("Gender: " + genderField.getText());
                    System.out.println("DOB: " + dobField.getText());
                    System.out.println("Location: " + locationField.getText());
                    System.out.println("Alternate Mobile: " + altMobileField.getText());
                    System.out.println("adhar no: " + adharField.getText());
                    System.out.println("vehicle: " + vehicleField.getText());

        // Firebase update logic
        Map<String, Object> data = new HashMap<>();
        data.put("name", nameField.getText());
        data.put("email", emailField.getText());
        data.put("Mobile Number", mobileField.getText());
        data.put("Gender", genderField.getText());
        data.put("DOB", dobField.getText());
        data.put("city", locationField.getText());
        data.put("Emergency Mobile", altMobileField.getText());
        data.put("Vehicle", vehicleField.getText());
        data.put("adhar no", adharField.getText());
      String Email=emailField.getText();
                FirebaseInitilizationAuth firebaseinit=new FirebaseInitilizationAuth();
               firebaseinit.addUserToFirebase("Dilevery", Email, data);
               System.out.println("========== data added successfully=======================");

    });

    HBox buttonBox = new HBox(20, editBtn, saveBtn);
    buttonBox.setAlignment(Pos.CENTER);
    
    profileContainer.getChildren().addAll(heading, new Separator(), profileGrid, buttonBox);
    contentArea.getChildren().setAll(profileContainer);
}

// Signup Button Code (modified)

    public void loadTerms() {
        contentArea.getChildren().clear();

        VBox termsContainer = new VBox(20);
        termsContainer.setPadding(new Insets(30));
        termsContainer.setAlignment(Pos.TOP_CENTER);
        termsContainer.setStyle("-fx-background-color: #0B0F2A;");

        Label title = new Label("Delivery Partner Terms & Conditions");
        title.setFont(Font.font("Arial", 24));
        title.setTextFill(Color.web("#e6c36b"));
        title.setWrapText(true);

        VBox textBox = new VBox(15);
        textBox.setPadding(new Insets(20));
        textBox.setStyle("-fx-background-color: #1e2547; -fx-background-radius: 10;");
        textBox.setPrefWidth(800);

        String[] terms = {
                "1. Professional Conduct:\n- Respectful and professional behavior is mandatory.\n- Harassment or abuse leads to suspension or termination.",
                "2. Identification and Uniform:\n- Carry valid ID and wear official uniform during deliveries.",
                "3. Delivery Responsibilities:\n- Deliver to correct address, verify delivery, and avoid tampering.",
                "4. Compliance and Safety:\n- Follow traffic rules. No intoxicants during work hours.",
                "5. Device and App Usage:\n- Use app responsibly. Return any provided devices when required.",
                "6. Payment and Incentives:\n- Regular payouts. Bonuses for good performance. Deductions for violations.",
                "7. Confidentiality:\n- Do not share customer data. Breach leads to legal action.",
                "8. Termination Clause:\n- Fraud, misconduct, or violations may lead to instant termination.",
                "9. Emergency Response:\n- Contact emergency support immediately when needed.",
                "10. Policy Updates:\n- Terms may change. Continued use = acceptance of changes."
        };

        for (String clause : terms) {
            Label clauseLabel = new Label(clause);
            clauseLabel.setFont(Font.font("Arial", 14));
            clauseLabel.setTextFill(Color.WHITE);
            clauseLabel.setWrapText(true);
            textBox.getChildren().add(clauseLabel);
        }

        ScrollPane scrollPane = new ScrollPane(textBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(700);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        termsContainer.getChildren().addAll(title, scrollPane);
        contentArea.getChildren().add(termsContainer);
    }

     public void loadTraining() {
        contentArea.getChildren().clear();

        VBox dashboard = new VBox(30);
        dashboard.setPadding(new Insets(30));
        dashboard.setStyle("-fx-background-color: linear-gradient(to bottom, #0d0c1d, #1f1b2e);");
        dashboard.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Training Dashboard");
        title.setFont(Font.font("Georgia", 28));
        title.setTextFill(Color.web("#e6c36b")); // gold

        FlowPane trainingGrid = new FlowPane();
        trainingGrid.setHgap(20);
        trainingGrid.setVgap(20);
        trainingGrid.setPadding(new Insets(10));
        trainingGrid.setPrefWrapLength(1200);
        trainingGrid.setAlignment(Pos.CENTER);

        trainingGrid.getChildren().addAll(
                createTrainingCard("Customer Communication", "10 mins", "Not Started", 0),
                createTrainingCard("Safety Training", "15 mins", "Completed", 1),
                createTrainingCard("Order Tracking", "8 mins", "In Progress", 0.5),
                createTrainingCard("Handling Emergencies", "12 mins", "Not Started", 0),
                createTrainingCard("Cold Chain Delivery", "20 mins", "Completed", 1),
                createTrainingCard("Traffic Rules", "18 mins", "In Progress", 0.7)
        );

        dashboard.getChildren().addAll(title, trainingGrid);
        contentArea.getChildren().add(dashboard);
    }

    private VBox createTrainingCard(String moduleName, String duration, String status, double progress) {
        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: #1e2547; -fx-background-radius: 12; -fx-effect: dropshadow(three-pass-box, rgba(255,215,0,0.3), 10, 0, 0, 5);");
        card.setPrefSize(300, 250);

        Label title = new Label(moduleName);
        title.setFont(Font.font("Verdana", 16));
        title.setTextFill(Color.web("#c5cae9")); // soft purple-blue

        Label time = new Label("Duration: " + duration);
        time.setFont(Font.font("Arial", 14));
        time.setTextFill(Color.web("#e0e0e0")); // light gray

        Label stat = new Label("Status: " + status);
        stat.setFont(Font.font("Arial", 14));
        stat.setTextFill(Color.web("#e0e0e0"));

        ProgressBar progressBar = new ProgressBar(progress);
        progressBar.setPrefWidth(250);
        progressBar.setStyle("-fx-accent: #FFDB58" ); // gold progress

        Button actionButton = new Button(
                status.equals("Completed") ? "Review" :
                        status.equals("In Progress") ? "Resume" :
                                "Start"
        );
        actionButton.setFont(Font.font("Arial", 13));
        actionButton.setStyle("-fx-background-color: #512da8; -fx-text-fill: white; -fx-background-radius: 8;");
        actionButton.setPrefWidth(100);

        card.getChildren().addAll(title, time, stat, progressBar, actionButton);
        return card;
    }

    public void loadWallet() {
        contentArea.getChildren().clear();

        VBox walletBox = new VBox(30);
        walletBox.setPadding(new Insets(30));
        walletBox.setStyle("-fx-background-color: linear-gradient(to bottom, #0d0c1d, #1f1b2e);");
        walletBox.setAlignment(Pos.TOP_CENTER);

        // Balance Cards
        HBox cardRow = new HBox(35);
        cardRow.setAlignment(Pos.CENTER);
        cardRow.getChildren().addAll(
                createCard("Wallet Balance", "₹2,350.00", Color.web("#e6c36b")),
                createCard("Pending Withdrawal", "₹1,000 - Awaiting Approval", Color.web("#ef9a9a")),
                createCard("Bonuses Earned", "₹500", Color.web("#c5cae9"))
        );
        walletBox.getChildren().add(cardRow);

        // Table Header
        Label tableTitle = new Label("💰 Recent Wallet Activities");
        tableTitle.setFont(Font.font("Georgia", 20));
        tableTitle.setTextFill(Color.web("#e6c36b")); // gold
        walletBox.getChildren().add(tableTitle);

        // TableView Setup
        TableView<WalletRow> table = new TableView<>();
        table.setPrefWidth(800);
        table.setStyle("-fx-background-color: #1e2547; -fx-text-fill: #e0e0e0; -fx-font-family: 'Verdana'; -fx-background-radius: 12;");

        TableColumn<WalletRow, String> dateCol = new TableColumn<>("Date & Time");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateCol.setPrefWidth(220);

        TableColumn<WalletRow, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        descCol.setPrefWidth(350);

        TableColumn<WalletRow, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeCol.setPrefWidth(120);

        TableColumn<WalletRow, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        amountCol.setPrefWidth(100);

        table.getColumns().addAll(dateCol, descCol, typeCol, amountCol);

        // Sample Data
        ObservableList<WalletRow> data = FXCollections.observableArrayList(
                new WalletRow("2025-07-17 14:32", "Delivery Completed - #123", "Delivery", "₹350"),
                new WalletRow("2025-07-16 19:10", "5-Star Bonus", "Bonus", "₹150"),
                new WalletRow("2025-07-15 10:50", "Delivery completed - #234", "Delivery", "₹400")
        );
        table.setItems(data);

        walletBox.getChildren().add(table);
        contentArea.getChildren().add(walletBox);
    }

    private VBox createCard(String title, String value, Color valueColor) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(20));
        card.setPrefWidth(260);
        card.setPrefHeight(140);
        card.setStyle("-fx-background-color: #1f1b2e; -fx-background-radius: 16; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(255,215,0,0.25), 10, 0, 0, 4);");

        Label titleLabel = new Label(title);
        titleLabel.setTextFill(Color.web("#e0e0e0"));
        titleLabel.setFont(Font.font("Verdana", 16));

        Label valueLabel = new Label(value);
        valueLabel.setTextFill(valueColor);
        valueLabel.setFont(Font.font("Georgia", 22));

        card.getChildren().addAll(titleLabel, valueLabel);
        return card;
    }

    // Inner class to hold table data
    public static class WalletRow {
        private final String date;
        private final String description;
        private final String type;
        private final String amount;

        public WalletRow(String date, String description, String type, String amount) {
            this.date = date;
            this.description = description;
            this.type = type;
            this.amount = amount;
        }

        public String getDate() { return date; }
        public String getDescription() { return description; }
        public String getType() { return type; }
        public String getAmount() { return amount; }
    }
    public List<QueryDocumentSnapshot> getAllDocuments(String collectionName) throws Exception {
        return FirebaseIntialization.db
                .collection(collectionName)
                .get()
                .get()
                .getDocuments();
    }

}
