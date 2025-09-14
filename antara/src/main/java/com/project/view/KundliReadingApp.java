package com.project.view;
import com.project.controller.GeminiAPI;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.io.IOException;

public class KundliReadingApp {

    private VBox readingContainer;
    private Label fileLabel;

    public Stage kundliReading(Stage primaryStage) {
    primaryStage.setTitle("Kundli Reading by AI");

    VBox uploadBox = new VBox(10);
    uploadBox.setAlignment(Pos.CENTER);
    uploadBox.setPadding(new Insets(60));
    uploadBox.setPrefSize(250, 100);
    uploadBox.setStyle("-fx-background-color: #1d2342ff;");
    uploadBox.setBorder(new Border(new BorderStroke(Color.GRAY, BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(2))));

    uploadBox.setOnMouseEntered(e -> {
        uploadBox.setScaleX(1.08);
        uploadBox.setScaleY(1.08);
    });
    uploadBox.setOnMouseExited(e -> {
        uploadBox.setScaleX(1.0);
        uploadBox.setScaleY(1.0);
    });

    Button uploadButton = new Button("Upload Kundli");
    uploadButton.setStyle("-fx-font-size: 14px; -fx-background-color: #7a491f; -fx-text-fill: white; -fx-padding: 8 16;");
    fileLabel = new Label("No file uploaded.");
    fileLabel.setFont(Font.font("Arial", FontPosture.ITALIC, 12));
    fileLabel.setTextFill(Color.WHITE);
    uploadBox.getChildren().addAll(uploadButton, fileLabel);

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

    VBox scrollablePage = new VBox(30);
    scrollablePage.setPadding(new Insets(0));
    scrollablePage.getChildren().addAll(
        createNavbar(),
        createBackIconRow(primaryStage),
        withSides,
        createFooter()
    );

    // ✅ Set Background Image
 Image bgImage = new Image(
    getClass().getResource("/assets/images/kundaliBackground.jpg").toExternalForm(),
    1534, 0, true, true  // Width = 1534px, height auto, preserveRatio = true
);

BackgroundImage backgroundImage = new BackgroundImage(
    bgImage,
    BackgroundRepeat.NO_REPEAT,
    BackgroundRepeat.NO_REPEAT,
    BackgroundPosition.CENTER,
    new BackgroundSize(
        100, 100, true, true, false, false  // % width/height, preserve ratio
    )
);

scrollablePage.setBackground(new Background(backgroundImage));


    ScrollPane scrollPane = new ScrollPane(scrollablePage);
    scrollPane.setFitToWidth(true);
    scrollPane.setStyle("-fx-background: transparent;");
    scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

    VBox root = new VBox(scrollPane);

    Scene scene = new Scene(root, 1534, 800);
    primaryStage.setScene(scene);
    primaryStage.show();
    return primaryStage;
}

    private void showKundliReading(File file) {
    readingContainer.getChildren().clear();

    Label readingTitle = new Label("🔮 Kundli Analysis:");
    readingTitle.setFont(Font.font("Verdana", FontWeight.BOLD, 18));
    readingTitle.setTextFill(Color.BLACK);

    TextArea readingText = new TextArea();
    readingText.setWrapText(true);
    readingText.setEditable(false);
    readingText.setPrefHeight(300);
    readingText.setStyle("-fx-font-size: 14px;");

    readingContainer.getChildren().add(readingTitle);

    if (file.getName().endsWith(".jpg") || file.getName().endsWith(".jpeg") || file.getName().endsWith(".png")) {
        Image image = new Image(file.toURI().toString(), 400, 300, true, true);
        ImageView imageView = new ImageView(image);
        readingContainer.getChildren().add(imageView);

        try {
            String base64Image = encodeImageToBase64(file);
            String aiResponse = GeminiAPI.askGeminiImage(base64Image);
            readingText.setText(aiResponse);



        } catch (Exception e) {
            readingText.setText("❌ Error reading image or contacting AI.\n" + e.getMessage());
            e.printStackTrace();
        }

    } else {
        readingText.setText("Unsupported file type.");
    }

    readingContainer.getChildren().add(readingText);
}


   private String encodeImageToBase64(File imageFile) throws IOException {
    byte[] fileContent = java.nio.file.Files.readAllBytes(imageFile.toPath());
    return java.util.Base64.getEncoder().encodeToString(fileContent);
}


    private HBox createBackIconRow(Stage stage) {
        ImageView backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/left-arrow.png")));
        backIcon.setFitWidth(30);
        backIcon.setFitHeight(30);
        backIcon.setCursor(javafx.scene.Cursor.HAND);
        backIcon.setOnMouseEntered(e -> {
        backIcon.setFitWidth(36);
        backIcon.setFitHeight(36);
    });

    // backIcon.setOnMouseExited(e -> {
    //     backIcon.setFitWidth(30);
    //     backIcon.setFitHeight(30);
    // });

        backIcon.setOnMouseClicked(e -> {
            System.out.println("🔙 Back icon clicked");
            try {
                HomeView home = new HomeView();
                home.createHomeView(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox box = new HBox(backIcon);
        box.setAlignment(Pos.TOP_LEFT);
        box.setPadding(new Insets(0, 0, 0, 20));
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

    Label copyright = new Label("© Antara. All Rights Reserved");
    copyright.setStyle("-fx-text-fill: lightgoldenrodyellow; -fx-font-size: 12px;");

    footer.getChildren().addAll(content, copyright);
    HBox.setHgrow(footer, Priority.ALWAYS);

    return footer;
}

private Label createFooterTitle(String text) {
    Label label = new Label(text);
    label.setStyle("-fx-text-fill: gold; -fx-font-size: 16px; -fx-font-weight: bold;");
    return label;
}

private Label createLabel(String text) {
    Label label = new Label(text);
    label.setStyle("-fx-text-fill: lightgoldenrodyellow; -fx-font-size: 13px;");
    return label;
}



    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color:#1d2342ff;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 40, 40));

        ImageView logo = createCircularImage("assets/images/Homelogo.jpg", 20);
        Circle border = new Circle(20);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.GOLDENROD);
        border.setStrokeWidth(3);
        StackPane homelogo = new StackPane(border, logo);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 20));
        brandName.setStyle("-fx-text-fill: GOLDENROD;");

        HBox logoTextBox = new HBox(10, homelogo, brandName);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);

        

        ImageView profileImage = createCircularImage("assets/images/profileIcon.png", 20);
        profileImage.setCursor(Cursor.HAND);

        profileImage.setCursor(Cursor.HAND);
         profileImage.setOnMouseEntered(e -> {
            profileImage.setScaleX(1.2);
            profileImage.setScaleY(1.2);
        });

        profileImage.setOnMouseExited(e -> {
            profileImage.setScaleX(1.0);
            profileImage.setScaleY(1.0);
        });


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
        StackPane profile = new StackPane(whiteBorder, profileImage);

        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, spacerRight, profile);
        return navbar;
    }

    private ImageView createCircularImage(String imagePath, double radius) {
        Image image = new Image(imagePath);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(radius * 2);
        imageView.setFitHeight(radius * 2);
        imageView.setClip(new Circle(radius, radius, radius));
        return imageView;
    }
}