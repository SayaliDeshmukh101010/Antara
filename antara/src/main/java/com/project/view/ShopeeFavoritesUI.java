package com.project.view;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ShopeeFavoritesUI {

    BorderPane root = new BorderPane();
    
    // Wishlist manager as inner class
    private static class WishlistManager {
        private static List<WishlistItem> wishlistItems = new ArrayList<>();
        
        public static class WishlistItem {
            private String name;
            private String imageUrl;
            
            public WishlistItem(String name, String imageUrl) {
                this.name = name;
                this.imageUrl = imageUrl;
            }
            
            public String getName() { return name; }
            public String getImageUrl() { return imageUrl; }
        }
        
        public static void addToWishlist(String name, String imageUrl) {
            wishlistItems.add(new WishlistItem(name, imageUrl));
        }
        
        public static List<WishlistItem> getWishlistItems() {
            return new ArrayList<>(wishlistItems);
        }
        
        public static void removeFromWishlist(String name) {
            wishlistItems.removeIf(item -> item.getName().equals(name));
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
            StackPane card = createPlanetCard(item.getName(), item.getImageUrl());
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
        Scene scene = new Scene(scrollPane, 1290, 650);
        primaryStage.setTitle("My Wishlist");
        primaryStage.setScene(scene);
        primaryStage.show();
        return primaryStage;
    }

    private Label createHeading(String text) {
        Label heading = new Label(text);
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        heading.setStyle("-fx-text-fill: #0B0F2A;;");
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
        profile.setOnMouseClicked((MouseEvent e) -> {
            try {
                Stage currentStage = (Stage) profile.getScene().getWindow();
                CustomerProfile customerPage = new CustomerProfile();
                customerPage.showCustomerProfile(currentStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Car icon
        ImageView carIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/whiteCarIcon.png")));
        carIcon.setFitWidth(30);
        carIcon.setFitHeight(30);
        StackPane carStack = new StackPane(carIcon);
        carStack.setPadding(new Insets(0, 5, 0, 0));

        carIcon.setOnMouseClicked(e -> {
            System.out.println("cart clicked");
            try {
                Stage currentStage1 = (Stage) carIcon.getScene().getWindow();
                ShoppingCartUI cartPage = new ShoppingCartUI();
                cartPage.shoppingCartUI(currentStage1);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Spacers
        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, spacerRight, carStack, profile);
        return navbar;
    }

    private StackPane createCircularFramedImage(String path, double radius) {
        Image image;
        try {
            image = new Image(getClass().getResourceAsStream("/" + path));
            if (image.isError()) throw new Exception();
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
        backIcon.setCursor(javafx.scene.Cursor.HAND);
        backIcon.setOnMouseClicked(e -> {
            System.out.println("🔙 Back icon clicked");
            try {
                root.setStyle("-fx-background-color: #f5f5dc;");
                Stage currentStage = (Stage) backIcon.getScene().getWindow();
                StonePage stonePage = new StonePage();
                stonePage.stonePage(currentStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox box = new HBox(backIcon);
        box.setAlignment(Pos.TOP_LEFT);
        box.setPadding(new Insets(0, 0, 0, 20));
        return box;
    }

    private StackPane createPlanetCard(String name, String imageUrl) {
        StackPane card = new StackPane();
        card.setMaxWidth(200);
        card.setPrefHeight(300);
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

        ImageView imageView = new ImageView(new Image(imageUrl));
        imageView.setFitWidth(120);
        imageView.setFitHeight(120);
        imageView.setPreserveRatio(true);

        Label label = new Label(name);
        label.setFont(Font.font(16));
        label.setStyle("-fx-text-fill: #222;");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button cartButton = new Button("🛒 Add to Cart");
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
                
                // Add the item to cart
                cartPage.addItemToCart(
                    imageUrl,        // image path
                    "Gemstone",      // type
                    name,            // name
                    1000,            // price (you'll need to get the actual price)
                    1                // quantity
                );
                
                // Show the cart page
                cartPage.shoppingCartUI(currentStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        
        Button removeButton = new Button("❌ Remove");
        removeButton.setStyle(
            "-fx-background-color: #ff3333;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-background-radius: 15px;" +
            "-fx-padding: 5px 15px;"
        );
        
        removeButton.setOnAction(e -> {
            WishlistManager.removeFromWishlist(name);
            // Refresh the wishlist page
            shopeeFavoritesUI((Stage) removeButton.getScene().getWindow());
        });
        
        buttonBox.getChildren().addAll(cartButton, removeButton);
        cardContent.getChildren().addAll(imageView, label, spacer, buttonBox);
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
    
    // Static method to add items to wishlist from other classes
    public static void addItemToWishlist(String name, String imageUrl) {
        WishlistManager.addToWishlist(name, imageUrl);
    }
}