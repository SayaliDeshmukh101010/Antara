package com.project;

import javafx.animation.*;
import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.*;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class HomeView extends Application {
    private final List<ImageView> imageViews = new ArrayList<>();
    private final HBox hbox = new HBox(30);
    private int currentImageIndex = 0;
    private Stage activePopup = null; 
    //private static final String BACKGROUND_IMAGE = "assets/images/Homebackground.jpg";
    @Override
    public void start(Stage primaryStage) {

        Image backgroundImage = new Image("assets\\images\\HomeBackgroundNew.png");
        ImageView backgroundImageView = new ImageView(backgroundImage);
        backgroundImageView.setFitWidth(1290);
        backgroundImageView.setPreserveRatio(false);
        backgroundImageView.setFitHeight(650);
       
        
        VBox container = new VBox();
        container.getChildren().addAll(createNavbar(), createCarousel(), createImageRows(), createImageGrid(6,2), createCircularImage() ,createReviewSection(), createFooter());
       
        // StackPane rootStack = new StackPane(backgroundImageView,container);
        //backgroundImageView.fitHeightProperty().bind(container.heightProperty());
        StackPane rootStack = new StackPane(backgroundImageView,container);
        backgroundImageView.fitHeightProperty().bind(container.heightProperty());
        ScrollPane scrollPane = new ScrollPane(rootStack);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setPrefHeight(650); // controls visible scroll area height
        scrollPane.setMaxHeight(650);
        
        
        
        //rootStack.getChildren().addAll(backgroundImageView, scrollPane); 
        Scene scene = new Scene(scrollPane, 1290, 650);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Home View");
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setSpacing(30);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: transparent;");
        navbar.setPrefWidth(Double.MAX_VALUE);
        navbar.setPadding(new Insets(20, 40, 40, 40));

        ImageView logo = createCircularImage("assets/images/AntaraImg.png", 50);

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

        ImageView profile = createCircularImage("assets/images/profile.png", 50);
        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logo, spacerLeft, searchBox, spacerRight, profile);
        return navbar;
    }

    public VBox createCarousel() {
        VBox root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(0, 0, 40, 0));

        hbox.setAlignment(Pos.CENTER);
        hbox.setPrefHeight(500);
        hbox.setMaxWidth(1300);
        hbox.setClip(new Rectangle(1300, 500));

        String[] imagePaths = {
                "assets/images/stone1.jpg",
                "assets/images/stone2.jpg",
                "assets/images/stone3.jpg",
                "assets/images/stone4.jpg",
                "assets/images/stone5.jpg"
        };

        for (String path : imagePaths) {
            Image image = new Image(path);
            ImageView imageView = new ImageView(image);
            imageView.setPreserveRatio(false);
            imageViews.add(imageView);
        }

        updateCarousel();

        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), e -> animateCarousel()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        root.getChildren().add(hbox);
        return root;
    }

    private void updateCarousel() {
        hbox.getChildren().clear();

        int leftIndex = (currentImageIndex - 1 + imageViews.size()) % imageViews.size();
        int centerIndex = currentImageIndex;
        int rightIndex = (currentImageIndex + 1) % imageViews.size();

        ImageView left = prepareImage(imageViews.get(leftIndex), 300, 200, 0.6);
        ImageView center = prepareImage(imageViews.get(centerIndex), 600, 400, 1.0);
        ImageView right = prepareImage(imageViews.get(rightIndex), 300, 200, 0.6);

        hbox.getChildren().addAll(left, center, right);
    }

    private void animateCarousel() {
        List<ImageView> newViews = new ArrayList<>();

        int nextCenterIndex = (currentImageIndex + 1) % imageViews.size();
        int newLeftIndex = currentImageIndex;
        int newRightIndex = (currentImageIndex + 2) % imageViews.size();

        ImageView left = prepareImage(imageViews.get(newLeftIndex), 300, 200, 0.6);
        ImageView center = prepareImage(imageViews.get(nextCenterIndex), 600, 400, 1.0);
        ImageView right = prepareImage(imageViews.get(newRightIndex), 300, 200, 0.6);

        newViews.add(left);
        newViews.add(center);
        newViews.add(right);

        for (int i = 0; i < 3; i++) {
            ImageView newImg = newViews.get(i);
            ImageView oldImg = (ImageView) hbox.getChildren().get(i);

            Timeline animation = new Timeline(
                    new KeyFrame(Duration.seconds(0),
                            new KeyValue(oldImg.fitWidthProperty(), oldImg.getFitWidth()),
                            new KeyValue(oldImg.fitHeightProperty(), oldImg.getFitHeight()),
                            new KeyValue(oldImg.opacityProperty(), oldImg.getOpacity())
                    ),
                    new KeyFrame(Duration.seconds(1.2),
                            new KeyValue(oldImg.fitWidthProperty(), newImg.getFitWidth(), Interpolator.EASE_BOTH),
                            new KeyValue(oldImg.fitHeightProperty(), newImg.getFitHeight(), Interpolator.EASE_BOTH),
                            new KeyValue(oldImg.opacityProperty(), newImg.getOpacity(), Interpolator.EASE_BOTH)
                    )
            );
            animation.play();
        }

        currentImageIndex = (currentImageIndex + 1) % imageViews.size();

        Timeline update = new Timeline(new KeyFrame(Duration.seconds(1.2), e -> updateCarousel()));
        update.play();
    }

    private ImageView prepareImage(ImageView original, double width, double height, double opacity) {
        ImageView img = new ImageView(original.getImage());
        img.setFitWidth(width);
        img.setFitHeight(height);
        img.setPreserveRatio(false);
        img.setOpacity(opacity);
        img.setEffect(new DropShadow(10, Color.GRAY));
        return img;
    }



  public GridPane createImageRows() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20,0,60,0));
        grid.setHgap(20);
        grid.setVgap(20);
        grid.setAlignment(Pos.CENTER);
        //grid.setEffect(new DropShadow(10, Color.GRAY));

        // 👇 Image paths array (inside resources folder)
        String[] imagePaths = {
            "/assets/images/feature2.jpg",
            "/assets/images/feature2.jpg",
            "/assets/images/feature3.jpeg",
            "/assets/images/feature3.jpeg",
            "/assets/images/feature2.jpg"
        };

        for (int i = 0; i < imagePaths.length; i++) {
            String title = "Feature " + (i + 1);
            String price = "₹" + (1999 + (i * 100));

            VBox card = createProductCard(title, imagePaths[i], price);
            grid.add(card, i, 0);  // placing in a single row
        }

        return grid;
    }

   private VBox createProductCard(String title, String imagePath, String price) {
    VBox card = new VBox();
    card.setPadding(new Insets(0));
    card.setAlignment(Pos.TOP_LEFT);
    card.setPrefWidth(230); // slightly increased
    card.setPrefHeight(260); // slightly increased

    card.setStyle("-fx-background-color: Transparent; -fx-background-radius: 10; " +
            "-fx-border-color: #f4f3f2ff;-fx-border-radius: 10; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0.2, 0, 2);");

    Image image;
    try {
        image = new Image(getClass().getResourceAsStream(imagePath), 230, 260, false, false);
        if (image.isError()) throw new Exception("Error loading image.");
    } catch (Exception e) {
        System.out.println("Failed to load image: " + imagePath);
        image = new Image("https://via.placeholder.com/200x260.png?text=No+Image");
    }

    ImageView imageView = new ImageView(image);
    imageView.setFitWidth(230);
    imageView.setFitHeight(260);
    imageView.setPreserveRatio(false);

    Rectangle clip = new Rectangle(230, 260);
    clip.setArcWidth(20); // adjust to match border radius
    clip.setArcHeight(20);
    imageView.setClip(clip);

    // Title and price over image
    Text titleText = new Text(title);
    titleText.setFill(Color.WHITE);
    titleText.setFont(Font.font("Arial", 14));
    titleText.setStyle("-fx-font-weight: bold;");

    Text priceText = new Text(price);
    priceText.setFill(Color.WHITE);
    priceText.setFont(Font.font("Arial", 16));
    priceText.setStyle("-fx-font-weight: bold;");

    VBox textOverlay = new VBox(5, titleText, priceText);
    textOverlay.setAlignment(Pos.BOTTOM_LEFT);
    textOverlay.setPadding(new Insets(0, 0, 10, 10));

    StackPane imageStack = new StackPane(imageView, textOverlay);
    imageStack.setPrefSize(230, 260);
    imageStack.setStyle("-fx-background-radius: 10;");

    card.getChildren().add(imageStack);
    return card;
}


private VBox createImageGrid(int itemsPerRow, int totalRows) {
    VBox vbox = new VBox(20);
    vbox.setPadding(new Insets(20, 0, 40, 0));
    vbox.setAlignment(Pos.CENTER);

    String[] imagePaths = {
        "/assets/images/zodiac1.png", "/assets/images/zodiac2.png",
        "/assets/images/zodiac3.png", "/assets/images/zodiac4.png",
        "/assets/images/zodiac5.png", "/assets/images/zodiac6.png",
        "/assets/images/zodiac7.png", "/assets/images/zodiac8.png",
        "/assets/images/zodiac9.png", "/assets/images/zodiac10.png",
        "/assets/images/zodiac11.png", "/assets/images/zodiac12.png"
    };

    int count = 0;
    for (int row = 0; row < totalRows; row++) {
        HBox hbox = new HBox(15);
        hbox.setAlignment(Pos.CENTER);

        for (int i = 0; i < itemsPerRow; i++) {
            if (count >= imagePaths.length) break;

            VBox itemBox = new VBox(5);
            itemBox.setAlignment(Pos.CENTER);
            itemBox.setPadding(new Insets(10));
            itemBox.setStyle("-fx-background-color: transparent; -fx-background-radius: 15;");

            // Load image
            Image image;
            try {
                image = new Image(getClass().getResourceAsStream(imagePaths[count]), 100, 100, true, true);
            } catch (Exception e) {
                System.out.println("Failed to load: " + imagePaths[count]);
                image = new Image("https://via.placeholder.com/100.png?text=Image");
            }

            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(100);
            imageView.setFitHeight(100);
            imageView.setPreserveRatio(true);

            Text label = new Text("Planet " + (count + 1));
            label.setFill(Color.WHITE);

            // Hover effect
            itemBox.setOnMouseEntered(event -> {
                itemBox.setStyle("-fx-background-color: linear-gradient(to bottom right, #4A00E0, #8E2DE2); -fx-background-radius: 15;");
            });

            itemBox.setOnMouseExited(event -> {
                itemBox.setStyle("-fx-background-color: transparent; -fx-background-radius: 15;");
            });

            // Click event to show popup on left of the clicked image
            int planetIndex = count;
            itemBox.setOnMouseClicked(event -> {
                double screenX = event.getScreenX();
                double screenY = event.getScreenY();
                showPopupLeft("Planet " + (planetIndex + 1), screenX, screenY);
            });

            itemBox.getChildren().addAll(imageView, label);
            hbox.getChildren().add(itemBox);
            count++;
        }
        vbox.getChildren().add(hbox);
    }

    return vbox;
}

private void showPopupLeft(String planetName, double screenX, double screenY) {
    Stage popup = new Stage();
    popup.initModality(Modality.APPLICATION_MODAL);
    popup.initStyle(StageStyle.TRANSPARENT); // Transparent window for rounded corners

    // ✕ Close Label
    Label closeLabel = new Label("✕");
    closeLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18; -fx-font-weight: bold;");
    closeLabel.setOnMouseClicked(e -> popup.close());
    closeLabel.setCursor(Cursor.HAND);

    StackPane closePane = new StackPane(closeLabel);
    closePane.setAlignment(Pos.TOP_RIGHT);
    closePane.setPadding(new Insets(5, 10, 0, 0)); // small padding to keep it close to the edge

    Label infoLabel = new Label(
        "Here is some information about " + planetName + ":\n\n"
        + "• Represents traits and personality.\n"
        + "• Connected to planetary movement.\n"
        + "• Influences zodiac sign characteristics.\n"
        + "• Used for predictions in astrology...."
    );
    infoLabel.setWrapText(true);
    infoLabel.setStyle("-fx-font-size: 14; -fx-text-fill: #ffffff;");

    VBox contentBox = new VBox(10); // spacing between cross and label
    contentBox.setAlignment(Pos.TOP_LEFT);
    contentBox.setPadding(new Insets(10, 20, 20, 20)); // inner content padding
    contentBox.setStyle(
        "-fx-background-color: linear-gradient(to bottom right, #4A00E0, #8E2DE2);" +
        "-fx-background-radius: 25;" +
        "-fx-border-radius: 25;"
    );
    contentBox.setEffect(new DropShadow(10, Color.rgb(0, 0, 0, 0.25)));

    contentBox.getChildren().addAll(closePane, infoLabel);

    StackPane root = new StackPane(contentBox);
    root.setStyle("-fx-background-color: rgba(0, 0, 0, 0.0);"); // make outer layer fully transparent

    // Close popup on clicking outside the popup area
    root.setOnMouseClicked(e -> {
        if (!contentBox.contains(e.getX() - contentBox.getLayoutX(), e.getY() - contentBox.getLayoutY())) {
            popup.close();
        }
    });

    Scene scene = new Scene(root, 320, 250);
    scene.setFill(Color.TRANSPARENT);
    popup.setScene(scene);

    // Position the popup
    Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
    double popupWidth = 320;
    double popupHeight = 250;
    double centerX = screenBounds.getMinX() + (screenBounds.getWidth() - popupWidth) / 2;
    double centerY = screenBounds.getMinY() + (screenBounds.getHeight() - popupHeight) / 2;

    popup.setX(centerX);
    popup.setY(centerY);

    popup.show();
}









    private HBox createCircularImage() {
        HBox hbox = new HBox(35); // reduced spacing
        hbox.setAlignment(Pos.CENTER);
        hbox.setPadding(new Insets(40,0,40,0));

        String[] circularImagePaths = {
                "assets/images/girl1.jpeg",
                "assets/images/girl2.jpeg",
                "assets/images/girl3.jpeg",
                "assets/images/girl4.jpeg",
                "assets/images/girl5.jpeg"
        };

        for (String path : circularImagePaths) {
            ImageView imageView = createCircularImage(path, 200); // reduced size
            hbox.getChildren().add(imageView);
        }

        Timeline animation = new Timeline();
        ObservableList<Node> children = hbox.getChildren();
        Duration delayBetween = Duration.seconds(1.5);
        Duration glowDuration = Duration.seconds(0.5);

        for (int i = 0; i < children.size(); i++) {
            Node node = children.get(i);
            DropShadow glow = new DropShadow(30, Color.GOLD);
            glow.setSpread(0.6);

            KeyFrame startFrame = new KeyFrame(
                    delayBetween.multiply(i),
                    e -> {
                        node.setEffect(glow);
                        ScaleTransition scaleUp = new ScaleTransition(glowDuration, node);
                        scaleUp.setToX(1.2);
                        scaleUp.setToY(1.2);
                        scaleUp.play();
                    }
            );

            KeyFrame endFrame = new KeyFrame(
                    delayBetween.multiply(i + 1),
                    e -> {
                        node.setEffect(null);
                        ScaleTransition scaleDown = new ScaleTransition(glowDuration, node);
                        scaleDown.setToX(1.0);
                        scaleDown.setToY(1.0);
                        scaleDown.play();
                    }
            );

            animation.getKeyFrames().addAll(startFrame, endFrame);
        }

        animation.setCycleCount(Animation.INDEFINITE);
        animation.play();

        return hbox;
    }

    private ImageView createCircularImage(String path, double diameter) {
        Image image = new Image(path, diameter, diameter, false, true);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(diameter);
        imageView.setFitHeight(diameter);
        imageView.setPreserveRatio(false);

        Circle clip = new Circle(diameter / 2, diameter / 2, diameter / 2);
        imageView.setClip(clip);

        SnapshotParameters parameters = new SnapshotParameters();
        parameters.setFill(Color.TRANSPARENT);
        WritableImage clippedImage = imageView.snapshot(parameters, null);

        imageView.setClip(null);
        imageView.setImage(clippedImage);

        return imageView;
    }





    private VBox createReviewSection() {
    VBox wrapper = new VBox(15);
    wrapper.setPadding(new Insets(20,0,40,0));
    wrapper.setStyle("-fx-background-color: rgba(255,255,255,0.08);");

    Label title = new Label("Guest Reviews");
    title.setFont(Font.font("Arial", 24));

    HBox cardContainer = new HBox(20);
    cardContainer.setPadding(new Insets(20));
    cardContainer.setAlignment(Pos.CENTER_LEFT);
    //cardContainer.setStyle("-fx-background:Transparent");

    String[][] reviews = {
            {"Rohan", "2 weeks ago", "We had a wonderful time at Ranjan place. The location was great, the apartment was clean and comfortable, and the host was fantastic."},
            {"Anita", "3 weeks ago", "The host was responsive and the neighborhood was peaceful. We felt very safe and relaxed throughout our stay."},
            {"Sagar", "1 month ago", "Perfect for a weekend getaway! The property was beautiful, well-maintained, and exactly as described."},
            {"Neha", "5 days ago", "The place had a great view and was very clean. The host gave us some great local food tips too."},
            {"Amit", "1 week ago", "Amazing location, walking distance to everything. Would definitely book again."},
            {"Priya", "4 days ago", "Spacious and cozy interior, we enjoyed our stay thoroughly."},
            {"Rahul", "6 days ago", "Smooth check-in, friendly host, and very hygienic rooms."},
            {"Sneha", "2 weeks ago", "Excellent value for money and close to transport options."}
    };

    for (String[] review : reviews) {
        VBox card = createReviewCard(review[0], review[1], review[2]);
        cardContainer.getChildren().add(card);
    }

    ScrollPane scrollPane = new ScrollPane(cardContainer);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
    scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    scrollPane.setFitToHeight(true);
    // scrollPane.setStyle("-fx-background-color: transparent; -fx-background:Transparent");
    scrollPane.setStyle(
    "-fx-background-color: transparent;" +
    "-fx-background-insets: 0;" +
    "-fx-padding: 0;" +
    "-fx-hbar-policy: never;" + // just for extra assurance
    "-fx-border-color: transparent;" +
    "-fx-control-inner-background: transparent;"+
    "-fx-background-color: rgba(255,255,255,0.08);"
    //"-fx-background:Transparent"
);

    scrollPane.setPannable(true);

    wrapper.getChildren().addAll( title,scrollPane);
    return wrapper;
}

// private VBox createReviewCard(String name, String timeAgo, String message) {
//     VBox card = new VBox(10);
//     card.setPadding(new Insets(20));
//     card.setPrefWidth(300);
//     card.setPrefHeight(220);
//     card.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 2, 2);");

//     Circle avatar = new Circle(20, Color.DARKSLATEBLUE);
//     Label avatarLabel = new Label(name.substring(0, 1).toUpperCase());
//     avatarLabel.setTextFill(Color.WHITE);
//     avatarLabel.setFont(Font.font(16));
//     StackPane avatarPane = new StackPane(avatar, avatarLabel);

//     VBox userInfo = new VBox(
//             new Label(name),
//             new Label("New to Airbnb · " + timeAgo)
//     );
//     userInfo.setStyle("-fx-font-size: 11; -fx-text-fill: gray;");

//     HBox header = new HBox(10, avatarPane, userInfo);
//     header.setAlignment(Pos.CENTER_LEFT);

//     Label stars = new Label("\u2605\u2605\u2605\u2605\u2605");
//     stars.setTextFill(Color.GOLDENROD);
//     stars.setStyle("-fx-font-size: 14px;");

//     Label reviewText = new Label(message);
//     reviewText.setWrapText(true);
//     reviewText.setStyle("-fx-font-size: 13px;");

//     Label showMore = new Label("Show more");
//     showMore.setTextFill(Color.BLUE);
//     showMore.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");

//     card.getChildren().addAll(header, stars, reviewText, showMore);
//     return card;
// }

private VBox createReviewCard(String name, String timeAgo, String message) {
    VBox card = new VBox(10);
    card.setPadding(new Insets(15));
    card.setPrefWidth(320);
    card.setMinHeight(200);
    card.setMaxWidth(320);
    
    // Gradient background with subtle colors
    card.setStyle("-fx-background-color: linear-gradient(to bottom right, #f8f9fa, #e9ecef);" +
            "-fx-background-radius: 12;" +
            "-fx-border-radius: 12;" +
            "-fx-border-color: rgba(0,0,0,0.05);" +
            "-fx-border-width: 1;" +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 10, 0, 0, 2);");
    
    // Add hover effect
    card.setOnMouseEntered(e -> card.setEffect(new DropShadow(10, Color.rgb(0, 0, 0, 0.2))));
    card.setOnMouseExited(e -> card.setEffect(new DropShadow(5, Color.rgb(0, 0, 0, 0.1))));

    // Create avatar with random color based on name
    Color avatarColor = Color.hsb(name.hashCode() % 360, 0.5, 0.8);
    Circle avatar = new Circle(24);
    avatar.setFill(avatarColor);
    
    Label avatarLabel = new Label(name.substring(0, 1).toUpperCase());
    avatarLabel.setTextFill(Color.WHITE);
    avatarLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
    StackPane avatarPane = new StackPane(avatar, avatarLabel);
    avatarPane.setAlignment(Pos.CENTER);

    // User info with better typography
    Label nameLabel = new Label(name);
    nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
    
    Label timeLabel = new Label("New to Airbnb · " + timeAgo);
    timeLabel.setFont(Font.font("Arial", 11));
    timeLabel.setTextFill(Color.GRAY);
    
    VBox userInfo = new VBox(2, nameLabel, timeLabel);
    userInfo.setAlignment(Pos.CENTER_LEFT);

    // Header with avatar and user info
    HBox header = new HBox(12, avatarPane, userInfo);
    header.setAlignment(Pos.CENTER_LEFT);

    // Star rating with better styling
    Label stars = new Label("★★★★★");
    stars.setFont(Font.font(16));
    stars.setTextFill(Color.GOLD);
    stars.setStyle("-fx-text-fill: linear-gradient(to right, #FFD700, #FFA500);");

    // Review text with proper line spacing
    Text reviewText = new Text(message);
    reviewText.setWrappingWidth(280);
    reviewText.setFont(Font.font("Arial", 13));
    reviewText.setLineSpacing(1.2);
    
    // Create a container for the text to properly handle height
    StackPane textContainer = new StackPane(reviewText);
    textContainer.setAlignment(Pos.TOP_LEFT);
    textContainer.setMaxHeight(60); // Initial height for 3 lines
    textContainer.setPrefHeight(60);
    
    // Calculate if we need the "Show more" button
    Text tempText = new Text(message);
    tempText.setFont(Font.font("Arial", 13));
    tempText.setWrappingWidth(280);
    boolean needsMoreButton = tempText.getLayoutBounds().getHeight() > 60;

    // Show more/less toggle
    Label toggleText = new Label(needsMoreButton ? "Show more" : "");
    toggleText.setTextFill(Color.web("#0066cc"));
    toggleText.setFont(Font.font("Arial", FontWeight.BOLD, 12));
    toggleText.setCursor(Cursor.HAND);
    toggleText.setPadding(new Insets(5, 0, 0, 0));
    
    AtomicBoolean expanded = new AtomicBoolean(false);
    if (needsMoreButton) {
        toggleText.setOnMouseClicked(e -> {
            if (expanded.get()) {
                textContainer.setMaxHeight(60);
                toggleText.setText("Show more");
            } else {
                textContainer.setMaxHeight(Double.MAX_VALUE);
                toggleText.setText("Show less");
            }
            expanded.set(!expanded.get());
        });
    }

    // Add all components to card
    card.getChildren().addAll(header, stars, textContainer);
    if (needsMoreButton) {
        card.getChildren().add(toggleText);
    }
    card.setAlignment(Pos.TOP_LEFT);
    
    return card;
}


private VBox createFooter() {
    VBox footer = new VBox(20);
    footer.setPadding(new Insets(30));
    //footer.setStyle("-fx-background-color: linear-gradient(to right, #004e92, #000428);");
    footer.setStyle("-fx-background-color: rgba(255, 255, 255, 0.08);");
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
