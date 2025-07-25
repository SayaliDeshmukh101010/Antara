// package declaration
package com.project.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.project.config.FirebaseIntialization;
import com.project.controller.FirebaseInitilizationAuth;

public class CustomerProfile {
    List<QueryDocumentSnapshot> documents;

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

            // Add onClick navigation
            card.setOnMouseClicked(e -> {
                try {
                    Stage currentStage = (Stage) card.getScene().getWindow(); // get the current window

                    // if (title.equals("Orders")) {
                    // OrdersPage ordersPage = new OrdersPage();
                    // ordersPage.loadOrdersPage(currentStage);

                    // } else
                    if (title.equals("Wishlist")) {
                        ShopeeFavoritesUI wishlistPage = new ShopeeFavoritesUI();
                        wishlistPage.shopeeFavoritesUI(currentStage);

                    } else if (title.equals("Cart")) {
                        ShoppingCartUI cartPage = new ShoppingCartUI();
                        cartPage.shoppingCartUI(currentStage);
                    }
                    // } else if (title.equals("Help Center")) {
                    // HelpCenterPage helpCenterPage = new HelpCenterPage();
                    // helpCenterPage.loadHelpCenter(currentStage);
                    // }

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

        contentBox.getChildren().addAll(cardRow1, cardRow2);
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
    String currentUserEmail = session.loggedInEmail;  // ✅ use correct session reference
    documents = getAllDocuments("Customer");

    for (QueryDocumentSnapshot doc : documents) {
        if (doc.getString("email").equalsIgnoreCase(currentUserEmail)) {
            nameField.setText(doc.getString("name"));
            mobileField.setText(doc.getString("Mobile Number"));
            emailField.setText(doc.getString("email"));
            genderComboBox.setValue(doc.getString("Gender"));
            dobField.setText(doc.getString("DOB"));
            locationField.setText(doc.getString("Location"));
            altMobileField.setText(doc.getString("Alternate Moblie"));
            hintNameField.setText(doc.getString("HintName"));
            break; // ✅ Stop once we find matching email
        }
    }
} catch (Exception ex) {
    ex.printStackTrace();
}

                // Set text fields to read-only initially
                TextField[] allFields = {
                    nameField, mobileField, emailField,dobField,
                    locationField, altMobileField, hintNameField
                };

                for (TextField tf : allFields) {
                    tf.setEditable(false);
                    tf.setStyle("-fx-background-color: transparent; -fx-text-fill: #333;");
                    tf.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
                }
                 genderComboBox.setStyle("-fx-background-color: transparent; -fx-text-fill: #333;");
        
                genderComboBox.setDisable(true);

                // Add label + field row by row
                grid.add(new Label("Full Name"), 0, 0);      grid.add(nameField, 1, 0);
                grid.add(new Label("Mobile Number"), 0, 1);  grid.add(mobileField, 1, 1);
                grid.add(new Label("Email ID"), 0, 2);       grid.add(emailField, 1, 2);
                grid.add(new Label("Gender"), 0, 3);         grid.add(genderComboBox, 1, 3);
                grid.add(new Label("Date of Birth"), 0, 4);  grid.add(dobField, 1, 4);
                grid.add(new Label("Location"), 0, 5);       grid.add(locationField, 1, 5);
                grid.add(new Label("Alternate Mobile"), 0, 6); grid.add(altMobileField, 1, 6);
                grid.add(new Label("Hint Name"), 0, 7);      grid.add(hintNameField, 1, 7);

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
                    genderComboBox.setVisible(true);
            genderComboBox.setStyle("-fx-background-color: transparent; -fx-text-fill: #333;");
            editBtn.setVisible(true);
            saveBtn.setVisible(false);

                    System.out.println("Updated Profile:");
                    System.out.println("Full Name: " + nameField.getText());
                    System.out.println("Mobile Number: " + mobileField.getText());
                    System.out.println("Email ID: " + emailField.getText());
                    System.out.println("Gender: " + genderComboBox.getValue());
                    System.out.println("DOB: " + dobField.getText());
                    System.out.println("Location: " + locationField.getText());
                    System.out.println("Alternate Mobile: " + altMobileField.getText());
                    System.out.println("Hint Name: " + hintNameField.getText());

                    Map<String, Object> data = new HashMap<>();
                data.put("name", nameField.getText());
                data.put("email", emailField.getText());
                data.put("Mobile Number", mobileField.getText());
                data.put("Gender", genderComboBox.getValue());
                data.put("DOB", dobField.getText());
                data.put("Location", locationField.getText());
                data.put("Alternate Moblie", altMobileField.getText());
                data.put("HintName", hintNameField.getText());
                String Email=emailField.getText();
               
                FirebaseInitilizationAuth firebaseinit=new FirebaseInitilizationAuth();
               firebaseinit.addUserToFirebase("Customer", Email, data);
               System.out.println("========== data added successfully=======================");

                    // 🔄 Optional: Firebase update logic here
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

        ImageView logo = createCircularImage("assets/images/Homelogo.jpg", 40);

        Circle border = new Circle(20);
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

        HBox searchBox = new HBox();
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.setSpacing(5);
        searchBox.setStyle("-fx-background-color: white; -fx-padding: 5px; -fx-background-radius: 10px;");

        ImageView searchIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/54/54481.png"));
        searchIcon.setFitWidth(20);
        searchIcon.setFitHeight(20);

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search...");
        searchBar.setPrefWidth(400);
        searchBar.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        searchBox.getChildren().addAll(searchIcon, searchBar);

        ImageView profileImage = createCircularImage("assets/images/profileIcon.png", 40);
        Circle whiteBorder = new Circle(20);
        whiteBorder.setFill(Color.TRANSPARENT);
        whiteBorder.setStroke(Color.GOLDENROD);
        whiteBorder.setStrokeWidth(3);

        StackPane profile = new StackPane();
        profile.getChildren().addAll(whiteBorder, profileImage);

        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, searchBox, spacerRight, profile);
        return navbar;
    }

    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30));
        footer.setStyle("-fx-background-color: #0B0F2A ;");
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
                createLabel("Email: Antara@gmail.com"));

        HBox socialIcons = new HBox(10);
        socialIcons.setAlignment(Pos.CENTER_LEFT);
        socialIcons.getChildren().addAll(
                createSocialIcon("instagram.png"),
                createSocialIcon("facebook.png"),
                createSocialIcon("twitter.png"),
                createSocialIcon("linkedin.png"));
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
                createLabel("Calculators"));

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
        label.setTextFill(Color.WHITE);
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
        Image image = new Image("file:" + path);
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
        BorderPane root = new BorderPane();
        root.setTop(createNavbar());
        root.setCenter(createContent());
        root.setBottom(createFooter());

        Scene scene = new Scene(root, 1200, 800); // Set your preferred size
        stage.setScene(scene);
        stage.setTitle("Customer Profile");
        stage.show();
    }
}
