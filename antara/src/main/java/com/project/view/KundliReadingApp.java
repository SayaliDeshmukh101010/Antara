package com.project.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class KundliReadingApp {

    private VBox readingContainer;
    private Label fileLabel;

   
   public Stage kundliReading(Stage primaryStage) {
    primaryStage.setTitle("Kundli Reading by AI");

    // === Upload Box ===
    VBox uploadBox = new VBox(10);
    uploadBox.setAlignment(Pos.CENTER);
    uploadBox.setPadding(new Insets(60));
    uploadBox.setPrefSize(250, 100);
    uploadBox.setStyle("-fx-background-color: #1d2342ff;");
    uploadBox.setBorder(new Border(new BorderStroke(Color.GRAY, BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(2))));

    Button uploadButton = new Button("Upload Kundli");
    uploadButton.setStyle("-fx-font-size: 14px; -fx-background-color: #7a491f; -fx-text-fill: white; -fx-padding: 8 16;");
    fileLabel = new Label("No file uploaded.");
    fileLabel.setFont(Font.font("Arial", FontPosture.ITALIC, 12));
    fileLabel.setTextFill(Color.WHITE);
    uploadBox.getChildren().addAll(uploadButton, fileLabel);

    // === Reading Section ===
    readingContainer = new VBox(15);
    readingContainer.setAlignment(Pos.TOP_LEFT);
    readingContainer.setPadding(new Insets(10));
    readingContainer.setMaxWidth(600);

    Button talkButton = new Button("Talk to Astrologer for More Info");
    talkButton.setStyle("-fx-font-size: 16px; -fx-background-color: #5C4033; -fx-text-fill: white; -fx-padding: 10 20;");
    talkButton.setVisible(false);

    uploadButton.setOnAction(e -> {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Kundli File");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image or PDF Files", "*.jpg", "*.jpeg", "*.png", "*.pdf")
        );
        File selectedFile = fileChooser.showOpenDialog(primaryStage);
        if (selectedFile != null) {
            fileLabel.setText("Uploaded: " + selectedFile.getName());
            showKundliReading(selectedFile);
            talkButton.setVisible(true);
        }
    });

    talkButton.setOnAction(e -> {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Talk to Astrologer");
        alert.setHeaderText(null);
        alert.setContentText("Connecting you to a live astrologer...");
        alert.showAndWait();
    });

    VBox mainContent = new VBox(40);
    mainContent.setAlignment(Pos.TOP_CENTER);
    mainContent.setPadding(new Insets(40));
    mainContent.getChildren().addAll(uploadBox, readingContainer, talkButton);

    HBox withSides = new HBox(mainContent);
    withSides.setAlignment(Pos.TOP_CENTER);
    withSides.setSpacing(30);
    withSides.setPadding(new Insets(20));

    // ✅ Wrap everything (navbar, back icon, content, footer) in one scrollable VBox
    VBox scrollablePage = new VBox(30);
    scrollablePage.setPadding(new Insets(0));
    scrollablePage.getChildren().addAll(
        createNavbar(),          // ✅ navbar is now scrollable
        createBackIconRow(),     // ✅ back button below navbar
        withSides,               // main content
        createFooter()           // footer
    );
    scrollablePage.setStyle("-fx-background-color: white;");

    ScrollPane scrollPane = new ScrollPane(scrollablePage);
    scrollPane.setFitToWidth(true);
    scrollPane.setStyle("-fx-background: transparent;");
    scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

    // ✅ root contains only the scrollPane now
    VBox root = new VBox(scrollPane);
    root.setStyle("-fx-background-color: white;");

    mainContent.setStyle("-fx-background-color: white;");
    withSides.setStyle("-fx-background-color: white;");

    Scene scene = new Scene(root, 1290, 650);
    primaryStage.setScene(scene);
    primaryStage.show();
    return primaryStage;
}

    private void showKundliReading(File file) {
        readingContainer.getChildren().clear();

        if (file.getName().endsWith(".jpg") || file.getName().endsWith(".png") || file.getName().endsWith(".jpeg")) {
            Image image = new Image(file.toURI().toString(), 400, 300, true, true);
            ImageView imageView = new ImageView(image);
            readingContainer.getChildren().add(imageView);
        }

        Label readingTitle = new Label("🔮 Kundli Analysis:");
        readingTitle.setFont(Font.font("Verdana", FontWeight.BOLD, 18));
        readingTitle.setTextFill(Color.BLACK);

        TextArea readingText = new TextArea();
        readingText.setText(
                "You are born under the influence of Mars, making you energetic, bold, and courageous.\n\n" +
                "Career: You may excel in technical or defense fields.\n" +
                "Love Life: You seek passionate and loyal partnerships.\n" +
                "Health: Watch out for blood pressure or skin issues.\n\n" +
                "Remedy: Wear a Red Coral gemstone and chant Mangal Mantra on Tuesdays."
        );
        readingText.setWrapText(true);
        readingText.setEditable(false);
        readingText.setPrefHeight(200);
        readingText.setStyle("-fx-font-size: 14px;");

        readingContainer.getChildren().addAll(readingTitle, readingText);
    }

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color:#1d2342ff;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 40, 40));

        ImageView logo = createCircularImage(getClass().getResource("/Assets/logoimage.jpg").toExternalForm(), 40);
        StackPane homelogo = new StackPane(new Circle(20, Color.TRANSPARENT), logo);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 20));
        brandName.setStyle("-fx-text-fill: GOLDENROD;");

        HBox logoTextBox = new HBox(10, homelogo, brandName);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);

        HBox searchBox = new HBox(5);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.setStyle("-fx-background-color: white; -fx-padding: 5px; -fx-background-radius: 10px;");

        ImageView searchIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/54/54481.png"));
        searchIcon.setFitWidth(20);
        searchIcon.setFitHeight(20);

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search...");
        searchBar.setPrefWidth(400);
        searchBar.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        searchBox.getChildren().addAll(searchIcon, searchBar);

        ImageView profileImage = createCircularImage(getClass().getResource("/Assets/profileimage.jpg").toExternalForm(), 40);
        StackPane profile = new StackPane(new Circle(20, Color.TRANSPARENT), profileImage);

        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, searchBox, spacerRight, profile);
        return navbar;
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




    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30));
        footer.setStyle("-fx-background-color:#1d2342ff;");
        footer.setAlignment(Pos.CENTER);
        footer.setMaxWidth(Double.MAX_VALUE);

        HBox content = new HBox(120);
        content.setAlignment(Pos.TOP_CENTER);

        VBox contactBox = new VBox(10);
        contactBox.getChildren().addAll(
                createFooterTitle("Antara"),
                createLabel("Maharashtra"),
                createLabel("Pune, Narhe 411041"),
                createLabel("Phone: 9999999999"),
                createLabel("Email: Antara@gmail.com")
        );

        VBox linksBox = new VBox(10);
        linksBox.getChildren().addAll(
                createFooterTitle("Useful Links"),
                createLabel("About us"),
                createLabel("Gemstones"),
                createLabel("Talk with Astrologer"),
                createLabel("Kundli Reading"),
                createLabel("Astro learning hub"),
                createLabel("Career Guidance"),
                createLabel("Calculators")
        );

        VBox servicesBox = new VBox(10);
        servicesBox.getChildren().addAll(
                createFooterTitle("Help & Support"),
                createLabel("Certified Stone"),
                createLabel("How to choose a Stone"),
                createLabel("Shipping Info"),
                createLabel("Customer Support"),
                createLabel("Graphic Design")
        );

        content.getChildren().addAll(contactBox, linksBox, servicesBox);
        footer.getChildren().addAll(content, new Label("© Antara. All Rights Reserved"));
        HBox.setHgrow(footer, Priority.ALWAYS);

        return footer;
    }

    private Label createFooterTitle(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        label.setTextFill(Color.GOLD);
        return label;
    }

    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setTextFill(Color.WHITE);
        return label;
    }

    private ImageView createCircularImage(String imagePath, double size) {
        Image image = new Image(imagePath);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(size);
        imageView.setFitHeight(size);
        imageView.setPreserveRatio(true);
        return imageView;
    }
}
