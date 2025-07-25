package com.project.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.File;
import java.io.InputStream;

public class StonePage {

   
    public static Object rootPane;


    public Stage stonePage(Stage primary1Stage) {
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

        Scene scene1 = new Scene(scrollPane, 1290, 600);
        primary1Stage.setScene(scene1);
        primary1Stage.setTitle("Gemstone Store");
        primary1Stage.show();
        return primary1Stage;
        
        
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

    // Search box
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

    // Profile image with circular border
    StackPane profile = createCircularFramedImage("assets/images/profileIcon.png", 25);

    // Car icon
    ImageView carIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/whiteCarIcon.png")));
    carIcon.setFitWidth(30);
    carIcon.setFitHeight(30);
    StackPane carStack = new StackPane(carIcon);
    carStack.setPadding(new Insets(0, 5, 0, 0));
    carIcon.setOnMouseClicked(e -> {
        System.out.println("cart clicked");
    try {
        Stage currentStage1 = (Stage) carIcon.getScene().getWindow(); // ✅ Get current Stage
        ShoppingCartUI cartPage = new ShoppingCartUI();
        cartPage.shoppingCartUI(currentStage1); // ✅ Navigate to shopping cart page
    } catch (Exception ex) {
        ex.printStackTrace();
    }
});


    // Heart icon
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


    // Spacers
    Region spacerLeft = new Region();
    Region spacerRight = new Region();
    HBox.setHgrow(spacerLeft, Priority.ALWAYS);
    HBox.setHgrow(spacerRight, Priority.ALWAYS);

    navbar.getChildren().addAll(logoTextBox, spacerLeft, searchBox, spacerRight, carStack, heartStack, profile);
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
    stack.setPrefSize(radius * 2 + 6, radius * 2 + 6); // optional padding for full border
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
        HomeView home = new HomeView();
        home.createHomeView(currentStage); // Navigate to HomeView (must extend Application or similar)
    } catch (Exception ex) {
        ex.printStackTrace();
    }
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

   

    private GridPane createProductGrid() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(20);
        grid.setVgap(20);
        grid.setAlignment(Pos.CENTER);

        int totalRows = 4;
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
    
    //footer.setStyle("-fx-background-color: linear-gradient(to right, #004e92, #000428);");
   private VBox createFooter() {
    VBox footer = new VBox(20);
    footer.setPadding(new Insets(30,30,10,30));
    //footer.setStyle("-fx-background-color: linear-gradient(to right, #004e92, #000428);");
    footer.setStyle("-fx-background-color: #0B0F2A;");
    footer.setAlignment(Pos.CENTER);

    HBox content = new HBox(120);
    content.setAlignment(Pos.TOP_CENTER);

    // Column 1: Contact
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

    // Column 2: Useful Links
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

    // Column 3: Services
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
        return new ImageView(); // prevent crash
    }

    Image image = new Image(iconStream);
    ImageView imageView = new ImageView(image);
    imageView.setFitWidth(24);
    imageView.setFitHeight(24);
    return imageView;
     
}


public Object getScene() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getScene'");
}



}
