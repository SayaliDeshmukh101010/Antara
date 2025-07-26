package com.project.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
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
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.InputStream;

public class TalkWithAstro {

    private final String[][] astrologerData = {
            {"assets/images/TalkWithAstro/Astro.jpg","Sangeetha", "Vedic, Numerology, Palmistry", "English, Hindi, Punjabi", "10", "55", "★★★★★", "57024 orders"},
            {"assets/images/TalkWithAstro/talkwithastro2.png","Rohan Mehta", "Tarot, Vastu", "Hindi, Marathi", "8", "45", "★★★★☆", "18250 orders"},
            {"assets/images/TalkWithAstro/talkwithastro5.png","Aisha Singh", "Vedic, Reiki", "English, Hindi", "12", "60", "★★★★★", "62400 orders"},
            {"assets/images/TalkWithAstro/talkwith astro.png","Deepak Sharma", "Numerology, Prashna", "Hindi, Sanskrit", "7", "35", "★★★★☆", "21030 orders"},
            {"assets/images/TalkWithAstro/talkwithastro3.png","Neha Joshi", "Kundali, Tarot", "English, Gujarati", "9", "50", "★★★★★", "49900 orders"},
            {"assets/images/TalkWithAstro/talkwithastro4.png","Kabir Verma", "Love, Career, Health", "English, Hindi", "11", "65", "★★★★☆", "33010 orders"}
    };

   
public Stage talkWithAstro(Stage primaryStage) {
    VBox fullContent = new VBox();
    fullContent.setStyle("-fx-background-color: linear-gradient(to bottom, #0d0c1d, #1f1b2e);");

    HBox navbar = createNavbar();
    VBox mainContainer = new VBox(40);
    mainContainer.setPadding(new Insets(20));
    Label title = new Label("Talk with Astrologer");
    title.setFont(Font.font("Georgia", 28));
    title.setTextFill(Color.web("#e6c36b"));
    mainContainer.setAlignment(Pos.TOP_CENTER);
    mainContainer.getChildren().add(title);

    FlowPane cardPane = new FlowPane();
    cardPane.setHgap(40);
    cardPane.setVgap(40);
    cardPane.setAlignment(Pos.TOP_CENTER);

    for (String[] data : astrologerData) {
        cardPane.getChildren().add(createAstrologerCard(data, primaryStage));
    }

    mainContainer.getChildren().add(cardPane);

    VBox footer = createFooter();
    HBox backRow = createBackIconRow(); // 👈 Create back icon row
    fullContent.getChildren().addAll(navbar, backRow, mainContainer, footer);

    

    ScrollPane scrollPane = new ScrollPane(fullContent);
    scrollPane.setFitToWidth(true);
    scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    scrollPane.setStyle("-fx-background-color: transparent;");

    Scene scene = new Scene(scrollPane, 1290, 650);
    primaryStage.setTitle("Talk with Astrologer");
    primaryStage.setScene(scene);
    primaryStage.show();
    return primaryStage;
}


    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: transparent;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 40, 40));

        ImageView logo = createCircularImage("assets/images/Homelogo.jpg", 20);
        Circle border = new Circle(20);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.GOLDENROD);
        border.setStrokeWidth(3);
        StackPane homelogo = new StackPane();
        homelogo.getChildren().addAll(border, logo);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 20));
        brandName.setStyle("-fx-text-fill: GOLDENROD; ");

        HBox logoTextBox = new HBox(10);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);
        logoTextBox.getChildren().addAll(homelogo, brandName);

        // HBox searchBox = new HBox();
        // searchBox.setAlignment(Pos.CENTER_LEFT);
        // searchBox.setSpacing(5);
        // searchBox.setStyle("-fx-background-color: white; -fx-padding: 5px; -fx-background-radius: 10px;");

        // ImageView searchIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/54/54481.png"));
        // searchIcon.setFitWidth(20);
        // searchIcon.setFitHeight(20);

        // TextField searchBar = new TextField();
        // searchBar.setPromptText("Search...");
        // searchBar.setPrefWidth(400);
        // searchBar.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
        // searchBox.getChildren().addAll(searchIcon, searchBar);

        ImageView profileImage = createCircularImage("assets/images/profileIcon.png", 20);
        profileImage.setCursor(Cursor.HAND);

// ✅ Set click handler to navigate to CustomerProfile page
profileImage.setOnMouseClicked((MouseEvent e) -> {
    try {
        Stage currentStage = (Stage) profileImage.getScene().getWindow(); // Get current window
        CustomerProfile customerPage = new CustomerProfile();
        customerPage.showCustomerProfile(currentStage); // Replace scene with CustomerProfile view
    } catch (Exception ex) {
        ex.printStackTrace();
    }
});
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

        navbar.getChildren().addAll(logoTextBox, spacerLeft, spacerRight, profile);
        return navbar;
    }
    private HBox createBackIconRow() {
    ImageView backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/left_arrow_white.png")));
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




    private VBox createAstrologerCard(String[] data, Stage primaryStage) {
        String imagePath = data[0];
        String nameStr = data[1];
        String skillStr = data[2];
        String langStr = data[3];
        String expStr = data[4];
        String rateStr = data[5];
        String ratingStars = data[6];
        String orderCount = data[7];

        VBox card = new VBox(8);
        card.setPrefSize(300, 180);
        card.setPadding(new Insets(10));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 16; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 4);");
        card.setAlignment(Pos.TOP_LEFT);

        HBox top = new HBox(10);
        ImageView img = new ImageView(new Image(imagePath));
        img.setFitWidth(60);
        img.setFitHeight(60);
        img.setClip(new Circle(30, 30, 30));

        VBox info = new VBox(2);
        Label name = new Label(nameStr);
        name.setFont(Font.font("Verdana", 16));
        name.setTextFill(Color.web("#1f1b2e"));
        Label skills = new Label(skillStr);
        skills.setTextFill(Color.web("#555555"));
        info.getChildren().addAll(name, skills);
        top.getChildren().addAll(img, info);

        Label lang = new Label(langStr);
        lang.setTextFill(Color.web("#666666"));

        Label exp = new Label("Exp: " + expStr + " Years");
        exp.setTextFill(Color.web("#666666"));

        HBox ratings = new HBox(10);
        Label stars = new Label(ratingStars);
        stars.setTextFill(Color.GOLD);
        Label orders = new Label(orderCount);
        orders.setTextFill(Color.web("#888888"));
        ratings.getChildren().addAll(stars, orders);

        HBox costCall = new HBox(20);
        costCall.setAlignment(Pos.CENTER_RIGHT);
        costCall.setPrefWidth(280);
        Label price = new Label("\u20B9 " + rateStr + "/min");
        price.setTextFill(Color.web("#1f1b2e"));
        price.setFont(Font.font("Arial", 14));

        Button scheduleBtn = new Button("Schedule Meeting");
        scheduleBtn.setStyle("-fx-border-color: #32CD32; -fx-text-fill: #32CD32; -fx-background-color: transparent;");
        scheduleBtn.setFont(Font.font("Verdana", 13));
        scheduleBtn.setOnAction(e -> showMeetingPopup(nameStr, primaryStage));
        costCall.getChildren().addAll(price, scheduleBtn);

        card.getChildren().addAll(top, lang, exp, ratings, costCall);
        card.setPadding(new Insets(20,20,20,20));
        return card;
    }

    private void showMeetingPopup(String name, Stage ownerStage) {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.initOwner(ownerStage);
        popup.setTitle("Meeting Scheduled");

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(25));
        layout.setStyle("-fx-background-color: #1f1b2e; -fx-border-color: gold; -fx-border-width: 2px;");

        Label message = new Label("Meeting scheduled with " + name + " at 6:30 PM.");
        message.setFont(Font.font("Georgia", 16));
        message.setTextFill(Color.web("#e6c36b"));

        Button okBtn = new Button("OK");
        okBtn.setFont(Font.font("Verdana", 14));
        okBtn.setStyle("-fx-background-color: #303f9f; -fx-text-fill: white;");
        okBtn.setOnAction(e -> popup.close());

        layout.getChildren().addAll(message, okBtn);
        Scene popupScene = new Scene(layout, 450, 200);
        popup.setScene(popupScene);
        popup.showAndWait();
    }

    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30));
        footer.setStyle("-fx-background-color: rgba(255, 255, 255, 0.08);");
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
                createSocialIcon("assets/images/deliverylogo.png"),
                createSocialIcon("assets/images/deliverylogo.png"),
                createSocialIcon("assets/images/deliverylogo.png"),
                createSocialIcon("assets/images/deliverylogo.png")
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
        Label copyrightLabel = new Label("\u00A9 Copyright Antara. All Rights Reserved");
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
            System.err.println("\u274C Could not load image: " + path);
            return new ImageView();
        }

        Image image = new Image(iconStream);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(24);
        imageView.setFitHeight(24);
        return imageView;
    }

    private ImageView createCircularImage(String path, int radius) {
        ImageView imageView = new ImageView(new Image(path));
        imageView.setFitWidth(radius * 2);
        imageView.setFitHeight(radius * 2);
        imageView.setClip(new Circle(radius, radius, radius));
        return imageView;
    }
}
