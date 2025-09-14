package com.project.view;

import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;
import javafx.scene.Node;
import javafx.scene.Scene;

import java.io.InputStream;
import java.util.List;
import com.project.model.Gemstone;

public class StoneView {
    private Gemstone product;
    private ImageView mainImageView;
    private StackPane borderedMainImagePane;
    private final String COLOR_DARK_BROWN = "#5e3a1c";
    private final Font FONT_TITLE = Font.font("Georgia", 26);
    private final Font FONT_SUBTITLE = Font.font("Georgia", 16);
    private final Font FONT_BODY = Font.font("Georgia", 14);

    public StoneView(Gemstone product) {
        this.product = product;
    }

    public ScrollPane getView() {
        VBox mainContent = new VBox();
        mainContent.getChildren().addAll(createNavbar(), createBackIconRow(), createMainContent(), createFooter());
        
        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background: white; -fx-background-color: white;");
        
        return scrollPane;
    }

    public static void displayGemstone(Gemstone gem) {
        Stage stage = new Stage(StageStyle.UNDECORATED);
        StoneView stoneView = new StoneView(gem);

        ScrollPane view = stoneView.getView();
        Scene scene = new Scene(view, 1534,850);
        stage.setScene(scene);
        stage.setTitle(gem.getTitle());

        // Add drag-to-move functionality
        double[] offset = new double[2];
        view.setOnMousePressed(e -> {
            offset[0] = e.getSceneX();
            offset[1] = e.getSceneY();
        });
        view.setOnMouseDragged(e -> {
            stage.setX(e.getScreenX() - offset[0]);
            stage.setY(e.getScreenY() - offset[1]);
        });

        stage.show();
    }

    private HBox createBackIconRow() {
        ImageView backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/left-arrow.png")));
        backIcon.setFitWidth(30);
        backIcon.setFitHeight(30);
        backIcon.setCursor(javafx.scene.Cursor.HAND);
        backIcon.setOnMouseClicked(e -> {
            try {
                Stage currentStage = (Stage) backIcon.getScene().getWindow();
                currentStage.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox box = new HBox(backIcon);
        box.setAlignment(Pos.TOP_LEFT);
        box.setPadding(new Insets(0, 0, 0, 20));
        return box;
    }

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #1b0d2d;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 40, 40));

        StackPane homelogo = createCircularFramedImage("/assets/images/Homelogo.jpg", 25);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 20));
        brandName.setStyle("-fx-text-fill: GOLDENROD; ");
        
        HBox logoTextBox = new HBox(10);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);
        logoTextBox.getChildren().addAll(homelogo, brandName);

        StackPane profile = createCircularFramedImage("/assets/images/profileIcon.png", 25);

        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, spacerRight, profile);
        return navbar;

        
    }

    private StackPane createCircularFramedImage(String path, double radius) {
        Image image;
        try {
            InputStream imageStream = getClass().getResourceAsStream(path);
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

    private HBox createMainContent() {
        VBox leftPanel = new VBox();
        leftPanel.setAlignment(Pos.TOP_CENTER);
        leftPanel.setPrefWidth(500);

        borderedMainImagePane = createMainImagePane();
        HBox gallery = createHorizontalGallery();
        HBox actionButtons = createActionButtons();

        VBox imageSection = new VBox(20);
        imageSection.setAlignment(Pos.TOP_CENTER);
        imageSection.setPadding(new Insets(50, 0, 20, -200));
        imageSection.getChildren().addAll(
            borderedMainImagePane,
            gallery,
            actionButtons,
            createReviewsSection()
        );
        
        leftPanel.getChildren().add(imageSection);

        VBox rightPanel = createRightPanel();

        HBox mainContent = new HBox(40, leftPanel, rightPanel);
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setPadding(new Insets(30, 20, 20, 20));

        return mainContent;
    }

    private StackPane createMainImagePane() {
        Image image;
        try {
            InputStream imageStream = getClass().getResourceAsStream(product.getMainImagePath());
            if (imageStream == null) {
                System.err.println("⚠️ Image not found: " + product.getMainImagePath());
                imageStream = getClass().getResourceAsStream("/assets/default.jpg");
                if (imageStream == null) {
                    image = new Image("https://via.placeholder.com/400");
                } else {
                    image = new Image(imageStream, 400, 400, false, true);
                }
            } else {
                image = new Image(imageStream, 400, 400, false, true);
            }
        } catch (Exception e) {
            System.err.println("Error loading image: " + product.getMainImagePath());
            image = new Image("https://via.placeholder.com/400");
        }

        mainImageView = new ImageView(image);
        mainImageView.setPreserveRatio(false);
        mainImageView.setFitWidth(400);
        mainImageView.setFitHeight(400);
        mainImageView.setSmooth(true);

        StackPane pane = new StackPane(mainImageView);
        pane.setStyle("-fx-border-color: #999; -fx-border-width: 2; -fx-border-radius: 8; -fx-background-radius: 8;");
        pane.setPrefSize(400, 400);
        pane.setMaxSize(400, 400);
        pane.setMinSize(400, 400);
        return pane;
    }

    private HBox createHorizontalGallery() {
        HBox hbox = new HBox(15);
        hbox.setAlignment(Pos.CENTER);
        hbox.setPadding(new Insets(10, 60, 0, 60));
        hbox.setPrefWidth(500);

        List<String> imagePaths = product.getImagePaths();
        
        // Make sure we have at least 4 images (use first image as fallback)
        for (int i = 0; i < 4; i++) {
            String path;
            if (i < imagePaths.size()) {
                path = imagePaths.get(i);
            } else {
                // If not enough images, use the first image as fallback
                path = imagePaths.get(0);
            }

            Image thumbImg;
            try {
                InputStream imageStream = getClass().getResourceAsStream(path);
                if (imageStream == null) {
                    thumbImg = new Image("https://via.placeholder.com/100");
                } else {
                    thumbImg = new Image(imageStream);
                }
            } catch (Exception e) {
                thumbImg = new Image("https://via.placeholder.com/100");
            }

            ImageView thumbView = new ImageView(thumbImg);
            thumbView.setFitWidth(100);
            thumbView.setFitHeight(100);
            thumbView.setPreserveRatio(false);
            thumbView.setSmooth(true);

            StackPane thumbContainer = new StackPane(thumbView);
            thumbContainer.setPrefSize(100, 100);
            thumbContainer.setAlignment(Pos.CENTER);
            thumbContainer.setStyle("-fx-border-color: #999; -fx-border-width: 2; -fx-border-radius: 8;");

            thumbContainer.setOnMouseEntered(e -> thumbContainer.setStyle("-fx-border-color: #5e3a1c; -fx-border-width: 2.5;"));
            thumbContainer.setOnMouseExited(e -> thumbContainer.setStyle("-fx-border-color: #999; -fx-border-width: 2;"));
            thumbContainer.setCursor(javafx.scene.Cursor.HAND);
            
            // Set click handler to change main image
            final String imagePath = path;
            thumbContainer.setOnMouseClicked(e -> {
                try {
                    InputStream imageStream = getClass().getResourceAsStream(imagePath);
                    if (imageStream != null) {
                        Image newImg = new Image(imageStream);
                        mainImageView.setImage(newImg);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });

            hbox.getChildren().add(thumbContainer);
        }

        return hbox;
    }

    private HBox createActionButtons() {
        Button addToCart = new Button("Add to Cart");
        addToCart.setFont(FONT_BODY);
        addToCart.setPrefSize(200, 40);
        addToCart.setStyle("-fx-background-color: #5e3a1c; -fx-text-fill: white; -fx-font-weight: bold;");
        
        // Add click handler for Add to Cart button
        addToCart.setOnAction(e -> {
            try {
                Stage currentStage = (Stage) addToCart.getScene().getWindow();
                ShoppingCartUI cartPage = new ShoppingCartUI();
                
                // Pass the current gemstone details to the shopping cart
               cartPage.addItemToCart(
    product.getImagePaths().get(0), // image path
    "Gemstone",                     // type
    product.getTitle(),             // name
    Integer.parseInt(product.getPrice().replaceAll("[^0-9]", "")), // price
    1,                              // quantity
    product.getStoneId()                  // stoneId - assuming your product has getId() method
);
                
                cartPage.shoppingCartUI(currentStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button addToWishlist = new Button("Add to Wishlist");
        addToWishlist.setFont(FONT_BODY);
        addToWishlist.setPrefSize(200, 40);
        addToWishlist.setStyle("-fx-background-color: #eeeeee; -fx-text-fill: #5e3a1c; -fx-font-weight: bold;");

        // Add click handler to add item to wishlist
        // In the createActionButtons() method, modify the wishlist button action:
addToWishlist.setOnAction(e -> {
    try {
        // Get the stone details
        String stoneName = product.getTitle();
        String stoneImageUrl = product.getImagePaths().get(0);
        String stonePrice = product.getPrice();
        String stoneId = product.getStoneId();
        
        // Add to wishlist using ShopeeFavoritesUI
        ShopeeFavoritesUI.addItemToWishlist(product);
        
        // Visual feedback
        addToWishlist.setText("✓ Added");
        addToWishlist.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        
        // Reset button after 2 seconds
        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(event -> {
            addToWishlist.setText("Add to Wishlist");
            addToWishlist.setStyle("-fx-background-color: #eeeeee; -fx-text-fill: #5e3a1c;");
        });
        pause.play();
        
    } catch (Exception ex) {
        System.err.println("Error adding to wishlist: " + ex.getMessage());
        addToWishlist.setText("Error!");
        new PauseTransition(Duration.seconds(1)).play();
    }
});
        HBox box = new HBox(20, addToCart, addToWishlist);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(10, 0, 0, 0));
        return box;
    }
    
    private VBox createRightPanel() {
        Label title = new Label(product.getTitle());
        title.setFont(FONT_TITLE);
        title.setTextFill(Color.web("#2b2b2b"));

        Label benefits = new Label(product.getDescription());
        benefits.setWrapText(true);
        benefits.setFont(FONT_BODY);
        benefits.setTextFill(Color.web("#4d4d4d"));
        
        // Calculate discount price
        int originalPrice = Integer.parseInt(product.getPrice().replaceAll("[^0-9]", "")) + 1500;
        int discountPercent = (int)((originalPrice - Integer.parseInt(product.getPrice().replaceAll("[^0-9]", ""))) * 100.0 / originalPrice);
        
        Label priceNow = new Label(product.getPrice());
        priceNow.setFont(Font.font("Georgia", FontWeight.BOLD, 22));
        priceNow.setTextFill(Color.web(COLOR_DARK_BROWN));

        Text priceOriginal = new Text("₹" + originalPrice);
        priceOriginal.setFont(Font.font("Georgia", FontWeight.NORMAL, 16));
        priceOriginal.setFill(Color.RED);
        priceOriginal.setStrikethrough(true);

        Label discount = new Label("Save " + discountPercent + "%");
        discount.setFont(Font.font("Georgia", FontWeight.BOLD, 14));
        discount.setTextFill(Color.FORESTGREEN);

        HBox priceBox = new HBox(15, priceNow, priceOriginal, discount);
        priceBox.setAlignment(Pos.CENTER_LEFT);

        Text priceNote = new Text("Directly sourced from mines – no middlemen!");
        priceNote.setFont(FONT_BODY);
        priceNote.setFill(Color.web("#2e7d32"));

        VBox section = new VBox(20);
        section.setPadding(new Insets(20));
        section.setMaxWidth(400);

        section.getChildren().addAll(
            title,
            benefits,
            priceBox,
            priceNote,
            createTitledOptions("Choose Size:", "5 Ratti", "10 Ratti", "15 Ratti"),
            createTitledOptions("Choose Jewelry Type:", "Ring", "Pendant", "Bracelet"),
            createBoldLabel("Quantity:"),
            createQuantityControl(),
            createBoldLabel("Add-ons:"),
            new FlowPane(15, 15,
                createAddon("Bronze Ring", 400),
                createAddon("Panchdhatu Ring", 400),
                createAddon("Silver Pendant", 900),
                createAddon("Silver Ring", 900)
            ),
            new Label("🚚 Free Delivery | In Stock"),
            createButton("Book Now", 200, COLOR_DARK_BROWN, Color.WHITE)
        );

        return section;
    }

    private VBox createTitledOptions(String labelText, String... options) {
        Label label = createBoldLabel(labelText);
        
        HBox box = new HBox(15);
        box.setAlignment(Pos.CENTER_LEFT);
        ToggleGroup group = new ToggleGroup();

        if (labelText.contains("Jewelry")) {
            String[] imagePaths = {
                "/assets/bracelet.jpg",
                "/assets/pendant.jpg",
                "/assets/ring.jpg"
            };

            for (int i = 0; i < options.length; i++) {
                Image image;
                try {
                    image = new Image(getClass().getResourceAsStream(imagePaths[i]), 60, 60, true, true);
                } catch (Exception e) {
                    image = new Image("https://via.placeholder.com/60");
                }
                
                ImageView view = new ImageView(image);
                view.setPreserveRatio(true);
                view.setFitWidth(60);
                view.setFitHeight(60);
                
                StackPane imageContainer = new StackPane(view);
                imageContainer.setAlignment(Pos.CENTER);
                imageContainer.setPadding(new Insets(5));
                
                ToggleButton imageButton = new ToggleButton();
                imageButton.setGraphic(imageContainer);
                imageButton.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
                imageButton.setToggleGroup(group);
                imageButton.setPrefSize(70, 70);
                imageButton.setMinSize(70, 70);
                imageButton.setMaxSize(70, 70);
                imageButton.setStyle("-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 8; -fx-background-radius: 8;");

                imageButton.setOnMouseEntered(e -> imageButton.setStyle(
                    "-fx-background-color: #fdf5f0; -fx-border-color: #5e3a1c; -fx-border-width: 2; -fx-border-radius: 8; -fx-background-radius: 8;"));
                imageButton.setOnMouseExited(e -> imageButton.setStyle(
                    "-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 8; -fx-background-radius: 8;"));

                Label typeLabel = new Label(options[i]);
                typeLabel.setFont(FONT_BODY);
                typeLabel.setTextFill(Color.web("#4d4d4d"));
                typeLabel.setAlignment(Pos.CENTER);
                typeLabel.setMaxWidth(70);
                typeLabel.setPrefWidth(70);
                
                VBox buttonWithLabel = new VBox(5, imageButton, typeLabel);
                buttonWithLabel.setAlignment(Pos.CENTER);

                box.getChildren().add(buttonWithLabel);
            }
        } else {
            for (String opt : options) {
                ToggleButton btn = new ToggleButton(opt);
                btn.setFont(FONT_BODY);
                btn.setToggleGroup(group);
                applyHoverStyle(btn);
                box.getChildren().add(btn);
            }
        }

        return new VBox(5, label, box);
    }

    private HBox createQuantityControl() {
        Button minusBtn = new Button("-");
        minusBtn.setFont(FONT_BODY);
        minusBtn.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #ccc;");
        minusBtn.setPrefSize(30, 30);
        
        Label quantityLabel = new Label("1");
        quantityLabel.setFont(FONT_BODY);
        quantityLabel.setAlignment(Pos.CENTER);
        quantityLabel.setPrefSize(30, 30);
        quantityLabel.setStyle("-fx-border-color: #ccc; -fx-border-width: 1;");
        
        Button plusBtn = new Button("+");
        plusBtn.setFont(FONT_BODY);
        plusBtn.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #ccc;");
        plusBtn.setPrefSize(30, 30);
        
        minusBtn.setOnAction(e -> {
            int current = Integer.parseInt(quantityLabel.getText());
            if (current > 1) {
                quantityLabel.setText(String.valueOf(current - 1));
            }
        });
        
        plusBtn.setOnAction(e -> {
            int current = Integer.parseInt(quantityLabel.getText());
            quantityLabel.setText(String.valueOf(current + 1));
        });
        
        minusBtn.setOnMouseEntered(e -> minusBtn.setStyle("-fx-background-color: #ddd; -fx-border-color: #999;"));
        minusBtn.setOnMouseExited(e -> minusBtn.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #ccc;"));
        
        plusBtn.setOnMouseEntered(e -> plusBtn.setStyle("-fx-background-color: #ddd; -fx-border-color: #999;"));
        plusBtn.setOnMouseExited(e -> plusBtn.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #ccc;"));
        
        return new HBox(5, minusBtn, quantityLabel, plusBtn);
    }

    private Label createBoldLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Georgia", FontWeight.BOLD, 14));
        label.setTextFill(Color.web("#4d4d4d"));
        return label;
    }

    private VBox createAddon(String name, int price) {
        Label label = new Label(name + " ₹" + price);
        label.setFont(FONT_BODY);
        label.setStyle("-fx-border-color: #999; -fx-border-radius: 8; -fx-padding: 5;");
        VBox box = new VBox(label);
        box.setAlignment(Pos.CENTER);
        return box;
    }

    private Button createButton(String text, int width, String bgColor, Color textColor) {
        Button button = new Button(text);
        button.setFont(FONT_BODY);
        button.setPrefSize(width, 40);
        button.setStyle("-fx-background-color: " + bgColor + "; -fx-text-fill: " + toHex(textColor) + ";");
        
        // Add hover effect
        button.setOnMouseEntered(e -> button.setStyle(
            "-fx-background-color: derive(" + bgColor + ", -20%); -fx-text-fill: " + toHex(textColor) + ";"
        ));
        button.setOnMouseExited(e -> button.setStyle(
            "-fx-background-color: " + bgColor + "; -fx-text-fill: " + toHex(textColor) + ";"
        ));
        
        // Add action for "Book Now" button
        if (text.equals("Book Now")) {
            button.setOnAction(e -> showOrderConfirmation());
        }
        
        return button;
    }

   private void showOrderConfirmation() {
    Stage popup = new Stage();
    popup.initModality(Modality.APPLICATION_MODAL);
    popup.initStyle(StageStyle.TRANSPARENT); // Transparent background to detect outside clicks

    // Background overlay
    StackPane root = new StackPane();
    root.setStyle("-fx-background-color: rgba(0, 0, 0, 0.3);"); // dim background

    VBox contentBox = new VBox(20);
    contentBox.setAlignment(Pos.CENTER);
    contentBox.setPadding(new Insets(30));
    contentBox.setStyle(
        "-fx-background-color: #f9f9f9;" +
        "-fx-border-color: #5D4037;" +
        "-fx-border-width: 2;" +
        "-fx-border-radius: 10;" +
        "-fx-background-radius: 10;"
    );

    Label icon = new Label("✓");
    icon.setFont(Font.font("Arial", FontWeight.BOLD, 48));
    icon.setTextFill(Color.web("#4CAF50"));

    Label header = new Label("Order Booked Successfully!");
    header.setFont(Font.font("Georgia", FontWeight.BOLD, 20));
    header.setTextFill(Color.web("#5D4037")); // dark brown

    Label message = new Label("Your gemstone order has been confirmed.\nWe'll contact you shortly for further details.");
    message.setFont(Font.font("Arial", 14));
    message.setTextFill(Color.web("#333333"));
    message.setAlignment(Pos.CENTER);
    message.setWrapText(true);

    Button okBtn = new Button("OK");
    okBtn.setPrefWidth(100);
    okBtn.setStyle("-fx-background-color: #E0F7FA; -fx-border-color: #4CAF50;");
    okBtn.setOnAction(e -> popup.close());

    contentBox.getChildren().addAll(icon, header, message, okBtn);
    root.getChildren().add(contentBox);

    // Close popup when clicking outside content box
    root.setOnMouseClicked(e -> {
        if (!contentBox.contains(e.getX() - contentBox.getLayoutX(), e.getY() - contentBox.getLayoutY())) {
            popup.close();
        }
    });

    Scene scene = new Scene(root, 420, 300);
    scene.setFill(Color.TRANSPARENT); // Ensure transparency works
    popup.setScene(scene);
    popup.showAndWait();
}


    private void applyHoverStyle(ToggleButton btn) {
        btn.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #ccc;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #ddd; -fx-border-color: #999;"));
        btn.setOnMouseExited(e -> {
            if (!btn.isSelected()) {
                btn.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #ccc;");
            }
        });
        btn.setOnAction(e -> {
            for (Toggle t : btn.getToggleGroup().getToggles()) {
                if (t instanceof ToggleButton) {
                    ((ToggleButton) t).setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #ccc;");
                }
            }
            btn.setStyle("-fx-background-color: #bbb; -fx-border-color: #888;");
        });
    }

    private String toHex(Color color) {
        return String.format("#%02x%02x%02x",
            (int) (color.getRed() * 255),
            (int) (color.getGreen() * 255),
            (int) (color.getBlue() * 255));
    }

    private VBox createReviewsSection() {
        Label heading = new Label("Customer Reviews");
        heading.setFont(Font.font("Georgia", FontWeight.BOLD, 16));
        heading.setTextFill(Color.web("#4d4d4d"));
        heading.setPadding(new Insets(0, 0, 0, 150));

        VBox reviewsBox = new VBox(10);
        reviewsBox.setPadding(new Insets(0, 0, 0, 150));

        String[][] reviews = {
            {"Ravi", "The gemstone is genuine and beautifully polished.", "5"},
            {"Anita", "Packaging was safe and delivery was fast.", "4"},
            {"Vikram", "I felt positive effects soon after wearing it.", "3"}
        };

        for (String[] review : reviews) {
            reviewsBox.getChildren().add(createSingleReview(
                review[0], 
                review[1], 
                Integer.parseInt(review[2])
            )
            );
        }

        Button addReviewButton = new Button("➕ Add Your Review");
        addReviewButton.setStyle("-fx-background-color: #5e3a1c; -fx-text-fill: white; -fx-font-weight: bold;");
        addReviewButton.setFont(FONT_BODY);
        addReviewButton.setOnAction(e -> showAddReviewDialog(reviewsBox));
        addReviewButton.setPrefHeight(50);
        addReviewButton.setPrefWidth(200);
        
        HBox reviewBtnBox = new HBox(addReviewButton);
        reviewBtnBox.setAlignment(Pos.CENTER);
        reviewBtnBox.setPadding(new Insets(20, 0, 20, 0));

        VBox container = new VBox(10, heading, reviewsBox, reviewBtnBox);
        container.setPadding(new Insets(0, 0, 0, 10));
        return container;
    }

    private void showAddReviewDialog(VBox reviewsBox) {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Submit Your Review");

        HBox starRatingBox = createInteractiveStarRating();
        Label ratingLabel = new Label("Your Rating:");
        ratingLabel.setFont(FONT_BODY);

        Label nameLabel = new Label("Your Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Name");

        Label reviewLabel = new Label("Your Review:");
        TextArea reviewArea = new TextArea();
        reviewArea.setPromptText("Write your review...");
        reviewArea.setWrapText(true);
        reviewArea.setPrefRowCount(4);

        VBox content = new VBox(10, 
            nameLabel, nameField, 
            ratingLabel, starRatingBox,
            reviewLabel, reviewArea
        );
        content.setPadding(new Insets(10));
        dialog.getDialogPane().setContent(content);

        ButtonType submitButtonType = new ButtonType("Submit", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(submitButtonType, ButtonType.CANCEL);

        dialog.setResultConverter(button -> {
            if (button == submitButtonType) {
                String name = nameField.getText().trim();
                String review = reviewArea.getText().trim();
                int rating = getCurrentRating(starRatingBox);
                if (!name.isEmpty() && !review.isEmpty()) {
                    reviewsBox.getChildren().add(createSingleReview(name, review, rating));
                }
            }
            return null;
        });

        dialog.showAndWait();
    }

    private HBox createInteractiveStarRating() {
        HBox box = new HBox(5);
        box.setAlignment(Pos.CENTER_LEFT);
        
        for (int i = 1; i <= 5; i++) {
            Label star = new Label("★");
            star.setFont(Font.font("Georgia", 24));
            star.setTextFill(Color.LIGHTGRAY);
            star.setUserData(i);
            star.setCursor(javafx.scene.Cursor.HAND);
            
            star.setOnMouseClicked(e -> {
                int selectedRating = (int) star.getUserData();
                for (Node node : box.getChildren()) {
                    Label s = (Label) node;
                    int starValue = (int) s.getUserData();
                    s.setTextFill(starValue <= selectedRating ? Color.GOLD : Color.LIGHTGRAY);
                }
            });
            
            star.setOnMouseEntered(e -> {
                int hoverRating = (int) star.getUserData();
                for (Node node : box.getChildren()) {
                    Label s = (Label) node;
                    int starValue = (int) s.getUserData();
                    s.setTextFill(starValue <= hoverRating ? Color.GOLDENROD : Color.LIGHTGRAY);
                }
            });
            
            star.setOnMouseExited(e -> {
                int currentRating = getCurrentRating(box);
                for (Node node : box.getChildren()) {
                    Label s = (Label) node;
                    int starValue = (int) s.getUserData();
                    s.setTextFill(starValue <= currentRating ? Color.GOLD : Color.LIGHTGRAY);
                }
            });
            
            box.getChildren().add(star);
        }
        
        return box;
    }

    private int getCurrentRating(HBox starRatingBox) {
        for (int i = starRatingBox.getChildren().size() - 1; i >= 0; i--) {
            Label star = (Label) starRatingBox.getChildren().get(i);
            if (star.getTextFill().equals(Color.GOLD)) {
                return (int) star.getUserData();
            }
        }
        return 0;
    }

    private VBox createSingleReview(String name, String content, int rating) {
        Label reviewer = new Label(name + " says:");
        reviewer.setFont(Font.font("Georgia", FontWeight.BOLD, 13));
        reviewer.setTextFill(Color.web("#2b2b2b"));

        HBox ratingDisplay = new HBox(2);
        for (int i = 1; i <= 5; i++) {
            Label star = new Label(i <= rating ? "★" : "☆");
            star.setFont(Font.font("Georgia", 14));
            star.setTextFill(i <= rating ? Color.GOLD : Color.LIGHTGRAY);
            ratingDisplay.getChildren().add(star);
        }

        Label reviewContent = new Label("\"" + content + "\"");
        reviewContent.setWrapText(true);
        reviewContent.setFont(FONT_BODY);
        reviewContent.setTextFill(Color.web("#4d4d4d"));

        VBox reviewItem = new VBox(2, reviewer, ratingDisplay, reviewContent);
        reviewItem.setStyle("-fx-background-color: #f9f9f9; -fx-padding: 10; -fx-background-radius: 5;");
        reviewItem.setMaxWidth(400);

        return reviewItem;
    }

    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30));
        footer.setStyle("-fx-background-color: #0B0F2A;");
        footer.setAlignment(Pos.CENTER);

        HBox content = new HBox(120);
        content.setAlignment(Pos.TOP_CENTER);

        // Column 1: Contact
        VBox contactBox = new VBox(10);
        Label title = new Label("ANTARA");
        title.setStyle("-fx-text-fill: linear-gradient(to bottom, #FFD700, #DAA520); -fx-font-size: 18px; -fx-font-weight: bold;");
        contactBox.getChildren().addAll(
                title,
                createFooterLabel("Maharashtra"),
                createFooterLabel("Pune, Narhe 411041"),
                createFooterLabel("Phone: 9999999999"),
                createFooterLabel("Email: Antara@gmail.com")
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
        Label linksTitle = new Label("USEFUL LINKS");
        linksTitle.setStyle("-fx-text-fill: linear-gradient(to bottom, #FFD700, #DAA520); -fx-font-size: 18px; -fx-font-weight: bold;");
        linksBox.getChildren().addAll(
                linksTitle,
                createFooterLabel("About us"),
                createFooterLabel("Gemstones"),
                createFooterLabel("Talk with Astrologer"),
                createFooterLabel("Kundli Reading"),
                createFooterLabel("Astro learning hub"),
                createFooterLabel("Career Guidance"),
                createFooterLabel("Calculators")
        );

        // Column 3: Services
        VBox servicesBox = new VBox(10);
        Label servicesTitle = new Label("HELP & SUPPORT");
        servicesTitle.setStyle("-fx-text-fill: linear-gradient(to bottom, #FFD700, #DAA520); -fx-font-size: 18px; -fx-font-weight: bold;");
        servicesBox.getChildren().addAll(
                servicesTitle,
                createFooterLabel("Certified Stone"),
                createFooterLabel("How to choose a Stone"),
                createFooterLabel("Shipping Info"),
                createFooterLabel("Customer Support"),
                createFooterLabel("Graphic Design")
        );

        content.getChildren().addAll(contactBox, linksBox, servicesBox);
        
        Label copyrightLabel = new Label("© Copyright Antara. All Rights Reserved");
        copyrightLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        copyrightLabel.setPadding(new Insets(20));

        footer.getChildren().addAll(content, copyrightLabel);
        return footer;
    }

    private Label createFooterLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        return label;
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
}