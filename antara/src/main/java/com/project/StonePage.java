package com.project;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.File;
import java.io.InputStream;

public class StonePage extends Application {

    @Override
    public void start(Stage primaryStage) {
        VBox root = new VBox();
        root.setSpacing(20);
        root.setStyle("-fx-background-color: #ffffff;");

        // Navbar
        HBox navbar = createNavbar();

        // Section Title
        HBox sectionTitle = createSectionTitle();

        // Gemstone Cards
        HBox cards = createGemstoneCards();

        // Product Cards in 7 rows, 4 columns
        GridPane productCards = createProductGrid();

        

        // Add all children
        root.getChildren().addAll(navbar, createBackIconRow(),sectionTitle, cards, productCards,createFooter());

        // Wrap root in scroll pane (whole page scrollable)
        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: #ffffff;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        Scene scene = new Scene(scrollPane, 1290, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Gemstone Store");
        primaryStage.show();
    }


    private HBox createNavbar() {
    HBox navbar = new HBox();
    navbar.setSpacing(30);
    navbar.setAlignment(Pos.CENTER);
    navbar.setPadding(new Insets(20, 40, 20, 40));
    navbar.setStyle("-fx-background-color: #0B0F2A;");

    ImageView logo = createCircularImage("assets/images/AntaraImg.png", 50);

    HBox searchBox = new HBox();
    searchBox.setAlignment(Pos.CENTER);
    searchBox.setSpacing(5);
    searchBox.setStyle("-fx-background-color: white; -fx-padding: 5px; -fx-background-radius: 10px;");

    ImageView searchIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/54/54481.png"));
    searchIcon.setFitWidth(20);
    searchIcon.setFitHeight(20);
    
    TextField searchBar = new TextField();
    searchBar.setPromptText("Search...");
    searchBar.setPrefWidth(450);
    searchBar.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-padding-right:10px");

    searchBox.getChildren().addAll(searchIcon, searchBar);
    HBox.setMargin(searchBox, new Insets(0, 250, 0, 300));

    ImageView wishlistIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/whiteHeartIcon.png"))); 
    
    wishlistIcon.setFitWidth(40);
    wishlistIcon.setFitHeight(40);

    ImageView ordersIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/whiteCarIcon.png")));
    ordersIcon.setFitWidth(40);
    ordersIcon.setFitHeight(40);

    ImageView profile = createCircularImage("assets/images/profile.png", 50);

    // Region spacerLeft = new Region();
    // Region spacerRight = new Region();
    // HBox.setHgrow(spacerLeft, Priority.ALWAYS);
    // HBox.setHgrow(spacerRight, Priority.ALWAYS);

    navbar.getChildren().addAll(logo, searchBox ,wishlistIcon, ordersIcon, profile);
    return navbar;
}

private HBox createBackIconRow() {
    ImageView backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/left-arrow.png")));
    backIcon.setFitWidth(30);
    backIcon.setFitHeight(30);
    backIcon.setCursor(javafx.scene.Cursor.HAND);
    backIcon.setOnMouseClicked(e -> {
        System.out.println("🔙 Back icon clicked");
        // Add navigation logic here
    });

    HBox box = new HBox(backIcon);
    box.setAlignment(Pos.TOP_LEFT);
    box.setPadding(new Insets(0, 0, 0, 20)); // Adjust left padding if needed
    return box;
}




     private ImageView createCircularImage(String path, double size) {
        Image image;
        try {
            image = new Image(getClass().getResourceAsStream("/" + path));
            if (image.isError()) throw new Exception(); // handle null resource
        } catch (Exception e) {
            System.out.println("Image not found or invalid: " + path);
            image = new Image("https://via.placeholder.com/50");
        }

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(size);
        imageView.setFitHeight(size);
        imageView.setPreserveRatio(true);
        return imageView;
    }
    // private HBox createNavbar() {
    //     HBox navbar = new HBox();
    //     navbar.setSpacing(30);
    //     navbar.setAlignment(Pos.CENTER);
    //     navbar.setPadding(new Insets(20, 40, 20, 40));
    //     navbar.setStyle("-fx-background-color: #0B0F2A;");

    //     ImageView logo = createCircularImage("assets/images/AntaraImg.png", 50);

    //     HBox searchBox = new HBox();
    //     searchBox.setAlignment(Pos.CENTER_LEFT);
    //     searchBox.setSpacing(5);
    //     searchBox.setStyle("-fx-background-color: white; -fx-padding: 5px; -fx-background-radius: 10px;");

    //     ImageView searchIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/54/54481.png"));
    //     searchIcon.setFitWidth(20);
    //     searchIcon.setFitHeight(20);

    //     TextField searchBar = new TextField();
    //     searchBar.setPromptText("Search...");
    //     searchBar.setPrefWidth(400);
    //     searchBar.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

    //     searchBox.getChildren().addAll(searchIcon, searchBar);

    //     ImageView wishlistIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/833/833472.png")); 
    //     wishlistIcon.setFitWidth(30);
    //     wishlistIcon.setFitHeight(30);

    //     ImageView ordersIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/833/833314.png"));
    //     ordersIcon.setFitWidth(30);
    //     ordersIcon.setFitHeight(30);

    //     ImageView profile = createCircularImage("assets/images/profile.png", 50);

    //     Region spacerLeft = new Region();
    //     Region spacerRight = new Region();
    //     HBox.setHgrow(spacerLeft, Priority.ALWAYS);
    //     HBox.setHgrow(spacerRight, Priority.ALWAYS);

    //     navbar.getChildren().addAll(logo, spacerLeft, searchBox, wishlistIcon, ordersIcon, spacerRight, profile);
    //     return navbar;
    // }

    private HBox createSectionTitle() {
        Text text1 = new Text("Rare");
        text1.setFont(Font.font("Arial", 30));
        text1.setFill(Color.web("#ff4500"));
        text1.setStyle("-fx-font-weight: bold;");

        Text text2 = new Text(" Gemstones");
        text2.setFont(Font.font("Arial", 30));
        text2.setFill(Color.web("#1a1a2e"));
        text2.setStyle("-fx-font-weight: bold;");

        HBox sectionTitle = new HBox(text1, text2);
        sectionTitle.setAlignment(Pos.CENTER);
        sectionTitle.setPadding(new Insets(10, 0, 0, 0));
        return sectionTitle;
    }

    private HBox createGemstoneCards() {
        String[][] gemstones = {
            {"Peace", "gem1.jpg"},
            {"Career", "gem2.jpg"},
            {"Love", "gem3.jpg"},
            {"Health", "gem4.jpg"}
        };

        HBox cards = new HBox(30);
        cards.setPadding(new Insets(20, 40, 40, 40));
        cards.setAlignment(Pos.CENTER);

        for (String[] gem : gemstones) {
            String labelName = gem[0];
            String imagePath = gem[1];

            Image image;
            try {
                image = new Image(getClass().getResourceAsStream("/assets/Stone/" + imagePath));
            } catch (Exception e) {
                System.out.println("Image not found: " + imagePath);
                image = new Image("https://via.placeholder.com/250x150.png?text=Missing");
            }

            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(250);
            imageView.setFitHeight(150);
            imageView.setPreserveRatio(false);

            Rectangle clip = new Rectangle(250, 150);
            clip.setArcWidth(20);
            clip.setArcHeight(20);
            imageView.setClip(clip);

            Text label = new Text(labelName);
            label.setFill(Color.WHITE);
            label.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

            StackPane stack = new StackPane(imageView, label);
            StackPane.setAlignment(label, Pos.BOTTOM_RIGHT);
            StackPane.setMargin(label, new Insets(0, 10, 10, 0));

            VBox card = new VBox(stack);
            card.setAlignment(Pos.CENTER);
            card.setStyle("-fx-background-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0.3, 0, 4);");

            cards.getChildren().add(card);
        }

        return cards;
    }

    // private ImageView createCircularImage(String path, double size) {
    //     File file = new File(path);
    //     Image image;
    //     if (file.exists()) {
    //         image = new Image("file:" + path);
    //     } else {
    //         System.out.println("Circular image not found: " + path);
    //         image = new Image("https://via.placeholder.com/50");
    //     }

    //     ImageView imageView = new ImageView(image);
    //     imageView.setFitWidth(size);
    //     imageView.setFitHeight(size);
    //     imageView.setPreserveRatio(true);
    //     return imageView;
    // }

    private GridPane createProductGrid() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(20);
        grid.setVgap(20);
        grid.setAlignment(Pos.CENTER);

        int totalRows = 7;
        int totalCols = 4;
        int count = 0;

        for (int row = 0; row < totalRows; row++) {
            for (int col = 0; col < totalCols; col++) {
                String title = "Stone " + (count + 1);
                String imageUrl = "https://via.placeholder.com/250x250.png?text=Stone+" + (count + 1);
                String price = "₹" + (1999 + (count * 100));

                VBox card = createProductCard(title, imageUrl, price);
                grid.add(card, col, row);
                count++;
            }
        }

        return grid;
    }

    private VBox createProductCard(String title, String imageUrl, String price) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(10));
        card.setAlignment(Pos.TOP_LEFT);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0.2, 0, 2);");
        card.setPrefWidth(250);

        Image image = new Image(imageUrl, 250, 250, true, true);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(250);
        imageView.setFitHeight(250);
        imageView.setPreserveRatio(false);

        Text titleText = new Text(title);
        titleText.setWrappingWidth(230);
        titleText.setFill(Color.web("#1a1a1a"));
        titleText.setFont(Font.font("Arial", 14));

        Text priceText = new Text(price);
        priceText.setFill(Color.web("#000000"));
        priceText.setStyle("-fx-font-weight: bold;");
        priceText.setFont(Font.font("Arial", 16));

        card.getChildren().addAll(imageView, titleText, priceText);
        return card;
    }
    private VBox createFooter() {
    VBox footer = new VBox(20);
    footer.setPadding(new Insets(30));
    footer.setStyle("-fx-background-color: linear-gradient(to right, #004e92, #000428);");
    footer.setAlignment(Pos.CENTER);

    HBox content = new HBox(80);
    content.setAlignment(Pos.TOP_CENTER);

    // Column 1: Contact
    VBox contactBox = new VBox(10);
    Label title = new Label("Health Access");
    title.setFont(Font.font("Arial", 18));
    title.setTextFill(Color.GOLD);
    contactBox.getChildren().addAll(
            title,
            createLabel("A108 Adam Street"),
            createLabel("New York, NY 535022"),
            createLabel("Phone: 9999999999"),
            createLabel("Email: healthaccess@gmail.com")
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
    linksTitle.setTextFill(Color.GOLD);
    linksBox.getChildren().addAll(
            linksTitle,
            createLabel("Home"),
            createLabel("Help"),
            createLabel("NGOs"),
            createLabel("Fundraiser"),
            createLabel("Events")
    );

    // Column 3: Services
    VBox servicesBox = new VBox(10);
    Label servicesTitle = new Label("Our Services");
    servicesTitle.setFont(Font.font("Arial", 18));
    servicesTitle.setTextFill(Color.GOLD);
    servicesBox.getChildren().addAll(
            servicesTitle,
            createLabel("Web Design"),
            createLabel("Web Development"),
            createLabel("Product Management"),
            createLabel("Marketing"),
            createLabel("Graphic Design")
    );

    content.getChildren().addAll(contactBox, linksBox, servicesBox);
    footer.getChildren().addAll(content, new Label("© Copyright Health Access. All Rights Reserved"));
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
        return new ImageView(); // prevent crash
    }

    Image image = new Image(iconStream);
    ImageView imageView = new ImageView(image);
    imageView.setFitWidth(24);
    imageView.setFitHeight(24);
    return imageView;
     
}
}
