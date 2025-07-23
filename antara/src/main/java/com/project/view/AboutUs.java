package com.project.view;

import java.io.InputStream;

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

public class AboutUs{

    

public Stage aboutus(Stage primaryStage) {
    VBox root = new VBox();
    root.getChildren().addAll(createNavbar(), createBannerImage(),createBackIconRow(),createMissionSection(), createAboutSection(),createFooter());

    ScrollPane scrollPane = new ScrollPane(root);
    scrollPane.setFitToWidth(true);
    scrollPane.setStyle("-fx-background: white;");

    Scene scene = new Scene(scrollPane, 1290, 650);
    primaryStage.setTitle("Zomato About Page");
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

    // Heart icon
    ImageView heartIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/whiteHeartIcon.png")));
    heartIcon.setFitWidth(30);
    heartIcon.setFitHeight(30);
    StackPane heartStack = new StackPane(heartIcon);
    heartStack.setPadding(new Insets(0, 10, 0, 0));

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
    
    Stage currentStage = (Stage) backIcon.getScene().getWindow();
    HomeView homeView = new HomeView();
    homeView.createHomeView(currentStage);
});


    HBox box = new HBox(backIcon);
    box.setAlignment(Pos.TOP_LEFT);
    box.setPadding(new Insets(0, 0, 0, 20)); // Adjust left padding if needed
    return box;
}

    

private ImageView createBannerImage() {
    Image image;
    try {
        image = new Image(getClass().getResourceAsStream("/assets/images/stone1.jpg")); // adjust the path
    } catch (Exception e) {
        System.out.println("Image not found. Using placeholder.");
        image = new Image("https://via.placeholder.com/1290x400");
    }

    ImageView imageView = new ImageView(image);
    imageView.setFitHeight(500); // adjust to desired height
    imageView.setFitWidth(1290);
    imageView.setPreserveRatio(false);
    return imageView;
}



private VBox createMissionSection() {
    VBox missionBox = new VBox(10);
    missionBox.setAlignment(Pos.CENTER);
    missionBox.setPadding(new Insets(60, 100, 60, 100));
    missionBox.setStyle("-fx-background-color: #f9fbfd;"); // Light gray/blue background similar to the image

    // Title (Small Uppercase)
    Label title = new Label("OUR MISSION");
    title.setFont(Font.font("Arial", FontWeight.BOLD, 12));
    title.setStyle("-fx-text-fill: #4c4c4c;"); // subtle gray
    title.setAlignment(Pos.CENTER);

    // Main Bold Heading
    Label heading = new Label("Making commerce better for everyone");
    heading.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 24));
    heading.setStyle("-fx-text-fill: #1c1c1c;");

    // Paragraph Text
    Label description = new Label(
        "We help people achieve independence by making it easier to start, run, and\n" +
        "grow a business. We believe the future of commerce has more voices, not\n" +
        "fewer, so we're reducing the barriers to business ownership to make\n" +
        "commerce better for everyone."
    );
    description.setFont(Font.font("Arial", FontWeight.NORMAL, 15));
    description.setTextFill(Color.web("#4c4c4c"));
    description.setAlignment(Pos.CENTER);
    description.setWrapText(true);

    missionBox.getChildren().addAll(title, heading, description);
    return missionBox;
}



private HBox createAboutSection() {
    // === LEFT TEXT SECTION ===
    VBox textBox = new VBox(15);
    textBox.setPadding(new Insets(40));
    textBox.setPrefWidth(650);
    
    Text paragraph1 = new Text(
        "Founded in 2008, Zomato has transformed the way millions of people discover and enjoy food. "
        + "What began as a simple search and discovery platform has grown into a comprehensive food-tech ecosystem "
    );
    Text boldPart = new Text("that connects consumers, restaurants, and delivery partners across India.\n\n");
    boldPart.setStyle("-fx-font-weight: bold");

    Text paragraph2 = new Text(
        "At its core, Zomato is driven by a singular mission: Better food for more people. "
        + "Through innovative technology, deep local insights, and a relentless focus on customer experience, "
        + "Zomato is reshaping the food landscape one meal at a time."
    );

    paragraph1.setWrappingWidth(600);
    boldPart.setWrappingWidth(600);
    paragraph2.setWrappingWidth(600);

    paragraph1.setStyle("-fx-font-size: 16px; -fx-fill: #2f2f2f;");
    paragraph2.setStyle("-fx-font-size: 16px; -fx-fill: #2f2f2f;");

    TextFlow textFlow = new TextFlow(paragraph1, boldPart, paragraph2);
    textBox.getChildren().add(textFlow);

    // === RIGHT IMAGE SECTION ===
    Image image = new Image(getClass().getResourceAsStream("/assets/images/Talk_with_astrology.jpg")); // Adjust path
    ImageView imageView = new ImageView(image);
    imageView.setFitWidth(500);
    imageView.setFitHeight(400);
    imageView.setPreserveRatio(true);

    VBox imageBox = new VBox(imageView);
    imageBox.setPadding(new Insets(40));
    imageBox.setAlignment(Pos.CENTER_RIGHT);

    // === MAIN HBOX ===
    HBox hBox = new HBox(textBox, imageBox);
    hBox.setAlignment(Pos.CENTER);
    hBox.setSpacing(20);
    hBox.setStyle("-fx-background-color: white;");

    return hBox;
}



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
        return new ImageView(); // prevent crash
    }

    Image image = new Image(iconStream);
    ImageView imageView = new ImageView(image);
    imageView.setFitWidth(24);
    imageView.setFitHeight(24);
    return imageView;
     
}

}
