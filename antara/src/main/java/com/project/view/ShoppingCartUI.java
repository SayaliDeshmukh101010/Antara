package com.project.view;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.project.controller.FirebaseInitilizationAuth;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ShoppingCartUI {

    private Label cartTotalLabel;
    private final int shippingFee = 100;
    private final int tax = 200;
    private final int couponDiscount = 0;
    private int productTotal = 0;
    
    private List<CartItem> cartItems = new ArrayList<>();
    
    private class CartItem {
        String imagePath;
        String type;
        String name;
        int price;
        int quantity;
        String stoneId;
        
        public CartItem(String imagePath, String type, String name, int price, int quantity, String stoneId) {
            this.imagePath = imagePath;
            this.type = type;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
            this.stoneId = stoneId;
        }
    }

    public void addItemToCart(String imagePath, String type, String name, int price, int quantity, String stoneId) {
        cartItems.add(new CartItem(imagePath, type, name, price, quantity, stoneId));
        productTotal = cartItems.stream()
            .mapToInt(item -> item.price * item.quantity)
            .sum();
    }

    public Stage shoppingCartUI(Stage primaryStage1) {
        BorderPane root = new BorderPane();
        VBox topContainer = new VBox();
        topContainer.getChildren().addAll(createNavbar(), createBackIconRow());
        root.setTop(topContainer);

        HBox mainContent = new HBox(20);
        mainContent.setPadding(new Insets(20, 30, 10, 30));

        VBox cartSection = createCartSection();
        VBox sidebar = createSidebar();

        VBox cartWrapper = new VBox(cartSection);
        cartWrapper.setAlignment(Pos.TOP_LEFT);

        VBox sidebarWrapper = new VBox(sidebar);
        sidebarWrapper.setAlignment(Pos.TOP_LEFT);

        mainContent.getChildren().addAll(cartWrapper, sidebarWrapper);
        root.setCenter(mainContent);
        root.setBottom(createFooter()); 

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setPannable(true);

        Scene scene1 = new Scene(scrollPane, 1534, 850);
        primaryStage1.setTitle("Shopping Cart");
        primaryStage1.setScene(scene1);
        primaryStage1.show();
        return primaryStage1;
    }

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #0B0F2A;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 40, 40));

        StackPane homelogo = createCircularFramedImage("assets/images/Homelogo.jpg", 25);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 20));
        brandName.setStyle("-fx-text-fill: GOLDENROD; ");

        HBox logoTextBox = new HBox(10);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);
        logoTextBox.getChildren().addAll(homelogo, brandName);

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

    // 🔥 Hover + Click Animation for Profile
    applyHoverAndClickEffect(profile);

        ImageView heartIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/whiteHeartIcon.png")));
        heartIcon.setFitWidth(30);
        heartIcon.setFitHeight(30);
        StackPane heartStack = new StackPane(heartIcon);
        heartStack.setPadding(new Insets(0, 10, 0, 0));
   
        heartIcon.setOnMouseClicked(e -> {
            System.out.println("wishlist clicked");
            try {
                Stage currentStage = (Stage) heartIcon.getScene().getWindow(); 
                ShopeeFavoritesUI wishlistPage = new ShopeeFavoritesUI();
                wishlistPage.shopeeFavoritesUI(currentStage); 
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        applyHoverAndClickEffect(heartIcon);

        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, spacerRight, heartStack, profile);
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

    private VBox createCartSection() {
        VBox container = new VBox(10);
        container.setPadding(new Insets(20,10,10,20));
        container.setPrefWidth(1000);
        container.setStyle("-fx-background-color: #f8f9fb; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        Label heading = new Label("Shopping Bag");
        heading.setFont(Font.font("Arial",FontWeight.BOLD, 24));
        Label subheading = new Label(cartItems.size() + " item" + (cartItems.size() != 1 ? "s" : "") + " in your bag.");

        Label productLabel = new Label("Product");
        Label nameLabel = new Label("Name");
        Label priceLabel = new Label("Price");
        Label quantityLabel = new Label("Quantity");
        Label totalLabel = new Label("Total Price");

        Font boldFont = Font.font("Arial", FontWeight.BOLD, 14);
        productLabel.setFont(boldFont);
        nameLabel.setFont(boldFont);
        priceLabel.setFont(boldFont);
        quantityLabel.setFont(boldFont);
        totalLabel.setFont(boldFont);
        HBox headerRow = new HBox(110, productLabel, nameLabel, priceLabel, quantityLabel, totalLabel);
        headerRow.setPadding(new Insets(10, 0, 10, 0));

        VBox products = new VBox(10);
        if (cartItems.isEmpty()) {
        Label emptyLabel = new Label("Your cart is empty");
        emptyLabel.setId("emptyCartLabel");
        emptyLabel.setStyle("-fx-font-size: 16; -fx-text-fill: #666;");
        products.getChildren().add(emptyLabel);
            productTotal = 1250 * 2;
        } else {
            for (CartItem item : cartItems) {
                products.getChildren().add(
                    createProductRow(item.imagePath, item.type, item.name, item.price, item.quantity)
                );
            }
        }

        container.getChildren().addAll(heading, subheading, headerRow, products);
        return container;
    }

    private HBox createProductRow(String imagePath, String type, String name, int price, int initialQuantity) {
        ImageView image = new ImageView(new Image(imagePath));
        image.setFitWidth(60);
        image.setFitHeight(80);

        VBox details = new VBox(new Label(type), new Label(name));
        HBox productBox = new HBox(10, image, details);
        productBox.setPrefWidth(400);

        Label priceLabel = new Label("\u20B9" + price);
        priceLabel.setPrefWidth(100);

        Label quantityLabel = new Label(String.valueOf(initialQuantity));
        Label totalLabel = new Label("\u20B9" + (price * initialQuantity));
        totalLabel.setTextFill(Color.BLUE);
        totalLabel.setPadding(new Insets(0, 0, 0, 40));
        totalLabel.setPrefWidth(150);

        Button plusButton = new Button("+");
        Button minusButton = new Button("-");

        plusButton.setOnAction(e -> {
            int newQuantity = Integer.parseInt(quantityLabel.getText()) + 1;
            quantityLabel.setText(String.valueOf(newQuantity));
            updateCartItemQuantity(name, newQuantity);
            totalLabel.setText("\u20B9 " + (price * newQuantity));
            updateCartTotal();
        });

        minusButton.setOnAction(e -> {
            int newQuantity = Integer.parseInt(quantityLabel.getText());
            if (newQuantity > 1) {
                newQuantity--;
                quantityLabel.setText(String.valueOf(newQuantity));
                updateCartItemQuantity(name, newQuantity);
                totalLabel.setText("\u20B9   " + (price * newQuantity));
                totalLabel.setPadding(new Insets(0, 0, 0, 60));
                updateCartTotal();
            }
        });

        HBox quantityBox = new HBox(5, minusButton, quantityLabel, plusButton);
        quantityBox.setAlignment(Pos.CENTER);

        HBox row = new HBox(80);
        row.setPadding(new Insets(10));
        row.setAlignment(Pos.CENTER_LEFT);
        row.getChildren().addAll(image, details, priceLabel, quantityBox, totalLabel);

       Button removeBtn = new Button("Remove");
removeBtn.setStyle("-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;");
removeBtn.setOnAction(e -> {
    int currentProductTotal = Integer.parseInt(quantityLabel.getText()) * price;
    productTotal -= currentProductTotal;
    cartItems.removeIf(item -> item.name.equals(name));
    
    // The correct way to remove both row and button
    Parent parent = row.getParent(); // Gets the VBox (finalBox)
    if (parent != null) {
        Parent grandParent = parent.getParent(); // Gets the HBox wrapper
        if (grandParent != null && grandParent.getParent() != null) {
            ((Pane)grandParent.getParent()).getChildren().remove(grandParent);
        }
    }
    
    updateCartTotal();
});

        

        HBox removeBox = new HBox(removeBtn);
        removeBox.setAlignment(Pos.BOTTOM_RIGHT);
        removeBox.setPrefWidth(1000);
        removeBox.setPadding(new Insets(0, 0, 0, 550));

        VBox finalBox = new VBox(row, removeBox);
        return new HBox(finalBox);
    }

    private void updateCartItemQuantity(String itemName, int newQuantity) {
        for (CartItem item : cartItems) {
            if (item.name.equals(itemName)) {
                item.quantity = newQuantity;
                break;
            }
        }
        productTotal = cartItems.stream()
            .mapToInt(item -> item.price * item.quantity)
            .sum();
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(10);
        sidebar.setPrefWidth(450);
        sidebar.setPadding(new Insets(20, 10, 10, 10));
        sidebar.setStyle("-fx-background-color: #f4f4f6; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        VBox shippingBox = new VBox(10);
        shippingBox.getChildren().addAll(
            new Label("Calculated Shipping"),
            new TextField() {{ setPromptText("Country"); }},
            new TextField() {{ setPromptText("City/State"); }},
            new TextField() {{ setPromptText("ZIP Code"); }},
            new Button("Update") {{ setStyle("-fx-background-color: black; -fx-text-fill: white;"); }}
        );

        VBox couponBox = new VBox(10);
        couponBox.getChildren().addAll(
            new Label("Coupon Code"),
            new Label("Enter coupon code here."),
            new TextField() {{ setPromptText("Coupon Code"); }},
            new Button("Apply")
        );

        VBox cartTotalBox = new VBox(10);
        cartTotalBox.setPadding(new Insets(10));
        cartTotalBox.setStyle("-fx-background-color: #0B0F2A; -fx-background-radius: 8;");

        Label cartTotalTitle = new Label("Cart Estimate");
        cartTotalTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        cartTotalTitle.setStyle("-fx-text-fill: white;");

        Label shippingLabel = new Label("Shipping Fee: ₹ " + shippingFee);
        shippingLabel.setStyle("-fx-text-fill: white;");

        Label taxLabel = new Label("Taxes: ₹ " + tax);
        taxLabel.setStyle("-fx-text-fill: white;");

        Label couponLabel = new Label("Coupon Discount: -₹ " + couponDiscount);
        couponLabel.setStyle("-fx-text-fill: white;");

        cartTotalLabel = new Label();
        cartTotalLabel.setStyle("-fx-text-fill: white;");

        Button applyButton = new Button("Buy Now");
        applyButton.setStyle("-fx-background-color: white; -fx-text-fill: black;");

        applyButton.setOnAction(e -> {
            Stage currentStage = (Stage) applyButton.getScene().getWindow();
            payment Payment = new payment();
            Payment.paymentGateway(currentStage);

            String customerEmail = FirebaseInitilizationAuth.getCurrentUserEmail();
            String customerName = FirebaseInitilizationAuth.getCurrentUserName();
            String currentDate = java.time.LocalDate.now().toString();
            String timestamp = String.valueOf(System.currentTimeMillis());
            
            String orderId = "ORD-" + System.currentTimeMillis();
            String orderName = "Order from " + customerName;
            
            FirebaseInitilizationAuth firebaseinit = new FirebaseInitilizationAuth();
            
            // Fetch customer address
            firebaseinit.getCustomerAddress(customerEmail).thenAccept(addressData -> {
                List<Map<String, String>> stoneDetails = new ArrayList<>();

                for (CartItem item : cartItems) {
                    Map<String, Object> orderData = new HashMap<>();
                    orderData.put("OrderId", orderId);
                    orderData.put("OrderName", orderName);
                    orderData.put("StoneId", item.stoneId);
                    orderData.put("StoneName", item.name);
                    orderData.put("Price", item.price);
                    orderData.put("Quantity", item.quantity);
                    orderData.put("CustomerName", customerName);
                    orderData.put("CustomerEmail", customerEmail);
                    orderData.put("Date", currentDate);
                    orderData.put("Status", "Pending");
                    
                    // Add address information if available
                    if (addressData != null) {
                        orderData.put("Address", addressData.get("address"));
                        orderData.put("City", addressData.get("city"));
                        orderData.put("State", addressData.get("state"));
                        orderData.put("ZipCode", addressData.get("zipCode"));
                        orderData.put("Country", addressData.get("country"));
                    }

                    Map<String, String> stoneInfo = new HashMap<>();
                    stoneInfo.put("id", item.stoneId);
                    stoneInfo.put("name", item.name);
                    stoneDetails.add(stoneInfo);

                    firebaseinit.addUserToFirebase("Customer_Orders", 
                        customerEmail + "_" + timestamp + "_" + item.stoneId, 
                        orderData);
                }

                Map<String, Object> notificationData = new HashMap<>();
                notificationData.put("OrderId", orderId);
                notificationData.put("OrderName", orderName);
                notificationData.put("CustomerName", customerName);
                notificationData.put("CustomerEmail", customerEmail);
                notificationData.put("Stones", stoneDetails);
                notificationData.put("Date", currentDate);
                notificationData.put("OrderCount", cartItems.size());
                notificationData.put("TotalAmount", productTotal + shippingFee + tax - couponDiscount);
                notificationData.put("Status", "New Order");
                notificationData.put("Read", false);
                
                // Add address to notification if needed
                if (addressData != null) {
                    notificationData.put("ShippingAddress", addressData);
                }
                
                firebaseinit.addUserToFirebase("Customer_Notify_Admin", 
                    orderId,
                    notificationData);
                
                System.out.println("Order data added successfully with ID: " + orderId);
            }).exceptionally(ex -> {
                System.err.println("Failed to fetch customer address: " + ex.getMessage());
                return null;
            });
        });

        cartTotalBox.getChildren().addAll(
            cartTotalTitle, shippingLabel, taxLabel, couponLabel,
            new Separator(), cartTotalLabel, applyButton
        );

        updateCartTotal();
        sidebar.getChildren().addAll(shippingBox, couponBox, cartTotalBox);
        return sidebar;
    }

    private void updateCartTotal() {
        int cartTotal = productTotal + shippingFee + tax - couponDiscount;
        cartTotalLabel.setText("Cart Total: ₹ " + cartTotal);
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
        title.setTextFill(Color.GOLD);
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
                createLabel("Calculators")
        );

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
}