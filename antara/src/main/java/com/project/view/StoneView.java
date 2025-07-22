package com.example.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.File;
import java.io.InputStream;

public class StoneView extends Application {

    private ImageView mainImageView;
    private StackPane borderedMainImagePane;
    private final String COLOR_DARK_BROWN = "#5e3a1c";
    private final Font FONT_TITLE = Font.font("Georgia", 26);
    private final Font FONT_SUBTITLE = Font.font("Georgia", 16);
    private final Font FONT_BODY = Font.font("Georgia", 14);
    private VBox reviewSection;


    
    @Override
public void start(Stage primaryStage) {
    VBox scrollableContent = new VBox();
    scrollableContent.getChildren().addAll(createMainContent(), createFooter());

    ScrollPane scrollPane = new ScrollPane(scrollableContent);
    scrollPane.setFitToWidth(true);
    scrollPane.setStyle("-fx-background: white;");
    scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);

    VBox root = new VBox();
    root.setStyle("-fx-background-color: #ffffff;");

    HBox navbar = createNavbar();
    root.getChildren().addAll(navbar, scrollPane);

    Scene scene = new Scene(root, 1290, 650);
    primaryStage.setTitle("Gemstone Product Page");
    primaryStage.setScene(scene);
    primaryStage.show();
}





    private void showAddReviewDialog(VBox reviewsBox) {
    Dialog<Void> dialog = new Dialog<>();
    dialog.setTitle("Submit Your Review");

    // UI
    Label nameLabel = new Label("Your Name:");
    TextField nameField = new TextField();
    nameField.setPromptText("Name");

    Label reviewLabel = new Label("Your Review:");
    TextArea reviewArea = new TextArea();
    reviewArea.setPromptText("Write your review...");
    reviewArea.setWrapText(true);
    reviewArea.setPrefRowCount(4);

    VBox content = new VBox(10, nameLabel, nameField, reviewLabel, reviewArea);
    content.setPadding(new Insets(10));
    dialog.getDialogPane().setContent(content);

    ButtonType submitButtonType = new ButtonType("Submit", ButtonBar.ButtonData.OK_DONE);
    dialog.getDialogPane().getButtonTypes().addAll(submitButtonType, ButtonType.CANCEL);

    dialog.setResultConverter(button -> {
        if (button == submitButtonType) {
            String name = nameField.getText().trim();
            String review = reviewArea.getText().trim();
            if (!name.isEmpty() && !review.isEmpty()) {
                reviewsBox.getChildren().add(createSingleReview(name, review));
            }
        }
        return null;
    });

    dialog.showAndWait();
}



    private HBox createNavbar() {
    HBox navbar = new HBox();
    navbar.setSpacing(30);
    navbar.setAlignment(Pos.CENTER);
    navbar.setStyle("-fx-background-color: #1b0d2d;");
    navbar.setPrefWidth(Double.MAX_VALUE);
    navbar.setPadding(new Insets(20, 40, 40, 40));

    // Logo and Text Group
   ImageView logo = createCircularImage("/Assets/cart.png", 40);

// Create border circle
Circle border = new Circle(20);
border.setFill(Color.TRANSPARENT);
border.setStroke(Color.GOLDENROD);
border.setStrokeWidth(3);

// Group border and logo in a StackPane
StackPane homelogo = new StackPane();
homelogo.getChildren().addAll(border, logo);



Label brandName = new Label("ANTARA");
brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 20));
brandName.setStyle("-fx-text-fill: GOLDENROD; ");
    

    

    HBox logoTextBox = new HBox(10);
    logoTextBox.setAlignment(Pos.CENTER_LEFT);
    logoTextBox.getChildren().addAll(homelogo, brandName);

    // Search box
    HBox searchBox = new HBox();
    searchBox.setAlignment(Pos.CENTER_LEFT);
    searchBox.setSpacing(5);
    searchBox.setStyle("-fx-background-color: white; -fx-padding: 5px; -fx-background-radius: 10px;");

    ImageView searchIcon = new ImageView(new Image("/Assets/cart.png"));
    searchIcon.setFitWidth(20);
    searchIcon.setFitHeight(20);

    TextField searchBar = new TextField();
    searchBar.setPromptText("Search...");
    searchBar.setPrefWidth(400);
    searchBar.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

    searchBox.getChildren().addAll(searchIcon, searchBar);

    // Profile
   ImageView profileImage = createCircularImage("/Assets/cart.png", 40);

Circle whiteBorder = new Circle(20); // same as image radius
whiteBorder.setFill(Color.TRANSPARENT);
whiteBorder.setStroke(Color.GOLDENROD);
whiteBorder.setStrokeWidth(3);

StackPane profile = new StackPane();
profile.getChildren().addAll(whiteBorder, profileImage);

    

    // Spacers
    Region spacerLeft = new Region();
    Region spacerRight = new Region();
    HBox.setHgrow(spacerLeft, Priority.ALWAYS);
    HBox.setHgrow(spacerRight, Priority.ALWAYS);

    navbar.getChildren().addAll(logoTextBox, spacerLeft, searchBox, spacerRight, profile);
    return navbar;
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
            createReviewsSection() // 👈 Add this line
        );

        
        leftPanel.getChildren().add(imageSection);

        VBox rightPanel = createRightPanel();

        HBox mainContent = new HBox(40, leftPanel, rightPanel);
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setPadding(new Insets(30, 20, 20, 20));

        return mainContent;
    }

    private StackPane createMainImagePane() {
        // Load image from resources with width, height, smooth scaling
Image image = new Image(getClass().getResource("/Assets/ruby1.jpg").toExternalForm(), 400, 400, false, true);

// Set the image to the ImageView
mainImageView = new ImageView(image);
mainImageView.setPreserveRatio(false);
mainImageView.setFitWidth(400);
mainImageView.setFitHeight(400);
mainImageView.setSmooth(true);


    StackPane pane = new StackPane(mainImageView);
    pane.setStyle("-fx-border-color: #999; -fx-border-width: 2; -fx-border-radius: 8; -fx-background-radius: 8;");
    pane.setPrefSize(400, 400);      // Sets the fixed size
    pane.setMaxSize(400, 400);
    pane.setMinSize(400, 400);
    return pane;
}


    private HBox createHorizontalGallery() {
        HBox hbox = new HBox(15);
        hbox.setAlignment(Pos.CENTER);
        hbox.setPadding(new Insets(10, 60, 0, 60));
        hbox.setPrefWidth(500);

        String[] paths = {
            "/Assets/ruby2.jpg",
            "/Assets/ruby3.jpg",
            "/Assets/ruby4.jpg",
            "/Assets/ruby5.jpg"
        };

        for (String path : paths) {
            Image thumbImg = new Image(getClass().getResource(path).toExternalForm());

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
            thumbContainer.setOnMouseClicked(e -> {
                Image newImg = new Image("file:" + path);
                mainImageView.setImage(newImg);
                mainImageView.setFitWidth(500);
                mainImageView.setFitHeight(400);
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

        Button addToWishlist = new Button("Add to Wishlist");
        addToWishlist.setFont(FONT_BODY);
        addToWishlist.setPrefSize(200, 40);
        addToWishlist.setStyle("-fx-background-color: #eeeeee; -fx-text-fill: #5e3a1c; -fx-font-weight: bold;");

        HBox box = new HBox(20, addToCart, addToWishlist);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(10, 0, 0, 0));
        return box;
    }

    // (the rest of the code is unchanged)

private VBox createRightPanel() {
    Label title = new Label("15 Ratti Ruby");
    title.setFont(FONT_TITLE);
    title.setTextFill(Color.web("#2b2b2b"));

    Label benefits = new Label("Boosts confidence | Brings fame | Energized | Free Shipping | Certificate Included");
    benefits.setWrapText(true);
    benefits.setFont(FONT_BODY);
    benefits.setTextFill(Color.web("#4d4d4d"));

    Label priceNow = new Label("₹9500");
    priceNow.setFont(Font.font("Georgia", FontWeight.BOLD, 22));
    priceNow.setTextFill(Color.web(COLOR_DARK_BROWN));

    Text priceOriginal = new Text("₹11000");
    priceOriginal.setFont(Font.font("Georgia", FontWeight.NORMAL, 16));
    priceOriginal.setFill(Color.RED); // use Color.GRAY if preferred
    priceOriginal.setStrikethrough(true);



    Label discount = new Label("Save 14%");
    discount.setFont(Font.font("Georgia", FontWeight.BOLD, 14));
    discount.setTextFill(Color.FORESTGREEN);

    HBox priceBox = new HBox(15, priceNow, priceOriginal, discount);

    priceBox.setAlignment(Pos.CENTER_LEFT);


    Text priceNote = new Text("Directly sourced from mines – no middlemen!");
    priceNote.setFont(FONT_BODY);
    priceNote.setFill(Color.web("#2e7d32")); // green shade




    VBox section = new VBox(20);
    section.setPadding(new Insets(20));
    section.setMaxWidth(400);

    section.getChildren().addAll(
        title,
        benefits,
        priceBox,
        priceNote, // 👈 Inserted here
        createTitledOptions("Choose Size:", "5 Ratti", "10 Ratti", "15 Ratti"),
        createTitledOptions("Choose Jewelry Type:", "Ring", "Pendant", "Bracelet"),
        new Label("Quantity:"),
        new HBox(10, new Button("-"), new Label("1"), new Button("+")),
        new Label("Rating:"),
        createStarRating(),
        new Label("Add-ons:"),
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
        Label label = new Label(labelText);
        label.setFont(FONT_BODY);
        label.setTextFill(Color.web("#4d4d4d"));

        HBox box = new HBox(15);
        box.setAlignment(Pos.CENTER_LEFT);
        ToggleGroup group = new ToggleGroup();

        if (labelText.contains("Jewelry")) {
            String[] imagePaths = {
                "Assets/bracelet.jpg",
                "/Assets/ring.jpg",
                "/Assets/pendant.jpg"
            };

            for (int i = 0; i < options.length; i++) {
                Image image = new Image(imagePaths[i], 60, 60, true, true);
                ImageView view = new ImageView(image);
                view.setFitWidth(60);
                view.setFitHeight(60);
                view.setPreserveRatio(true);

                ToggleButton imageButton = new ToggleButton();
                imageButton.setGraphic(view);
                imageButton.setToggleGroup(group);
                imageButton.setPrefSize(70, 70);
                imageButton.setStyle("-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 8; -fx-background-radius: 8;");

                imageButton.setOnMouseEntered(e -> imageButton.setStyle(
                    "-fx-background-color: #fdf5f0; -fx-border-color: #5e3a1c; -fx-border-width: 2; -fx-border-radius: 8; -fx-background-radius: 8;"));
                imageButton.setOnMouseExited(e -> imageButton.setStyle(
                    "-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 8; -fx-background-radius: 8;"));

                box.getChildren().add(imageButton);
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

    private HBox createStarRating() {
        HBox box = new HBox(5);
        for (int i = 0; i < 5; i++) {
            Label star = new Label("★");
            star.setFont(Font.font("Georgia", 16));
            star.setTextFill(Color.GOLD);
            box.getChildren().add(star);
        }
        return box;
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
        return button;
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

    private ImageView createCircularImage(String path, double size) {
        Image image = new Image(path, size, size, false, true);
        ImageView view = new ImageView(image);
        view.setFitWidth(size);
        view.setFitHeight(size);
        view.setClip(new Circle(size / 2, size / 2, size / 2));
        return view;
    }

    private String toHex(Color color) {
        return String.format("#%02x%02x%02x",
            (int) (color.getRed() * 255),
            (int) (color.getGreen() * 255),
            (int) (color.getBlue() * 255));
    }

    private VBox createReviewsSection() {
    Label heading = new Label("Customer Reviews");
    heading.setFont(FONT_SUBTITLE);
    heading.setTextFill(Color.web("#4d4d4d"));
    heading.setPadding(new Insets(0, 0, 0, 150));

    VBox reviewsBox = new VBox(10);
    reviewsBox.setPadding(new Insets(0, 0, 0, 150));

    String[][] reviews = {
        {"Ravi", "The ruby is genuine and beautifully polished."},
        {"Anita", "Packaging was safe and delivery was fast."},
        {"Vikram", "I felt positive effects soon after wearing it."}
    };

    for (String[] review : reviews) {
        reviewsBox.getChildren().add(createSingleReview(review[0], review[1]));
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

private VBox createSingleReview(String name, String content) {
    Label reviewer = new Label(name + " says:");
    reviewer.setFont(Font.font("Georgia", FontWeight.BOLD, 13));
    reviewer.setTextFill(Color.web("#2b2b2b"));

    Label reviewContent = new Label("\"" + content + "\"");
    reviewContent.setWrapText(true);
    reviewContent.setFont(FONT_BODY);
    reviewContent.setTextFill(Color.web("#4d4d4d"));

    VBox reviewItem = new VBox(2, reviewer, reviewContent);
    reviewItem.setStyle("-fx-background-color: #f9f9f9; -fx-padding: 10; -fx-background-radius: 5;");
    reviewItem.setMaxWidth(400);

    return reviewItem;
}



    private VBox createFooter() {
    VBox footer = new VBox(20);
    footer.setPadding(new Insets(30));
    footer.setStyle("-fx-background-color: #1b0d2d;");
    footer.setAlignment(Pos.CENTER);

    HBox content = new HBox(120);
    content.setAlignment(Pos.TOP_CENTER);

    // Column 1: Contact Information
    VBox contactBox = new VBox(10);
    Label title = createLabel("Antara");
    title.setFont(Font.font("Georgia", FontWeight.BOLD, 18));
    // title.setTextFill(Color.WHITE); // Changed from GOLD to WHITE

    Label address1 = new Label("Maharashtra");
    Label address2 = new Label("Pune, Narhe 411041");
    Label phone = new Label("Phone: 9999999999");
    Label email = new Label("Email: Antara@gmail.com");
    for (Label label : new Label[]{address1, address2, phone, email}) {
        label.setFont(Font.font("Georgia", 14));
        label.setTextFill(Color.WHITE);
    }

    contactBox.getChildren().addAll(title, address1, address2, phone, email);

    // Social Media Icons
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
    linksTitle.setFont(Font.font("Georgia", FontWeight.BOLD, 18));
    linksTitle.setTextFill(Color.WHITE); // Changed from GOLD to WHITE

    String[] links = {
            "About us", "Gemstones", "Talk with Astrologer",
            "Kundli Reading", "Astro Learning Hub", "Career Guidance", "Calculators"
    };
    for (String link : links) {
        Label label = new Label(link);
        label.setFont(Font.font("Georgia", 14));
        label.setTextFill(Color.WHITE);
        linksBox.getChildren().add(label);
    }
    linksBox.getChildren().add(0, linksTitle);

    // Column 3: Help & Support
    VBox servicesBox = new VBox(10);
    Label servicesTitle = new Label("Help & Support");
    servicesTitle.setTextFill(Color.WHITE);
    servicesTitle.setFont(Font.font("Georgia", FontWeight.BOLD, 18));
     // Changed from GOLD to WHITE

    String[] services = {
            "Certified Stone", "How to Choose a Stone",
            "Shipping Info", "Customer Support", "Graphic Design"
    };
    for (String service : services) {
        Label label = new Label(service);
        label.setFont(Font.font("Georgia", 14));
        label.setTextFill(Color.WHITE);
        servicesBox.getChildren().add(label);
    }
    servicesBox.getChildren().add(0, servicesTitle);

    content.getChildren().addAll(contactBox, linksBox, servicesBox);

    // Copyright
    Label copyright = new Label("© Copyright Antara. All Rights Reserved");
    copyright.setTextFill(Color.WHITE);
    copyright.setFont(Font.font("Georgia", FontPosture.ITALIC, 12));
    copyright.setPadding(new Insets(20, 0, 0, 0));

    footer.getChildren().addAll(content, copyright);

    return footer;
}




    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setTextFill(Color.WHITE);
        return label;
    }

    private ImageView createSocialIcon(String iconFile) {
        File iconPath = new File("demo/src/main/java/com/example/Assets/" + iconFile);
        Image image = new Image(iconPath.toURI().toString());
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(24);
        imageView.setFitHeight(24);
        return imageView;
    }
}