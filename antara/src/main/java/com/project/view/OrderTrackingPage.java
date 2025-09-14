package com.project.view;

import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.project.config.FirebaseIntialization;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.concurrent.ExecutionException;

public class OrderTrackingPage {

    public Stage orderstracking(Stage primaryStage) {
        System.out.println("Current session email: " + session.loggedInEmail);
        
        VBox root = new VBox();
        root.setStyle("-fx-background-color: #ffffffff;");
        root.setSpacing(0);

        // Add navbar at top
        root.getChildren().add(createNavbar());
        root.getChildren().add(createBackIconRow());

        // Main content container with loading indicator
        VBox contentContainer = new VBox(20);
        contentContainer.setPadding(new Insets(20));
        contentContainer.setAlignment(Pos.TOP_CENTER);
        
        Label titleLabel = new Label("YOUR ORDERS");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setTextFill(Color.web("#2c2c54"));
        titleLabel.setPadding(new Insets(0, 0, 20, 0));
        contentContainer.getChildren().add(titleLabel);
        
        Label loadingLabel = new Label("Loading your orders...");
        loadingLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #333;");
        contentContainer.getChildren().add(loadingLabel);
        
        root.getChildren().add(contentContainer);
        root.getChildren().add(createFooter());

        // Create scroll pane
        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: white; -fx-border-color: white;");

        Scene scene = new Scene(scrollPane, 1534, 800);
        primaryStage.setTitle("Astro Stone Order Tracking");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Load orders asynchronously
        loadOrders(contentContainer);

        return primaryStage;
    }

    private void loadOrders(VBox contentContainer) {
        new Thread(() -> {
            try {
                String customerEmail = session.loggedInEmail;
                System.out.println("DEBUG: Logged in email: " + customerEmail);
                
                if (customerEmail == null || customerEmail.isEmpty()) {
                    Platform.runLater(() -> {
                        contentContainer.getChildren().clear();
                        contentContainer.getChildren().add(new Label("Please login to view your orders"));
                    });
                    return;
                }

                // Query orders for the current customer
                QuerySnapshot query = FirebaseIntialization.db
                    .collection("Customer_Orders")
                    .whereEqualTo("CustomerEmail", customerEmail)
                    .get()
                    .get();
                
                System.out.println("DEBUG: Found " + query.size() + " orders");
                
                Platform.runLater(() -> {
                    // Keep the title but remove loading label
                    contentContainer.getChildren().removeIf(node -> node instanceof Label && ((Label)node).getText().equals("Loading your orders..."));
                    
                    if (query.isEmpty()) {
                        Label noOrdersLabel = new Label("No orders found");
                        noOrdersLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
                        contentContainer.getChildren().add(noOrdersLabel);
                        return;
                    }

                    VBox ordersContainer = new VBox(20);
                    ordersContainer.setPadding(new Insets(20));
                    ordersContainer.setAlignment(Pos.TOP_CENTER);
                    
                    for (QueryDocumentSnapshot document : query) {
                        try {
                            // Extract all fields with null checks
                            // In your loadOrders method, replace the field extraction with proper type handling:
String orderId = document.getId();
String stoneName = document.contains("StoneName") ? document.getString("StoneName") : "Unknown Stone";
Long priceLong = document.contains("Price") ? document.getLong("Price") : 0L;
String price = "₹" + priceLong.toString(); // Convert to string after getting as Long
Long quantityLong = document.contains("Quantity") ? document.getLong("Quantity") : 1L;
String quantity = quantityLong.toString(); // Convert to string after getting as Long
String status = document.contains("status") ? document.getString("status") : "Processing";
String imagePath = document.contains("imagePath") ? document.getString("imagePath") : "/default_gem.jpg";
String brand = document.contains("brand") ? document.getString("brand") : "Antara Gems";
String trackingNumber = document.contains("trackingNumber") ? 
    document.getString("trackingNumber") : "Not assigned yet";
String orderDate = document.contains("Date") ? document.getString("Date") : "Unknown date";
String deliveryDate = "Calculating...";

try {
    if (!orderDate.equals("Unknown date")) {
        // Parse the order date and add 10 days
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate date = LocalDate.parse(orderDate, formatter);
        LocalDate estimatedDate = date.plusDays(10);
        deliveryDate = estimatedDate.format(formatter);
    }
} catch (DateTimeParseException e) {
    System.err.println("Error parsing date: " + orderDate);
    deliveryDate = "Invalid date format";
}
                            // Create order card with all data
                            VBox card = createOrderCard(
                                orderId,
                                orderDate,
                                deliveryDate,
                                trackingNumber,
                                brand,
                                stoneName,
                                quantity,
                                price,
                                status
                                
                            );

                            ordersContainer.getChildren().add(card);
                        } catch (Exception e) {
                            e.printStackTrace();
                            Platform.runLater(() -> {
                                Label errorLabel = new Label("Error displaying order: " + e.getMessage());
                                errorLabel.setTextFill(Color.RED);
                                contentContainer.getChildren().add(errorLabel);
                            });
                        }
                    }
                    
                    contentContainer.getChildren().add(ordersContainer);
                });
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
                Platform.runLater(() -> {
                    contentContainer.getChildren().clear();
                    Label errorLabel = new Label("Error loading orders: " + e.getMessage());
                    errorLabel.setTextFill(Color.RED);
                    contentContainer.getChildren().add(errorLabel);
                });
            }
        }).start();
    }

    private VBox createOrderCard(String orderId, String orderDate, String deliveryDate, 
                               String trackingNumber, String brand, String productName, 
                               String quantity, String price, String currentStatus
                              ) {
        VBox card = new VBox();
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10; " +
                     "-fx-border-color: #e0e0e0; -fx-border-radius: 10; -fx-border-width: 1; " +
                     "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 0);");
        card.setPrefWidth(1000);
        card.setMaxWidth(1000);
        card.setAlignment(Pos.TOP_LEFT);
        card.setPadding(new Insets(20));
        card.setSpacing(15);

        // Order Header Info
        HBox orderHeader = new HBox();
        orderHeader.setAlignment(Pos.CENTER_LEFT);
        orderHeader.setSpacing(20);

        VBox leftText = new VBox(5);
        Label orderLabel = new Label("ORDER #" + orderId.substring(0, 8).toUpperCase());
        orderLabel.setStyle("-fx-text-fill: #2c2c54; -fx-font-weight: bold; -fx-font-size: 16;");
        
        Label dateLabel = new Label("Placed on: " + orderDate);
        dateLabel.setStyle("-fx-font-size: 12; -fx-text-fill: #666;");
        leftText.getChildren().addAll(orderLabel, dateLabel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        VBox rightText = new VBox(5);
        Label deliveryLabel = new Label("Estimated delivery: " + deliveryDate);
        deliveryLabel.setStyle("-fx-font-size: 12; -fx-text-fill: #666;");
        
        Label trackingLabel = new Label("Tracking #: " + trackingNumber);
        trackingLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c2c54; -fx-font-size: 12;");
        rightText.getChildren().addAll(deliveryLabel, trackingLabel);

        orderHeader.getChildren().addAll(leftText, spacer, rightText);

        // Product Row
        HBox productRow = new HBox(20);
        productRow.setAlignment(Pos.CENTER_LEFT);
        productRow.setStyle("-fx-background-color: #f9f9f9; -fx-background-radius: 8;");
        productRow.setPadding(new Insets(15));

        // Product Image
       // ImageView productImage = createProductImageView(imagePath);
       // productImage.setFitWidth(80);
        //productImage.setFitHeight(80);

        // Product Details
        VBox productDetails = new VBox(8);
        productDetails.setAlignment(Pos.TOP_LEFT);
        
        Label brandLabel = new Label(brand);
        brandLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14; -fx-text-fill: #2c2c54;");

        Label nameLabel = new Label(productName);
        nameLabel.setStyle("-fx-font-size: 16; -fx-text-fill: #333; -fx-font-weight: bold;");

        HBox detailsRow = new HBox(15);
        Label quantityLabel = new Label("Qty: " + quantity);
        quantityLabel.setStyle("-fx-font-size: 14; -fx-text-fill: #666;");
        
        Label priceLabel = new Label("Price: " + price);
        priceLabel.setStyle("-fx-font-size: 14; -fx-text-fill: #666;");
        
        detailsRow.getChildren().addAll(quantityLabel, priceLabel);
        productDetails.getChildren().addAll(brandLabel, nameLabel, detailsRow);

        productRow.getChildren().addAll( productDetails);

        // Status Bar
        HBox statusBar = new HBox();
        statusBar.setAlignment(Pos.CENTER_LEFT);
        statusBar.setStyle("-fx-background-color: #f0f0f0; -fx-background-radius: 5;");
        statusBar.setPadding(new Insets(10, 15, 10, 15));
        
        Label statusLabel = new Label("Status: ");
        statusLabel.setStyle("-fx-font-size: 14; -fx-text-fill: #666;");
        
        Label statusValue = new Label(currentStatus);
        statusValue.setStyle("-fx-font-size: 14; -fx-text-fill: #2c2c54; -fx-font-weight: bold;");
        
        statusBar.getChildren().addAll(statusLabel, statusValue);

        // Delivery Progress
        VBox progressContainer = new VBox(10);
        progressContainer.setPadding(new Insets(15, 0, 0, 0));
        
        Label progressTitle = new Label("Order Progress");
        progressTitle.setStyle("-fx-font-size: 14; -fx-text-fill: #2c2c54; -fx-font-weight: bold;");
        
        HBox deliverySteps = new HBox(0);
        deliverySteps.setAlignment(Pos.CENTER_LEFT);
        deliverySteps.setSpacing(0);

        String[] steps = {"Ordered", "Processing", "Shipped", "Delivered"};
        String[] icons = {"📝", "🔄", "🚚", "✅"};

        for (int i = 0; i < steps.length; i++) {
            VBox stepBox = new VBox(5);
            stepBox.setAlignment(Pos.CENTER);
            stepBox.setMinWidth(150);

            StackPane circleContainer = new StackPane();
            Circle circle = new Circle(20);
            Label icon = new Label(icons[i]);

            if (isStepCompleted(steps[i], currentStatus)) {
                circle.setFill(Color.web("#a29bfe"));
                icon.setTextFill(Color.WHITE);
            } else {
                circle.setFill(Color.WHITE);
                circle.setStroke(Color.web("#a29bfe"));
                circle.setStrokeWidth(2);
                icon.setTextFill(Color.web("#a29bfe"));
            }

            icon.setStyle("-fx-font-size: 12;");
            circleContainer.getChildren().addAll(circle, icon);

            Label label = new Label(steps[i]);
            label.setStyle("-fx-font-size: 12; -fx-text-fill: " + 
                         (isStepCompleted(steps[i], currentStatus) ? "#2c2c54" : "#999") + ";");

            stepBox.getChildren().addAll(circleContainer, label);
            deliverySteps.getChildren().add(stepBox);

            // Add connector line except for last step
            if (i < steps.length - 1) {
                Region line = new Region();
                line.setPrefHeight(2);
                line.setPrefWidth(30);
                line.setStyle("-fx-background-color: " +
                        (isStepCompleted(steps[i + 1], currentStatus) ? "#a29bfe" : "#e0e0e0") + ";");
                line.setMaxHeight(2);
                line.setMinHeight(2);
                line.setTranslateY(10);
                deliverySteps.getChildren().add(line);
            }
        }

        progressContainer.getChildren().addAll(progressTitle, deliverySteps);

        // Action Buttons
        HBox buttonBar = new HBox(10);
        buttonBar.setAlignment(Pos.CENTER_RIGHT);
        
        // Button trackButton = new Button("Track Order");
        // trackButton.setStyle("-fx-background-color: #a29bfe; -fx-text-fill: white; -fx-font-weight: bold;");
        
        Button helpButton = new Button("Need Help?");
        helpButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #2c2c54; -fx-border-color: #2c2c54; -fx-border-width: 1;");
        
        buttonBar.getChildren().addAll(helpButton);

        card.getChildren().addAll(orderHeader, productRow, statusBar, progressContainer, buttonBar);
        return card;
    }

   private ImageView createProductImageView(String imagePath) {
    try {
        // Use the constructor that takes an InputStream
        Image image = new Image(getClass().getResourceAsStream(imagePath), 80, 80, true, true);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(80);
        imageView.setFitHeight(80);
        imageView.setPreserveRatio(true);
        imageView.setStyle("-fx-background-radius: 6;");
        return imageView;
    } catch (Exception e) {
        System.err.println("Could not load image: " + imagePath);
        // Create a placeholder with a gray background
        ImageView placeholder = new ImageView();
        placeholder.setFitWidth(80);
        placeholder.setFitHeight(80);
        placeholder.setStyle("-fx-background-color: #f0f0f0; -fx-background-radius: 6;");
        
        // Add text overlay
        Label errorLabel = new Label("No Image");
        errorLabel.setStyle("-fx-text-fill: #999; -fx-font-size: 10;");
        StackPane stackPane = new StackPane(placeholder, errorLabel);
        
        return placeholder;
    }
}

// private ImageView createSocialIcon(String iconPath) {
//     try {
//         // Use the constructor that takes an InputStream
//         Image image = new Image(getClass().getResourceAsStream(iconPath), 24, 24, true, true);
//         ImageView imageView = new ImageView(image);
//         imageView.setFitWidth(24);
//         imageView.setFitHeight(24);
//         return imageView;
//     } catch (Exception e) {
//         System.err.println("Could not load social icon: " + iconPath);
//         ImageView placeholder = new ImageView();
//         placeholder.setFitWidth(24);
//         placeholder.setFitHeight(24);
//         placeholder.setStyle("-fx-background-color: #3b3b58;");
//         return placeholder;
//     }
// }

    private boolean isStepCompleted(String step, String currentStatus) {
        String[] order = {"Ordered", "Processing", "Shipped", "Delivered"};
        int currentIndex = -1;
        for (int i = 0; i < order.length; i++) {
            if (order[i].equalsIgnoreCase(currentStatus)) {
                currentIndex = i;
                break;
            }
        }
        
        int stepIndex = -1;
        for (int i = 0; i < order.length; i++) {
            if (order[i].equalsIgnoreCase(step)) {
                stepIndex = i;
                break;
            }
        }
        
        return stepIndex <= currentIndex;
    }

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle("-fx-background-color: #0B0F2A;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPrefHeight(100);
        navbar.setPadding(new Insets(20, 40, 20, 40));
        navbar.setSpacing(20);

        StackPane homelogo = createCircularFramedImage("assets/images/Homelogo.jpg");
        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 20));
        brandName.setStyle("-fx-text-fill: GOLDENROD;");

        HBox logoTextBox = new HBox(10);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);
        logoTextBox.getChildren().addAll(homelogo, brandName);

        StackPane profile = createCircularFramedImage("assets/images/profileIcon.png");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacer, profile);
        return navbar;
    }

    private StackPane createCircularFramedImage(String imagePath) {
    try {
        InputStream stream = getClass().getResourceAsStream("/" + imagePath);
        if (stream == null) {
            throw new Exception("Image not found: " + imagePath);
        }

        Image image = new Image(stream);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(50);
        imageView.setFitHeight(50);
        imageView.setClip(new Circle(25, 25, 25));

        Circle border = new Circle(25, 25, 27);
        border.setStroke(Color.GOLDENROD);
        border.setFill(Color.TRANSPARENT);
        border.setStrokeWidth(2);

        return new StackPane(border, imageView);
    } catch (Exception e) {
        System.err.println("Could not load navbar image: /" + imagePath + " => " + e.getMessage());
        Circle placeholder = new Circle(25);
        placeholder.setFill(Color.GRAY);
        return new StackPane(placeholder);
    }
}


    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30,30,10,30));
        footer.setStyle("-fx-background-color: #0B0F2A;");
        footer.setAlignment(Pos.CENTER);

        HBox content = new HBox(120);
        content.setAlignment(Pos.TOP_CENTER);

        VBox contactBox = new VBox(10);
        Label title = new Label("Antara");
        title.setFont(Font.font("Arial", 18));
        title.setStyle("-fx-text-fill: GOLD; -fx-font-weight: bold;");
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
                createSocialIcon("/instagram.png"),
                createSocialIcon("/facebook.png"),
                createSocialIcon("/twitter.png"),
                createSocialIcon("/linkedin.png")
        );
        contactBox.getChildren().add(socialIcons);

        VBox linksBox = new VBox(10);
        Label linksTitle = new Label("Useful Links");
        linksTitle.setFont(Font.font("Arial", 18));
        linksTitle.setStyle("-fx-text-fill: GOLD; -fx-font-weight: bold;");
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
        servicesTitle.setStyle("-fx-text-fill: GOLD; -fx-font-weight: bold;");
        
        servicesBox.getChildren().addAll(
                servicesTitle,
                createLabel("Certified Stone"),
                createLabel("How to choose a Stone"),
                createLabel("Shipping Info"),
                createLabel("Customer Support"),
                createLabel("Graphic Design")
        );

        content.getChildren().addAll(contactBox, linksBox, servicesBox);
        Label copyrightLabel = new Label("© Copyright Antara. All Rights Reserved");
        copyrightLabel.setStyle("-fx-text-fill: white;");
        copyrightLabel.setPadding(new Insets(20));

        footer.getChildren().addAll(content, copyrightLabel);
        return footer;
    }

    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        return label;
    }

    private ImageView createSocialIcon(String iconPath) {
        try {
            Image image = new Image(getClass().getResourceAsStream(iconPath));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(24);
            imageView.setFitHeight(24);
            return imageView;
        } catch (Exception e) {
            System.err.println("Could not load social icon: " + iconPath);
            ImageView placeholder = new ImageView();
            placeholder.setFitWidth(24);
            placeholder.setFitHeight(24);
            placeholder.setStyle("-fx-background-color: #3b3b58;");
            return placeholder;
        }
    }
    private HBox createBackIconRow() {
        ImageView backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/left-arrow.png")));
        backIcon.setFitWidth(30);
        backIcon.setFitHeight(30);
        backIcon.setCursor(Cursor.HAND);
        backIcon.setOnMouseClicked(e -> {
            System.out.println("🔙 Back icon clicked");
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
}