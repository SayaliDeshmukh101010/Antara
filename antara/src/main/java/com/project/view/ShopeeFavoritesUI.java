package com.project.view;

import com.project.model.Gemstone;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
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
import javafx.util.Duration;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShopeeFavoritesUI {

    private BorderPane root = new BorderPane();
    
    // Wishlist manager as inner class
    private static class WishlistManager {
        private static List<WishlistItem> wishlistItems = new ArrayList<>();
        
        public static class WishlistItem {
            private String name;
            private String imageUrl;
            private String price;
            private String stoneId;
            
            public WishlistItem(String name, String imageUrl, String price, String stoneId) {
                this.name = name;
                this.imageUrl = imageUrl;
                this.price = price;
                this.stoneId = stoneId;
            }
            
            public String getName() { return name; }
            public String getImageUrl() { return imageUrl; }
            public String getPrice() { return price; }
            public String getStoneId() { return stoneId; }
        }
        
        public static void addToWishlist(String name, String imageUrl, String price, String stoneId) {
            wishlistItems.add(new WishlistItem(name, imageUrl, price, stoneId));
        }
        
        public static List<WishlistItem> getWishlistItems() {
            return new ArrayList<>(wishlistItems);
        }
        
        public static void removeFromWishlist(String stoneId) {
            wishlistItems.removeIf(item -> item.getStoneId().equals(stoneId));
        }
    }

    public Stage shopeeFavoritesUI(Stage primaryStage) {
        // Top section: Navbar + Back Icon Row
        VBox topContainer = new VBox();
        topContainer.getChildren().addAll(createNavbar(), createBackIconRow());

        // Main content (Wishlist content)
        VBox content = new VBox(10);
        Label heading = createHeading("Wishlist 🌌");
        
        // Create a FlowPane to hold all wishlist cards
        FlowPane wishlistContainer = new FlowPane();
        wishlistContainer.setPadding(new Insets(20));
        wishlistContainer.setHgap(20);
        wishlistContainer.setVgap(20);
        
        // Add all wishlist items
        for (WishlistManager.WishlistItem item : WishlistManager.getWishlistItems()) {
            StackPane card = createGemstoneCard(item);
            wishlistContainer.getChildren().add(card);
        }
        
        // If wishlist is empty, show message
        if (WishlistManager.getWishlistItems().isEmpty()) {
            Label emptyLabel = new Label("Your wishlist is empty");
            emptyLabel.setFont(Font.font(18));
            emptyLabel.setStyle("-fx-text-fill: #666;");
            wishlistContainer.getChildren().add(emptyLabel);
        }

        VBox.setMargin(heading, new Insets(0, 0, 0, 30));
        VBox.setMargin(wishlistContainer, new Insets(0, 0, 20, 30));
        
        content.getChildren().addAll(heading, wishlistContainer);

        // Footer
        VBox footer = createFooter();

        // Combine all into one VBox
        VBox fullPage = new VBox();
        Region spacer = new Region();
        spacer.setMinHeight(30);
        fullPage.getChildren().addAll(topContainer, content, spacer, footer);

        root.setCenter(fullPage);

        // Wrap the entire BorderPane in a ScrollPane
        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setPannable(true);
        scrollPane.setFocusTraversable(false);
        scrollPane.setStyle("-fx-background-color: transparent;");
        root.setStyle("-fx-background-color: white;");

        // Scene setup
        Scene scene = new Scene(scrollPane, 1543, 800);
        primaryStage.setTitle("My Wishlist");
        primaryStage.setScene(scene);
        primaryStage.show();
        return primaryStage;
    }

    private Label createHeading(String text) {
        Label heading = new Label(text);
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        heading.setStyle("-fx-text-fill: #0B0F2A;");
        heading.setPadding(new Insets(20, 0, 10, 10));
        return heading;
    }

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #0B0F2A;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 40, 40));

        // Logo and Text Group
        StackPane homelogo = createCircularFramedImage("assets/images/Homelogo.jpg", 25);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 20));
        brandName.setStyle("-fx-text-fill: GOLDENROD; ");

        HBox logoTextBox = new HBox(10);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);
        logoTextBox.getChildren().addAll(homelogo, brandName);

        // Profile image with circular border
        StackPane profile = createCircularFramedImage("assets/images/profileIcon.png", 25);
        profile.setCursor(Cursor.HAND);
        profile.setOnMouseClicked(e -> {
            try {
                Stage currentStage = (Stage) profile.getScene().getWindow();
                CustomerProfile customerPage = new CustomerProfile();
                customerPage.showCustomerProfile(currentStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        applyHoverAndClickEffect(profile);

        // Cart icon
        ImageView cartIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/whiteCarIcon.png")));
        cartIcon.setFitWidth(30);
        cartIcon.setFitHeight(30);
        StackPane cartStack = new StackPane(cartIcon);
        cartStack.setPadding(new Insets(0, 5, 0, 0));

        cartIcon.setOnMouseClicked(e -> {
            System.out.println("cart clicked");
            try {
                Stage currentStage = (Stage) cartIcon.getScene().getWindow();
                ShoppingCartUI cartPage = new ShoppingCartUI();
                cartPage.shoppingCartUI(currentStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        applyHoverAndClickEffect(cartIcon);

        // Spacers
        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, spacerRight, cartStack, profile);
        return navbar;
    }
    private void applyHoverAndClickEffect(Node node) {
    ScaleTransition scaleIn = new ScaleTransition(Duration.millis(200), node);
    scaleIn.setToX(1.25);
    scaleIn.setToY(1.25);
    FadeTransition fadeIn = new FadeTransition(Duration.millis(200), node);
    fadeIn.setToValue(1.0);

    ScaleTransition scaleOut = new ScaleTransition(Duration.millis(200), node);
    scaleOut.setToX(1.0);
    scaleOut.setToY(1.0);
    FadeTransition fadeOut = new FadeTransition(Duration.millis(200), node);
    fadeOut.setToValue(0.9);

    node.setOnMouseEntered(e -> {
        scaleIn.playFromStart();
        fadeIn.playFromStart();

        if (node instanceof StackPane sp && !sp.getChildren().isEmpty()) {
            Node first = sp.getChildren().get(0);
            if (first instanceof Circle circle) {
                circle.setRadius(30); // Hover size
            }
        }
    });

    node.setOnMouseExited(e -> {
        scaleOut.playFromStart();
        fadeOut.playFromStart();

        if (node instanceof StackPane sp && !sp.getChildren().isEmpty()) {
            Node first = sp.getChildren().get(0);
            if (first instanceof Circle circle) {
                circle.setRadius(25); // Original size
            }
        }
    });

    node.setOnMousePressed(e -> {
        node.setScaleX(1.0);
        node.setScaleY(1.0);
    });

    node.setOnMouseReleased(e -> {
        node.setScaleX(1.25);
        node.setScaleY(1.25);
    });
}

    private StackPane createCircularFramedImage(String path, double radius) {
        Image image;
        try {
            InputStream imageStream = getClass().getResourceAsStream("/" + path);
            if (imageStream == null) {
                throw new Exception("Image not found");
            }
            image = new Image(imageStream);
        } catch (Exception e) {
            System.out.println("Image not found or invalid: " + path);
            image = new Image("https://via.placeholder.com/50");
        }

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(radius * 2);
        imageView.setFitHeight(radius * 2);
        imageView.setPreserveRatio(false);

        Circle clip = new Circle(radius, radius, radius);
        imageView.setClip(clip);

        Circle border = new Circle(radius);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.GOLDENROD);
        border.setStrokeWidth(3);

        StackPane stack = new StackPane(border, imageView);
        stack.setPrefSize(radius * 2 + 6, radius * 2 + 6);
        return stack;
    }

    private HBox createBackIconRow() {
        ImageView backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/left-arrow.png")));
        backIcon.setFitWidth(30);
        backIcon.setFitHeight(30);
        backIcon.setCursor(Cursor.HAND);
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
        box.setPadding(new Insets(0, 0, 0, 20));
        return box;
    }

    private StackPane createGemstoneCard(WishlistManager.WishlistItem item) {
        StackPane card = new StackPane();
        card.setMaxWidth(300);
        card.setPrefHeight(200);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #ccc;" +
            "-fx-border-radius: 10px;" +
            "-fx-background-radius: 10px;" +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 4);"
        );
        
        VBox cardContent = new VBox(10);
        cardContent.setPadding(new Insets(15));
        cardContent.setAlignment(Pos.TOP_CENTER);

        // Load image with proper error handling
        ImageView imageView;
        try {
            InputStream imageStream = getClass().getResourceAsStream(item.getImageUrl());
            if (imageStream == null) {
                throw new Exception("Image not found");
            }
            Image image = new Image(imageStream, 120, 120, true, true);
            imageView = new ImageView(image);
        } catch (Exception e) {
            imageView = new ImageView(new Image("https://via.placeholder.com/120"));
        }
        imageView.setFitWidth(120);
        imageView.setFitHeight(120);
        imageView.setPreserveRatio(true);

        Label nameLabel = new Label(item.getName());
        nameLabel.setFont(Font.font(16));
        nameLabel.setStyle("-fx-text-fill: #222;");

        Label priceLabel = new Label(item.getPrice());
        priceLabel.setFont(Font.font(14));
        priceLabel.setStyle("-fx-text-fill: #0B0F2A; -fx-font-weight: bold;");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button cartButton = new Button("🛒");
        cartButton.setStyle(
            "-fx-background-color: #ff6600;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-background-radius: 15px;" +
            "-fx-padding: 5px 15px;"
        );
        
        cartButton.setOnAction(e -> {
            try {
                Stage currentStage = (Stage) cartButton.getScene().getWindow();
                ShoppingCartUI cartPage = new ShoppingCartUI();
                
                // Add to cart with the item details
                cartPage.addItemToCart(
                    item.getImageUrl(),
                    "Gemstone",
                    item.getName(),
                    Integer.parseInt(item.getPrice().replaceAll("[^0-9]", "")),
                    1,
                    item.getStoneId()
                );
                
                Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                successAlert.setTitle("Added to Cart");
                successAlert.setHeaderText(null);
                successAlert.setContentText(item.getName() + " has been added to your cart!");
                successAlert.showAndWait();
                
                cartPage.shoppingCartUI(currentStage);
            } catch (Exception ex) {
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setTitle("Error");
                errorAlert.setHeaderText("Failed to Add to Cart");
                errorAlert.setContentText(ex.getMessage());
                errorAlert.showAndWait();
                ex.printStackTrace();
            }
        });

        Button removeButton = new Button("❌");
        removeButton.setStyle(
            "-fx-background-color: #ff3333;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-background-radius: 15px;" +
            "-fx-padding: 5px 15px;"
        );
        
        removeButton.setOnAction(e -> {
            WishlistManager.removeFromWishlist(item.getStoneId());
            // Refresh the wishlist page
            shopeeFavoritesUI((Stage) removeButton.getScene().getWindow());
        });
        
        buttonBox.getChildren().addAll(cartButton, removeButton);
        cardContent.getChildren().addAll(imageView, nameLabel, priceLabel, spacer, buttonBox);
        card.getChildren().add(cardContent);

        return card;
    }

    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30,30,10,30));
        footer.setStyle("-fx-background-color: #0B0F2A;");
        footer.setAlignment(Pos.CENTER);

        HBox content = new HBox(120);
        content.setAlignment(Pos.TOP_CENTER);

        // Column 1: Contact
        VBox contactBox = new VBox(10);
        Label title = new Label("Antara");
        title.setFont(Font.font("Arial", 18));
        title.setStyle("-fx-text-fill:GOLD;");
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
                createSocialIcon("instagram.png"),
                createSocialIcon("facebook.png"),
                createSocialIcon("twitter.png"),
                createSocialIcon("linkedin.png")
        );
        contactBox.getChildren().add(socialIcons);

        // Column 2: Useful Links
        VBox linksBox = new VBox(10);
        Label linksTitle = new Label("Useful Links");
        linksTitle.setFont(Font.font("Arial", 18));
        linksTitle.setStyle("-fx-text-fill:GOLD;");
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

        // Column 3: Services
        VBox servicesBox = new VBox(10);
        Label servicesTitle = new Label("Help & Support");
        servicesTitle.setFont(Font.font("Arial", 18));
        servicesTitle.setStyle("-fx-text-fill:GOLD;");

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
        label.setTextFill(Color.WHITE);
        return label;
    }

    private ImageView createSocialIcon(String iconFile) {
        String path = "/assets/images/" + iconFile;
        try {
            InputStream iconStream = getClass().getResourceAsStream(path);
            if (iconStream == null) {
                System.err.println("Image not found: " + path);
                return new ImageView(new Image("https://via.placeholder.com/24"));
            }
            Image image = new Image(iconStream);
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(24);
            imageView.setFitHeight(24);
            return imageView;
        } catch (Exception e) {
            System.err.println("Error loading image: " + path);
            return new ImageView(new Image("https://via.placeholder.com/24"));
        }
    }
    
    // Static method to add items to wishlist from other classes
  // In ShopeeFavoritesUI class
public static void addItemToWishlist(Gemstone gemstone) {
    if (gemstone != null && gemstone.getImagePaths() != null && !gemstone.getImagePaths().isEmpty()) {
        WishlistManager.addToWishlist(
            gemstone.getTitle(),
            gemstone.getImagePaths().get(0),
            gemstone.getPrice(),
            gemstone.getStoneId()
        );
    }
}

public static void addItemToWishlist(String title, String imagePath) {
    // Create a temporary Gemstone object with minimal required fields
    Gemstone gemstone = new Gemstone(imagePath, imagePath, null, imagePath, imagePath, imagePath);
    gemstone.setTitle(title);
    gemstone.setImagePaths(Collections.singletonList(imagePath));
    gemstone.setPrice("0"); // Default price
    gemstone.setStoneId("temp_" + System.currentTimeMillis()); // Temporary ID
    
    addItemToWishlist(gemstone);
}
}