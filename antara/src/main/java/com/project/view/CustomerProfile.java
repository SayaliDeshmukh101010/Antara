package com.project.view;

import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;

import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.project.config.FirebaseIntialization;
import com.project.controller.FirebaseInitilizationAuth;

public class CustomerProfile {
    List<QueryDocumentSnapshot> documents;
    public static String Custname;
    public static String location;

    private VBox createContent() {
        VBox contentBox = new VBox();
        contentBox.setSpacing(30);
        contentBox.setAlignment(Pos.TOP_CENTER);
        contentBox.setPadding(new Insets(40));
        contentBox.setStyle("-fx-background-color: white;");

        HBox cardRow1 = new HBox(40);
        cardRow1.setAlignment(Pos.CENTER);
        String[] cardTitles1 = { "Orders", "Wishlist", "Cart", "Help Center" };
        for (String title : cardTitles1) {
    StackPane card = createCard(title);

    card.setOnMouseClicked(e -> {
        try {
            Stage currentStage = (Stage) card.getScene().getWindow();

            if (title.equals("Wishlist")) {
                ShopeeFavoritesUI wishlistPage = new ShopeeFavoritesUI();
                wishlistPage.shopeeFavoritesUI(currentStage);
            } else if (title.equals("Cart")) {
                ShoppingCartUI cartPage = new ShoppingCartUI();
                cartPage.shoppingCartUI(currentStage);
            } else if (title.equals("Orders")) {
                OrderTrackingPage orderTrackingPage = new OrderTrackingPage();
                orderTrackingPage.orderstracking(currentStage);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });

    cardRow1.getChildren().add(card);
}

        HBox cardRow2 = new HBox(40);
        cardRow2.setAlignment(Pos.CENTER);
        String[] cardTitles2 = { "Settings", "Create Avatar" };
        for (String title : cardTitles2) {
            cardRow2.getChildren().add(createCard(title));
        }

        // Create logout button
        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: #ff416c; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px;");
        logoutBtn.setMinWidth(200);
        logoutBtn.setMinHeight(40);
        logoutBtn.setOnMouseEntered(e -> {
    ScaleTransition scaleIn = new ScaleTransition(Duration.millis(100), logoutBtn);
    scaleIn.setToX(1.05);
    scaleIn.setToY(1.05);
    scaleIn.play();
    logoutBtn.setStyle("-fx-background-color: #ff1a4a; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px;");
});

logoutBtn.setOnMouseExited(e -> {
    ScaleTransition scaleOut = new ScaleTransition(Duration.millis(100), logoutBtn);
    scaleOut.setToX(1.0);
    scaleOut.setToY(1.0);
    scaleOut.play();
    logoutBtn.setStyle("-fx-background-color: #ff416c; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px;");
});
        logoutBtn.setOnAction(e -> {
            Stage popup = new Stage();
            popup.initModality(Modality.APPLICATION_MODAL);
            popup.initStyle(StageStyle.UNDECORATED); // No OS title bar

            // Close (X) button
            Button closeBtn = new Button("✖");
            closeBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: red; -fx-font-size: 14px;");
            closeBtn.setOnAction(event -> popup.close());

            // Top bar with close button
            HBox topBar = new HBox(closeBtn);
            topBar.setAlignment(Pos.TOP_RIGHT);
            topBar.setPadding(new Insets(5, 5, 0, 0));

            // Confirmation message
            Label message = new Label("Do you want to log out?");
            message.setStyle("-fx-font-size: 16px;");
            message.setWrapText(true);

            // Yes/No buttons
            Button yesBtn = new Button("Yes");
            yesBtn.setStyle("-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-weight: bold;");
            yesBtn.setOnAction(ev -> {
                popup.close();
                Stage currentStage = (Stage) logoutBtn.getScene().getWindow();
                new ChooseRolePage().start(currentStage);
            });

            Button noBtn = new Button("No");
            noBtn.setStyle("-fx-background-color: #dc3545; -fx-text-fill: white; -fx-font-weight: bold;");
            noBtn.setOnAction(ev -> popup.close());

            HBox buttons = new HBox(15, yesBtn, noBtn);
            buttons.setAlignment(Pos.CENTER);

            VBox layout = new VBox(10, topBar, message, buttons);
            layout.setAlignment(Pos.CENTER);
            layout.setPadding(new Insets(20));
            layout.setStyle("-fx-background-color: white; -fx-border-color: #ccc; -fx-border-width: 1px; -fx-border-radius: 10; -fx-background-radius: 10;");

            Scene scene = new Scene(layout, 300, 150);
            popup.setScene(scene);
            popup.showAndWait();
        });

        contentBox.getChildren().addAll(cardRow1, cardRow2, logoutBtn);
        return contentBox;
    }

    private StackPane createCard(String title) {
        VBox card = new VBox(30);
        card.setMaxHeight(150);
        card.setAlignment(Pos.CENTER);
        card.setSpacing(10);
        card.setPadding(new Insets(20));
        card.setPrefSize(200, 150);
        card.setStyle(
                "-fx-background-color: WHITE;" +
                        "-fx-border-color: #ffd700; -fx-border-radius: 12;" +
                        "-fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0.2, 0, 4);");

        Label cardLabel = new Label(title);
        cardLabel.setFont(Font.font("Georgia", 20));
        cardLabel.setTextFill(Color.web("BLACK"));

        card.getChildren().add(cardLabel);

        card.setOnMouseEntered(e -> {
        ScaleTransition scaleIn = new ScaleTransition(Duration.millis(100), card);
        scaleIn.setToX(1.05); // 5% larger
        scaleIn.setToY(1.05);
        scaleIn.play();
        
        // Optional: Change border color on hover
        card.setStyle(card.getStyle() + "-fx-border-color: #ff9900;");
    });
    
    card.setOnMouseExited(e -> {
        ScaleTransition scaleOut = new ScaleTransition(Duration.millis(100), card);
        scaleOut.setToX(1.0); // Original size
        scaleOut.setToY(1.0);
        scaleOut.play();
        
        // Revert border color
        card.setStyle(card.getStyle().replace("-fx-border-color: #ff9900;", "") + 
                     "-fx-border-color: #ffd700;");
    });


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

                TextField nameField = new TextField();
                TextField mobileField = new TextField();
                TextField emailField = new TextField();
                ComboBox<String> genderComboBox = new ComboBox<>();
                genderComboBox.getItems().addAll("Male", "Female", "Other", "Prefer not to say");
                TextField dobField = new TextField();
                TextField locationField = new TextField();
                TextField altMobileField = new TextField();
                TextField hintNameField = new TextField();

                try {
                    String currentUserEmail = session.loggedInEmail;
                    if (currentUserEmail != null) {
                        QuerySnapshot query = FirebaseIntialization.db
                            .collection("Customer")
                            .whereEqualTo("CustomerEmail", currentUserEmail.toLowerCase().trim())
                            .limit(1)
                            .get()
                            .get();
                        
                        if (!query.isEmpty()) {
                            DocumentSnapshot doc = query.getDocuments().get(0);
                            nameField.setText(doc.getString("CustomerName") != null ? doc.getString("CustomerName") : "");
                            emailField.setText(doc.getString("CustomerEmail") != null ? doc.getString("CustomerEmail") : "");
                            genderComboBox.setValue(doc.getString("gender") != null ? doc.getString("gender") : "");
                            locationField.setText(doc.getString("address") != null ? doc.getString("address") : "");
                            
                            // Fields not in Firestore - set empty
                            mobileField.setText("");
                            dobField.setText("");
                            altMobileField.setText("");
                            hintNameField.setText("");
                        }
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                TextField[] allFields = {
                    nameField, mobileField, emailField, dobField,
                    locationField, altMobileField, hintNameField
                };
                location=locationField.getText();

                for (TextField tf : allFields) {
                    tf.setEditable(false);
                    tf.setStyle("-fx-background-color: transparent; -fx-text-fill: #333;");
                    tf.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
                }
                genderComboBox.setStyle("-fx-background-color: transparent; -fx-text-fill: #333;");
                genderComboBox.setDisable(true);

                grid.add(new Label("Full Name"), 0, 0);      grid.add(nameField, 1, 0);
                grid.add(new Label("Mobile Number"), 0, 1);  grid.add(mobileField, 1, 1);
                grid.add(new Label("Email ID"), 0, 2);       grid.add(emailField, 1, 2);
                grid.add(new Label("Gender"), 0, 3);         grid.add(genderComboBox, 1, 3);
                grid.add(new Label("Date of Birth"), 0, 4);  grid.add(dobField, 1, 4);
                grid.add(new Label("Location"), 0, 5);       grid.add(locationField, 1, 5);
                grid.add(new Label("Alternate Mobile"), 0, 6); grid.add(altMobileField, 1, 6);
                grid.add(new Label("Hint Name"), 0, 7);      grid.add(hintNameField, 1, 7);

                Custname = nameField.getText();
                System.out.println("cust" + Custname);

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
                    genderComboBox.setDisable(false);
                    editBtn.setVisible(false);
                    saveBtn.setVisible(true);
                });

                saveBtn.setOnAction(ev -> {
                    for (TextField tf : allFields) {
                        tf.setEditable(false);
                        tf.setStyle("-fx-background-color: transparent; -fx-text-fill: #333;");
                    }
                    genderComboBox.setDisable(true);
                    editBtn.setVisible(true);
                    saveBtn.setVisible(false);

                    Map<String, Object> data = new HashMap<>();
                    data.put("CustomerName", nameField.getText());
                    data.put("CustomerEmail", emailField.getText());
                    data.put("gender", genderComboBox.getValue());
                    data.put("address", locationField.getText());
                    
                    String Email = emailField.getText();
               
                    FirebaseInitilizationAuth firebaseinit = new FirebaseInitilizationAuth();
                    firebaseinit.addUserToFirebase("Customer", Email, data);
                    System.out.println("========== data updated successfully =======================");
                });

                VBox buttonBox = new VBox(10, editBtn, saveBtn);
                buttonBox.setAlignment(Pos.CENTER);
                VBox.setMargin(buttonBox, new Insets(30, 0, 0, 0));

                layout.getChildren().addAll(heading, separator, grid, buttonBox);

                Scene popupScene = new Scene(layout, 500, 600);
                popup.setScene(popupScene);

                Stage mainStage = (Stage) card.getScene().getWindow();
                popup.setX(mainStage.getX() + (mainStage.getWidth() - 500) / 2);
                popup.setY(mainStage.getY() + (mainStage.getHeight() - 600) / 2);

                popup.show();
            });
        }

        StackPane cardPane = new StackPane(card);
        return cardPane;
    }

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #0B0F2A ;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 40, 40));

        // Load logo image
        InputStream logoStream = getClass().getResourceAsStream("/assets/images/Homelogo.jpg");
        ImageView logo = new ImageView();
        if (logoStream != null) {
            logo = new ImageView(new Image(logoStream));
        } else {
            System.err.println("❌ Could not load logo image");
        }
        logo.setFitWidth(50);
        logo.setFitHeight(50);
        logo.setClip(new Circle(20, 20, 20));

        Circle border = new Circle(25);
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

        // Load profile image
        InputStream profileStream = getClass().getResourceAsStream("/assets/images/profileIcon.png");
        ImageView profileImage = new ImageView();
        if (profileStream != null) {
            profileImage = new ImageView(new Image(profileStream));
        } else {
            System.err.println("❌ Could not load profile image");
        }
        profileImage.setFitWidth(50);
        profileImage.setFitHeight(50);
        profileImage.setClip(new Circle(20, 20, 20));

        Circle whiteBorder = new Circle(25);
        whiteBorder.setFill(Color.TRANSPARENT);
        whiteBorder.setStroke(Color.GOLDENROD);
        whiteBorder.setStrokeWidth(3);

        StackPane profile = new StackPane();
        profile.getChildren().addAll(whiteBorder, profileImage);

        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, spacerRight, profile);
        return navbar;
    }

    private HBox createBackIconRow(Stage stage) {
        // 1. Create back icon
        ImageView backIcon = new ImageView();
        try {
            InputStream backIconStream = getClass().getResourceAsStream("/assets/Stone/whiteBackArrow.png");
            if (backIconStream != null) {
                backIcon.setImage(new Image(backIconStream));
            } else {
                backIcon.setImage(new Image(new File("src/main/resources/assets/Stone/left-arrow.png").toURI().toString()));
            }
        } catch (Exception e) {
            System.err.println("Failed to load back icon: " + e.getMessage());
            backIcon.setImage(createColorImage(30, 30, Color.RED));
        }
        backIcon.setFitWidth(30);
        backIcon.setFitHeight(30);
        backIcon.setCursor(javafx.scene.Cursor.HAND);

        backIcon.setOnMouseClicked(e -> {
            try {
                new HomeView().createHomeView(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // 2. Create background image
        ImageView backgroundImage = new ImageView();
        try {
            InputStream bgStream = getClass().getResourceAsStream("/assets/blueStone.jpg");
            if (bgStream != null) {
                backgroundImage.setImage(new Image(bgStream));
            } else {
                backgroundImage.setImage(new Image(new File("src/main/resources/assets/blueStone.jpg").toURI().toString()));
            }
        } catch (Exception e) {
            System.err.println("ERROR loading background: " + e.getMessage());
            backgroundImage.setImage(createColorImage(1534, 200, Color.LIGHTBLUE));
        }
        
        backgroundImage.setFitWidth(1534);
        backgroundImage.setFitHeight(200);
        backgroundImage.setPreserveRatio(false);

        // 3. Create name overlay
        Label nameLabel = new Label();
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        nameLabel.setTextFill(Color.WHITE);
        nameLabel.setStyle("-fx-text-fill: #FFD700; " +  // Gold color
                          "-fx-font-size: 28px; " +     // Increased font size
                          "-fx-font-weight: bold; " +
                          "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 5, 0, 0, 1);");
        
        // Fetch name from database
        try {
            String currentUserEmail = session.loggedInEmail;
            if (currentUserEmail != null) {
                // Get document directly by ID (email)
                DocumentSnapshot doc = FirebaseIntialization.db
                    .collection("Customer")
                    .document(currentUserEmail.toLowerCase().trim())
                    .get()
                    .get();
                
                if (doc.exists()) {
                    String userName = doc.getString("CustomerName"); // Note field name change
                    nameLabel.setText("Welcome, " + (userName != null ? userName : "User") + "!");
                }
            }
        } catch (Exception e) {
            System.err.println("Error fetching user name: " + e.getMessage());
            nameLabel.setText("Welcome!");
        }

        // 4. Create overlay container
        StackPane overlayPane = new StackPane(backgroundImage, nameLabel, backIcon);
        StackPane.setAlignment(backIcon, Pos.TOP_LEFT);
        StackPane.setAlignment(nameLabel, Pos.CENTER);
        StackPane.setMargin(backIcon, new Insets(10, 0, 0, 20));
        
        return new HBox(overlayPane);
    }

    private Image createColorImage(int width, int height, Color color) {
        Rectangle rect = new Rectangle(width, height, color);
        SnapshotParameters params = new SnapshotParameters();
        params.setFill(Color.TRANSPARENT);
        return rect.snapshot(params, null);
    }

    private ImageView loadImageWithFallbacks(String[] paths, double width, double height) {
        ImageView imageView = new ImageView();
        
        for (String path : paths) {
            try {
                InputStream stream = getClass().getResourceAsStream(path);
                if (stream != null) {
                    imageView.setImage(new Image(stream));
                    break;
                } else if (new File(path).exists()) {
                    imageView.setImage(new Image(new File(path).toURI().toString()));
                    break;
                }
            } catch (Exception e) {
                System.err.println("Failed to load image from: " + path);
            }
        }
        
        if (imageView.getImage() == null) {
            System.err.println("⚠️ Could not load image from any fallback path");
            // Create a placeholder
            Rectangle placeholder = new Rectangle(width, height, Color.LIGHTBLUE);
            imageView = new ImageView(placeholder.snapshot(null, null));
        }
        
        imageView.setFitWidth(width);
        imageView.setFitHeight(height);
        imageView.setPreserveRatio(false);
        return imageView;
    }

    private ImageView loadImage(String path, double width, double height) {
        ImageView imageView = new ImageView();
        try {
            InputStream stream = getClass().getResourceAsStream(path);
            if (stream != null) {
                imageView.setImage(new Image(stream));
            } else if (new File(path).exists()) {
                imageView.setImage(new Image(new File(path).toURI().toString()));
            }
        } catch (Exception e) {
            System.err.println("Failed to load image: " + path);
        }
        imageView.setFitWidth(width);
        imageView.setFitHeight(height);
        return imageView;
    }

    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30));
        footer.setStyle("-fx-background-color: #0B0F2A;");
        footer.setAlignment(Pos.CENTER);

        HBox content = new HBox(120);
        content.setAlignment(Pos.TOP_CENTER);

        // Contact Box
        VBox contactBox = new VBox(10);
        Label title = new Label("Antara");
        title.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 20px; -fx-font-weight: bold;");
        contactBox.getChildren().addAll(
                title,
                createLabel("Maharashtra"),
                createLabel("Pune, Narhe 411041"),
                createLabel("Phone: 9999999999"),
                createLabel("Email: Antara@gmail.com"));

        HBox socialIcons = new HBox(10);
        socialIcons.setAlignment(Pos.CENTER_LEFT);
        socialIcons.getChildren().addAll(
                createSocialIcon("instagram.png"),
                createSocialIcon("facebook.png"),
                createSocialIcon("twitter.png"),
                createSocialIcon("linkedin.png"));
        contactBox.getChildren().add(socialIcons);

        // Links Box
        VBox linksBox = new VBox(10);
        Label linksTitle = new Label("Useful Links");
        linksTitle.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 20px; -fx-font-weight: bold;");
        linksBox.getChildren().addAll(
                linksTitle,
                createLabel("About us"),
                createLabel("Gemstones"),
                createLabel("Talk with Astrologer"),
                createLabel("Kundli Reading"),
                createLabel("Astro learning hub"),
                createLabel("Career Guidance"),
                createLabel("Calculators"));

        // Services Box
        VBox servicesBox = new VBox(10);
        Label servicesTitle = new Label("Help & Support");
        servicesTitle.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 20px; -fx-font-weight: bold;");
        servicesBox.getChildren().addAll(
                servicesTitle,
                createLabel("Certified Stone"),
                createLabel("How to choose a Stone"),
                createLabel("Shipping Info"),
                createLabel("Customer Support"),
                createLabel("Graphic Design"));

        content.getChildren().addAll(contactBox, linksBox, servicesBox);
        Label copyright = new Label("© Copyright Antara. All Rights Reserved");
        copyright.setStyle("-fx-text-fill: white;");
        copyright.setPadding(new Insets(20));

        footer.getChildren().addAll(content, copyright);
        return footer;
    }

    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: white;"); // All other text in white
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
        InputStream imageStream = getClass().getResourceAsStream(path.startsWith("/") ? path : "/" + path);
        if (imageStream == null) {
            System.err.println("❌ Could not load image: " + path);
            return new ImageView();
        }
        
        Image image = new Image(imageStream);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(size);
        imageView.setFitHeight(size);
        imageView.setClip(new Circle(size / 2, size / 2, size / 2));
        return imageView;
    }

    public List<QueryDocumentSnapshot> getAllDocuments(String collectionName) throws Exception {
        return FirebaseIntialization.db
                .collection(collectionName)
                .get()
                .get()
                .getDocuments();
    }

    public void showCustomerProfile(Stage stage) {
        // Create the main container
        VBox mainContainer = new VBox();
        
        // Add all components to the main container
        mainContainer.getChildren().addAll(
            createNavbar(),
            createBackIconRow(stage),
            createContent(),
            createFooter()
        );
        
        // Create ScrollPane and configure it
        ScrollPane scrollPane = new ScrollPane(mainContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // Only vertical scrolling
        scrollPane.setStyle("-fx-background: white; -fx-border-color: transparent;");
        
        // Set up the scene
        Scene scene = new Scene(scrollPane, 1534, 800);
        stage.setScene(scene);
        stage.setTitle("Customer Profile");
        stage.show();
    }
}