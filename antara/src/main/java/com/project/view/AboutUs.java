package com.project.view;


import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import javafx.util.Duration;

public class AboutUs {

    public Stage aboutus(Stage primaryStage) {
        VBox root = new VBox();
        root.setSpacing(0);
        root.getChildren().addAll(
            createNavbar(),  
            createBannerWithBackButton(primaryStage),
            createMissionSection(), 
            createAboutSection(),
            createTeamSection(),
            createFooter()
        );

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: white;");

        Scene scene = new Scene(scrollPane, 1534, 800);
        primaryStage.setTitle("Antara About Page");
        primaryStage.setScene(scene);
        primaryStage.show();
        return primaryStage;
    }

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #0B0F2A;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 0, 40));
        
        StackPane homelogo = createCircularFramedImage("/assets/images/Homelogo.jpg", 25);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 20));
        brandName.setStyle("-fx-text-fill: GOLDENROD; ");

        HBox logoTextBox = new HBox(10);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);
        logoTextBox.getChildren().addAll(homelogo, brandName);

        StackPane profile = createCircularFramedImage("/assets/images/profileIcon.png", 25);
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
    applyHoverAndClickEffect(profile);
        

        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, spacerRight, profile);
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
            image = new Image(getClass().getResourceAsStream(path));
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

    private StackPane createBannerImage() {
        Image image;
        try {
            image = new Image(getClass().getResourceAsStream("/assets/images/About_us_img.jpg"));
        } catch (Exception e) {
            System.out.println("Image not found. Using placeholder.");
            image = new Image("https://via.placeholder.com/1534x500");
        }

        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(400);
        imageView.setFitWidth(1534);
        imageView.setPreserveRatio(false);

        javafx.scene.shape.Rectangle overlay = new javafx.scene.shape.Rectangle(1534, 400);
        overlay.setFill(Color.rgb(11, 15, 42, 0.5));

        VBox overlayContent = new VBox(10);
        overlayContent.setAlignment(Pos.CENTER);
        
        Label title = new Label("ANTARA");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setStyle("-fx-text-fill: GOLDENROD;"); 
        title.setAlignment(Pos.CENTER);

        Label heading = new Label("From Earth's Core to Your Story.");
        heading.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 24));
        heading.setStyle("-fx-text-fill: GOLDENROD;");

        overlayContent.getChildren().addAll(title, heading);

        StackPane bannerStack = new StackPane();
        bannerStack.getChildren().addAll(
            imageView, 
            overlay, 
            overlayContent
        );
        
        return bannerStack;
    }

    private StackPane createBannerWithBackButton(Stage stage) {
    // Create the base banner image with overlay
    StackPane bannerStack = createBannerImage(); // Reuse your existing banner creation
    
    // Create back button
    ImageView backIcon = new ImageView();
    try {
        backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/whiteBackArrow.png")));
    } catch (Exception e) {
        System.out.println("Back icon not found");
    }
    backIcon.setFitWidth(30);
    backIcon.setFitHeight(30);
    backIcon.setCursor(javafx.scene.Cursor.HAND);
    
    
    backIcon.setOnMouseClicked(e -> {
        System.out.println("🔙 Back icon clicked");
        try {
            HomeView home = new HomeView();
            home.createHomeView(stage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });
    

    // Position the back button in top-left
    StackPane.setAlignment(backIcon, Pos.TOP_LEFT);
    StackPane.setMargin(backIcon, new Insets(20, 0, 0, 20));
    
    // Add the back button to the banner stack (on top of everything)
    bannerStack.getChildren().add(backIcon);
    
    return bannerStack;
}

    private VBox createMissionSection() {
        VBox missionBox = new VBox(10);
        missionBox.setAlignment(Pos.CENTER);
        missionBox.setPadding(new Insets(60, 100, 60, 100));
        missionBox.setStyle("-fx-background-color: #f9fbfd;");

        Label title = new Label("OUR MISSION");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        title.setStyle("-fx-text-fill: #4c4c4c;");
        title.setAlignment(Pos.CENTER);

        Label heading = new Label("Making commerce better for everyone");
        heading.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 24));
        heading.setStyle("-fx-text-fill: #1c1c1c;");
        heading.setAlignment(Pos.CENTER);

        TextFlow textFlow = new TextFlow();
        textFlow.setMaxWidth(800);
        textFlow.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
        textFlow.setLineSpacing(5);
        
        Text description = new Text(
            "At Antara, we believe that astrology should be accessible, affordable, and authentic. "
            + "That's why we bring you genuine, certified astrological gemstones at the most affordable prices — "
            + "sourced directly from the mines, processed with care, and accompanied by trusted certification.\n\n"
            + "But we go beyond gemstones.\n\n"
            + "We are building a complete astrological ecosystem where users can:\n"
            + " Discover their fate with Mulank and Moolank Calculators\n"
            + " Gain cosmic knowledge through our Astro Learning Hub\n"
            + " Get personalized insights through our Career Guidance Module\n"
            + " Connect with experts via Talk with Astrologer\n"
            + " Understand and harness celestial energies — all under one digital roof\n\n"
            + "At Antara, we combine ancient wisdom with modern technology to help you make enlightened life decisions. "
            + "Whether you're just beginning your astrological journey or seeking deep insights, we're here to guide you — truthfully and transparently."
        );
        
        description.setStyle(
            "-fx-font-family: 'Arial Rounded MT Bold', 'Segoe UI', sans-serif;" +
            "-fx-font-size: 16px;" +
            "-fx-font-style: italic;" +
            "-fx-fill: linear-gradient(to right, #0B0F2A, #333333);" +
            "-fx-line-spacing: 1.5em;"
        );
        textFlow.getChildren().add(description);

        StackPane textContainer = new StackPane(textFlow);
        textContainer.setPadding(new Insets(20, 0, 0, 0));

        missionBox.getChildren().addAll(title, heading, textContainer);
        return missionBox;
    }

    private HBox createAboutSection() {
        VBox textBox = new VBox(15);
        textBox.setPadding(new Insets(40));
        textBox.setPrefWidth(650);
        textBox.setAlignment(Pos.CENTER);
        
        StackPane contentContainer = new StackPane();
        contentContainer.setStyle("-fx-background-color: #565e92ff; -fx-background-radius: 20; -fx-padding: 30;");
        contentContainer.setMaxWidth(600);
        
        TextFlow textFlow = new TextFlow();
        textFlow.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
        textFlow.setLineSpacing(8);
        
        Text heading = new Text("Our Guiding Light: Shashi Sir\n\n");
        heading.setStyle("-fx-font-size: 22px; -fx-fill: goldenrod; -fx-font-weight: bold;");
        
        Text description = new Text(
            "Behind every successful student stands an inspiring mentor, and for us, that guiding light is "
            + "Shashi Sir. With his profound knowledge of Java from core concepts to advanced frameworks, "
            + "he transformed us from beginners into confident developers.\n\n"
            
            + "This project demonstrates his teaching philosophy:\n"
            + "• Understanding concepts deeply, not just memorizing\n" 
            + "• Solving problems independently, not copying\n"
            + "• Thinking creatively, not following rigid formulas\n\n"
            
            + "To Shashi Sir - our teacher and mentor who showed us the art of programming. "
            + "Your lessons will guide every line of code we write."
        );
        description.setStyle("-fx-font-size: 16px; -fx-fill: white;");
        
        textFlow.getChildren().addAll(heading, description);
        contentContainer.getChildren().add(textFlow);
        
        contentContainer.setEffect(new javafx.scene.effect.DropShadow(10, Color.GOLDENROD));
        
        textBox.getChildren().add(contentContainer);

        Image image;
        try {
            image = new Image(getClass().getResourceAsStream("/assets/images/ShashiSir.jpeg"));
        } catch (Exception e) {
            System.out.println("ShashiSir image not found");
            image = new Image("https://via.placeholder.com/500x400");
        }
        
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(500);
        imageView.setFitHeight(400);
        imageView.setPreserveRatio(true);
        imageView.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0.5, 0, 0);");

        VBox imageBox = new VBox(imageView);
        imageBox.setPadding(new Insets(40));
        imageBox.setAlignment(Pos.CENTER_RIGHT);

        HBox hBox = new HBox(textBox, imageBox);
        hBox.setAlignment(Pos.CENTER);
        hBox.setSpacing(20);
        hBox.setStyle("-fx-background-color: white;");

        return hBox;
    }

    private VBox createTeamSection() {
        VBox teamSection = new VBox(20);
        teamSection.setAlignment(Pos.CENTER);
        teamSection.setPadding(new Insets(60, 40, 80, 40));
        teamSection.setStyle("-fx-background-color: #565e92ff;");

        Label title = new Label("MEET OUR TEAM");
        title.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 28));
        title.setStyle("-fx-text-fill: #f5f5f5ff;");
        
        Region divider = new Region();
        divider.setPrefHeight(2);
        divider.setStyle("-fx-background-color: linear-gradient(to right, transparent, goldenrod, transparent);");
        divider.setMaxWidth(300);
        
        VBox teamContainer = new VBox(30);
        teamContainer.setAlignment(Pos.CENTER);
        teamContainer.setPadding(new Insets(30, 0, 0, 0));

        VBox leadBox = new VBox(5);
        leadBox.setAlignment(Pos.CENTER);
        
        Label leadName = new Label("SAYALI YELGANDHARWAR");
        leadName.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        leadName.setStyle("-fx-text-fill: #0B0F2A;");
        
        Label leadRole = new Label("Mentor");
        leadRole.setFont(Font.font("Arial", 14));
        leadRole.setStyle("-fx-text-fill: goldenrod;");
        
        Region leadUnderline = new Region();
        leadUnderline.setPrefHeight(2);
        leadUnderline.setStyle("-fx-background-color: goldenrod;");
        leadUnderline.setMaxWidth(150);
        
        leadBox.getChildren().addAll(leadName, leadUnderline, leadRole);
        leadBox.setStyle("-fx-padding: 15 30; -fx-background-color: white; -fx-background-radius: 10; " +
                       "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 0);");

        HBox membersBox = new HBox(40);
        membersBox.setAlignment(Pos.CENTER);
        
        String[] memberNames = {"SHREYA DESHMUKH", "SAYALI DESHMUKH", "SHRAWANI DISALE", "DARSHANI DHOTRE"};
        
        for (String name : memberNames) {
            VBox memberBox = new VBox(5);
            memberBox.setAlignment(Pos.CENTER);
            
            Label memberName = new Label(name);
            memberName.setFont(Font.font("Arial", FontWeight.MEDIUM, 18));
            memberName.setStyle("-fx-text-fill: #333;");
            
            Region memberUnderline = new Region();
            memberUnderline.setPrefHeight(1);
            memberUnderline.setStyle("-fx-background-color: #ddd;");
            memberUnderline.setMaxWidth(100);
            
            memberBox.getChildren().addAll(memberName, memberUnderline);
            memberBox.setStyle("-fx-padding: 10 25; -fx-background-color: white; -fx-background-radius: 8;");
            
            membersBox.getChildren().add(memberBox);
        }

        teamContainer.getChildren().addAll(leadBox, membersBox);
        teamSection.getChildren().addAll(title, divider, teamContainer);
        
        return teamSection;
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
        title.setStyle("-fx-text-fill: GOLD; -fx-font-weight: bold;");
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
                createSocialIcon("/assets/images/instagram.png"),
                createSocialIcon("/assets/images/facebook.png"),
                createSocialIcon("/assets/images/twitter.png"),
                createSocialIcon("/assets/images/linkedin.png")
        );
        contactBox.getChildren().add(socialIcons);

        VBox linksBox = new VBox(10);
        Label linksTitle = new Label("Useful Links");
        linksTitle.setFont(Font.font("Arial", 18));
        linksTitle.setStyle("-fx-text-fill: GOLD; -fx-font-weight: bold;");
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
        servicesTitle.setStyle("-fx-text-fill: GOLD; -fx-font-weight: bold;");
        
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
        label.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        return label;
    }

    private ImageView createSocialIcon(String path) {
        ImageView imageView = new ImageView();
        try {
            Image image = new Image(getClass().getResourceAsStream(path));
            imageView = new ImageView(image);
            imageView.setFitWidth(24);
            imageView.setFitHeight(24);
        } catch (Exception e) {
            System.out.println("Social icon not found: " + path);
        }
        return imageView;
    }
}