package com.project.view;

import javafx.animation.*;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.*;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Modality;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class HomeView  {
    // Stage p2Stage;
    // Scene p2Scene;
    // public void setScene(Scene scene){
    //     this.p2Scene=scene;
    // }
    // public void setStage(Stage stage){
    //     this.p2Stage=stage;
    // }
    private final List<ImageView> imageViews = new ArrayList<>();
    private final HBox hbox = new HBox(30);
    private int currentImageIndex = 0;
    private Stage activePopup = null; 
    //private static final String BACKGROUND_IMAGE = "assets/images/Homebackground.jpg";
    public Stage createHomeView(Stage primaryStage) {
        

        Image backgroundImage = new Image("assets\\images\\HomeBackgroundNew.png");
        ImageView backgroundImageView = new ImageView(backgroundImage);
        backgroundImageView.setFitWidth(1290);
        backgroundImageView.setPreserveRatio(false);
        backgroundImageView.setFitHeight(650);

        CarouselView carousel = new CarouselView();
        VBox carouselRoot = carousel.createCarousel();

        HBox adminContainer = new HBox();
adminContainer.setPadding(new Insets(5, 40, 5, 40)); // Top & Right padding
adminContainer.setAlignment(Pos.CENTER_RIGHT);

Button adminButton = new Button("Admin Dashboard");
adminButton.setStyle("-fx-background-color: goldenrod; -fx-text-fill: white; -fx-font-weight: bold;");
adminButton.setOnAction(e -> {
    Stage currentStage = (Stage) adminButton.getScene().getWindow();
    AdminpanelView adminpanel = new AdminpanelView();
    adminpanel.adminpanelView(currentStage);
});

adminButton.setVisible(SessionContext.isAdmin); // show only for admin
adminContainer.getChildren().add(adminButton);

        
        VBox container = new VBox();
        container.getChildren().addAll(createNavbar(),adminContainer,carouselRoot,createImageRows(), createImageGrid(6,2),createZodiacInfoSection(), createCircularImage() ,createReviewSection(), createFooter());
       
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
        
        return primaryStage;
        
    }





    

    private HBox createNavbar() {
    HBox navbar = new HBox();
    navbar.setSpacing(30);
    navbar.setAlignment(Pos.CENTER);
    navbar.setStyle("-fx-background-color: transparent;");
    navbar.setPrefWidth(Double.MAX_VALUE);
    navbar.setPadding(new Insets(20, 40, 40, 40));

    // Logo and Text Group
    ImageView logo = createCircularImage("assets/images/Homelogo.jpg", 40);
    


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

    ImageView searchIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/54/54481.png"));
    searchIcon.setFitWidth(20);
    searchIcon.setFitHeight(20);

    TextField searchBar = new TextField();
    searchBar.setPromptText("Search...");
    searchBar.setPrefWidth(400);
    searchBar.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

    searchBox.getChildren().addAll(searchIcon, searchBar);

    ImageView profileImage = createCircularImage("/assets/images/profileIcon.png", 40);

// Optional: show hand cursor when hovering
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
    
    

    

    Circle whiteBorder = new Circle(20); // same as image radius
    whiteBorder.setFill(Color.TRANSPARENT);
    whiteBorder.setStroke(Color.GOLDENROD);
    whiteBorder.setStrokeWidth(3);

    // Calculator Icon (white)
    ImageView calculatorIcon = new ImageView(new Image("assets/images/GoldenCalculator.png"));
calculatorIcon.setFitWidth(30);
calculatorIcon.setFitHeight(30);

// Add click event
 calculatorIcon.setOnMouseClicked(event -> {
    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    MulyankCalculatorPage calculator = new MulyankCalculatorPage();
    calculator.calculatorMethod(stage);
});


    // Optional: slight padding/margin if needed
    StackPane calculatorStack = new StackPane(calculatorIcon);
    calculatorStack.setPadding(new Insets(0, 10, 0, 0)); // right padding for spacing

//     Button adminButton = new Button("Admin Dashboard");
//     adminButton.setStyle("-fx-background-color: goldenrod; -fx-text-fill: white; -fx-font-weight: bold;");
//     adminButton.setOnAction(e -> {
//     // Navigate to admin panel
//     System.out.println("Admin button clicked");
//     Stage currentStage = (Stage) adminButton.getScene().getWindow();
//     AdminpanelView adminpanel= new AdminpanelView();
//     adminpanel.adminpanelView(currentStage);

// });

// adminButton.setVisible(SessionContext.isAdmin);

    // About Us Button
    Button aboutUsButton = new Button("About Us");
    aboutUsButton.setStyle("-fx-background-color: transparent; -fx-text-fill: GOLDENROD; -fx-font-size: 14px; -fx-font-weight: bold;");
    aboutUsButton.setPadding(new Insets(5, 10, 5, 10));
    aboutUsButton.setOnAction(e -> {
    Stage currentStage = (Stage) aboutUsButton.getScene().getWindow();
    AboutUs aboutUsPage = new AboutUs();
    aboutUsPage.aboutus(currentStage);
});


    StackPane profile = new StackPane();
    profile.getChildren().addAll(whiteBorder, profileImage);

    // Spacers
    Region spacerLeft = new Region();
    Region spacerRight = new Region();
    HBox.setHgrow(spacerLeft, Priority.ALWAYS);
    HBox.setHgrow(spacerRight, Priority.ALWAYS);

    navbar.getChildren().addAll(logoTextBox, spacerLeft, searchBox, spacerRight,aboutUsButton, calculatorStack, profile);
    return navbar;
}

public ImageView createCircularImage1(String path, double radius) {
    InputStream stream = getClass().getResourceAsStream(path);
    if (stream == null) {
        System.out.println("❌ Image not found at: " + path); // Debug output
        return new ImageView(); // Return empty ImageView to prevent crash
    }

    Image image = new Image(stream);
    ImageView imageView = new ImageView(image);
    imageView.setFitWidth(radius * 2);
    imageView.setFitHeight(radius * 2);

    Circle clip = new Circle(radius, radius, radius);
    imageView.setClip(clip);

    return imageView;
}


     public class CarouselView {

    private final HBox hbox = new HBox();
    private final List<ImageView> carouselImages = new ArrayList<>();
    private int currentImageIndex = 0;

    public VBox createCarousel() {
        VBox root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(0, 0, 40, 0));

        hbox.setAlignment(Pos.CENTER);
        hbox.setPrefHeight(500);
        hbox.setMaxWidth(1300);
        hbox.setClip(new Rectangle(1300, 500));
        hbox.setSpacing(20);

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
            carouselImages.add(imageView);
        }

        updateCarousel();
        startAutoScroll();

        root.getChildren().add(hbox);
        return root;
    }

    private void updateCarousel() {
    hbox.getChildren().clear();

    int leftIndex = (currentImageIndex - 1 + carouselImages.size()) % carouselImages.size();
    int centerIndex = currentImageIndex;
    int rightIndex = (currentImageIndex + 1) % carouselImages.size();

    ImageView left = prepareImage(carouselImages.get(leftIndex), 300, 200, 0.6);
    ImageView center = prepareImage(carouselImages.get(centerIndex), 600, 400, 1.0);
    ImageView right = prepareImage(carouselImages.get(rightIndex), 300, 200, 0.6);

    hbox.getChildren().addAll(left, center, right);
    hbox.setSpacing(20);
    hbox.setAlignment(Pos.CENTER);
}


    private void animateCarousel() {
    if (hbox.getChildren().size() < 3) return;

    ImageView leftView = (ImageView) hbox.getChildren().get(0);
    ImageView centerView = (ImageView) hbox.getChildren().get(1);
    ImageView rightView = (ImageView) hbox.getChildren().get(2);

    // Calculate X distances (must match your HBox spacing and layout)
    double moveDistance = 320; // width + spacing

    // Animations
    Timeline animation = new Timeline(
        // Center -> Left
        new KeyFrame(Duration.seconds(0),
            new KeyValue(centerView.translateXProperty(), 0),
            new KeyValue(centerView.fitWidthProperty(), 600),
            new KeyValue(centerView.fitHeightProperty(), 400),
            new KeyValue(centerView.opacityProperty(), 1.0)
        ),
        new KeyFrame(Duration.seconds(1),
            new KeyValue(centerView.translateXProperty(), -moveDistance),
            new KeyValue(centerView.fitWidthProperty(), 300),
            new KeyValue(centerView.fitHeightProperty(), 200),
            new KeyValue(centerView.opacityProperty(), 0.6)
        ),

        // Right -> Center
        new KeyFrame(Duration.seconds(0),
            new KeyValue(rightView.translateXProperty(), 0),
            new KeyValue(rightView.fitWidthProperty(), 300),
            new KeyValue(rightView.fitHeightProperty(), 200),
            new KeyValue(rightView.opacityProperty(), 0.6)
        ),
        new KeyFrame(Duration.seconds(1),
            new KeyValue(rightView.translateXProperty(), -moveDistance),
            new KeyValue(rightView.fitWidthProperty(), 600),
            new KeyValue(rightView.fitHeightProperty(), 400),
            new KeyValue(rightView.opacityProperty(), 1.0)
        ),
        

        // Left -> remove (optional fade out or reset)
        new KeyFrame(Duration.seconds(1),
            new KeyValue(leftView.opacityProperty(), 0.0)
        ),
        new KeyFrame(Duration.seconds(0),
        new KeyValue(rightView.opacityProperty(),0.0)
        )
    );

    animation.setOnFinished(e -> {
        currentImageIndex = (currentImageIndex + 1) % carouselImages.size();
        updateCarousel();
    });

    animation.play();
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


    private void startAutoScroll() {
        Timeline autoScroll = new Timeline(
                new KeyFrame(Duration.seconds(3), e -> animateCarousel())
        );
        autoScroll.setCycleCount(Animation.INDEFINITE);
        autoScroll.play();
    }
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
            "/assets/images/StoneFinal.jpg",
            "/assets/images/Talk_with_astrology.jpg",
            "/assets/images/Kundli_Reading.jpg",
            "/assets/images/AstrolearningHub.jpeg",
            "/assets/images/careerGuidiance.jpg"
        };

        String[] titles = {
        "Gemstones",
        "Talk with Astrologer",
        "Kundli Prediction",
        "Astrolearning Hub",
        "Career Guidiance"
    };

    
    // Corresponding prices
    

    for (int i = 0; i < imagePaths.length; i++) {
        VBox card = createProductCard(titles[i], imagePaths[i]);
        grid.add(card, i, 0);
        card.setOpacity(0);
    TranslateTransition slide = new TranslateTransition(Duration.seconds(0.6), card);
    slide.setFromY(30);
    slide.setToY(0);
    slide.setInterpolator(Interpolator.EASE_OUT);

    FadeTransition fade = new FadeTransition(Duration.seconds(0.6), card);
    fade.setFromValue(0);
    fade.setToValue(1);

    slide.setDelay(Duration.millis(i * 150));
    fade.setDelay(Duration.millis(i * 150));

    ParallelTransition animation = new ParallelTransition(slide, fade);
    animation.play();
    }

    return grid;

    }

   private VBox createProductCard(String title, String imagePath) {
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

    // Create image view
ImageView imageView = new ImageView(image);
imageView.setFitWidth(230);
imageView.setFitHeight(260);
imageView.setPreserveRatio(false);

// Rounded clipping
Rectangle clip = new Rectangle(230, 260);
clip.setArcWidth(20);
clip.setArcHeight(20);
imageView.setClip(clip);


imageView.setOnMouseClicked(e -> {
    System.out.println("Clicked on: " + title);

   if (title.equals("Gemstones")) {
        try {
            Stage currentStage = (Stage) imageView.getScene().getWindow();  // get the current window
            StonePage stonePage = new StonePage();
            stonePage.stonePage(currentStage);  // navigate to new page in same window
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    else if(title.equals("Talk with Astrologer")){
        try {
            Stage currentStage = (Stage) imageView.getScene().getWindow();  // get the current window
            TalkWithAstro t1 = new TalkWithAstro();
           t1.talkWithAstro(currentStage);// navigate to new page in same window
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }
    else if(title.equals("Kundli Prediction")){
       try {
            Stage currentStage = (Stage) imageView.getScene().getWindow();  // get the current window
           KundliReadingApp kundliPage = new KundliReadingApp();
            kundliPage.kundliReading(currentStage);// navigate to new page in same window
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }
     else if(title.equals("Astrolearning Hub")){
       try {
            Stage currentStage = (Stage) imageView.getScene().getWindow();  // get the current window
           AstroLearningHub a1=new AstroLearningHub();
           a1.astroLearningHub(currentStage);// navigate to new page in same window
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }
    else if(title.equals("Career Guidiance")){
       try {
            Stage currentStage = (Stage) imageView.getScene().getWindow();  // get the current window
            CareerSuggestionPage c1=new CareerSuggestionPage();
           c1.careerSuggestionPage(currentStage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    // You can add similar conditions for other titles later
});


// Card with only image (has border)
VBox imageCard = new VBox(imageView);
imageCard.setAlignment(Pos.CENTER);
imageCard.setPrefSize(230, 260);
imageCard.setStyle("-fx-background-color: Transparent; -fx-background-radius: 10; " +
        "-fx-border-color: #f4f3f2ff; -fx-border-radius: 10; " +
        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0.2, 0, 2);");

// Title text shown *below the card*
Text titleText = new Text(title);
titleText.setFill(Color.web("white"));  // Dark brown
titleText.setFont(Font.font("Serif", FontPosture.REGULAR, 16));
titleText.setTextAlignment(TextAlignment.CENTER);

// Outer VBox holds card and title (title outside border)
VBox cardWithTitle = new VBox(8, imageCard, titleText);
// Your original lines

cardWithTitle.setAlignment(Pos.TOP_CENTER);
cardWithTitle.setPadding(new Insets(0));
cardWithTitle.setPrefWidth(230);

// 🔽 Paste below this







cardWithTitle.setAlignment(Pos.TOP_CENTER);
cardWithTitle.setPadding(new Insets(0));
cardWithTitle.setPrefWidth(230);













return cardWithTitle;

}


// private Node createAnimatedLabel() {
//     Label animatedLabel = new Label("✨ Features ✨");
//     animatedLabel.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 28));
//     animatedLabel.setTextFill(Color.GOLD);

//     // Floating animation (up and down)
//     TranslateTransition floatUpDown = new TranslateTransition(Duration.seconds(2), animatedLabel);
//     floatUpDown.setFromY(0);
//     floatUpDown.setToY(-12);
//     floatUpDown.setCycleCount(Animation.INDEFINITE);
//     floatUpDown.setAutoReverse(true);
//     floatUpDown.play();

//     // Center it using HBox
//     HBox labelBox = new HBox(animatedLabel);
//     labelBox.setAlignment(Pos.CENTER);

//     return labelBox;
// }









private VBox createImageGrid(int itemsPerRow, int totalRows) {

Label animatedLabel = new Label("🔮 Explore Zodiac Signs");
animatedLabel.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 28));
animatedLabel.setTextFill(Color.web("GOLD")); // Golden color
animatedLabel.setAlignment(Pos.CENTER);

TranslateTransition bounce = new TranslateTransition(Duration.seconds(1), animatedLabel);
bounce.setFromY(0);
bounce.setToY(-10);
bounce.setAutoReverse(true);
bounce.setCycleCount(Animation.INDEFINITE);
bounce.play();

VBox vbox = new VBox(30);
vbox.setPadding(new Insets(30, 0, 40, 0));
vbox.setAlignment(Pos.CENTER);
vbox.getChildren().add(animatedLabel); // Adds the heading

// rest of your zodiac grid code...


    String[] imagePaths = {
        "/assets/images/zodiac1.png", "/assets/images/zodiac2.png",
        "/assets/images/zodiac3.png", "/assets/images/zodiac4.png",
        "/assets/images/zodiac5.png", "/assets/images/zodiac6.png",
        "/assets/images/zodiac7.png", "/assets/images/zodiac8.png",
        "/assets/images/zodiac9.png", "/assets/images/zodiac10.png",
        "/assets/images/zodiac11.png", "/assets/images/zodiac12.png"
    };

    String[] zodiacNames = {
        "Aries ♈", "Taurus ♉",
        "Gemini ♊", "Cancer ♋",
        "Leo ♌", "Virgo ♍",
        "Libra ♎", "Scorpio ♏",
        "Sagittarius ♐", "Capricorn ♑",
        "Aquarius ♒", "Pisces ♓"
    };

    String[] traits = {
        "Courageous, Determined, Passionate", "Reliable, Patient, Devoted",
        "Adaptable, Curious, Affectionate", "Intuitive, Loyal, Emotional",
        "Confident, Creative, Passionate", "Analytical, Kind, Practical",
        "Sociable, Artistic, Diplomatic", "Resourceful, Brave, Passionate",
        "Optimistic, Adventurous, Honest", "Disciplined, Responsible, Ambitious",
        "Innovative, Independent, Humanitarian", "Compassionate, Artistic, Empathetic"
    };

    String[] qualities = {
        "Fire, Yang, Cardinal", "Earth, Yin, Fixed",
        "Air, Yang, Mutable", "Water, Yin, Cardinal",
        "Fire, Yang, Fixed", "Earth, Yin, Mutable",
        "Air, Yang, Cardinal", "Water, Yin, Fixed",
        "Fire, Yang, Mutable", "Earth, Yin, Cardinal",
        "Air, Yang, Fixed", "Water, Yin, Mutable"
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

            Text label = new Text(zodiacNames[count]);
            label.setFill(Color.WHITE);

            // Hover effect
            itemBox.setOnMouseEntered(event -> {
                itemBox.setStyle("-fx-background-color: linear-gradient(to bottom right, #e79110ff, #f9d14fff); -fx-background-radius: 15;");
            });

            itemBox.setOnMouseExited(event -> {
                itemBox.setStyle("-fx-background-color: transparent; -fx-background-radius: 15;");
            });

            int zodiacIndex = count;
            itemBox.setOnMouseClicked(event -> {
                double screenX = event.getScreenX();
                double screenY = event.getScreenY();
                showPopupLeft(zodiacNames[zodiacIndex], traits[zodiacIndex], qualities[zodiacIndex], screenX, screenY);
            });

            itemBox.getChildren().addAll(imageView, label);
            hbox.getChildren().add(itemBox);
            count++;
        }
        vbox.getChildren().add(hbox);
    }

    return vbox;
}

private void showPopupLeft(String zodiacName, String traits, String qualities, double screenX, double screenY) {
    Stage popup = new Stage();
    popup.initModality(Modality.APPLICATION_MODAL);
    popup.initStyle(StageStyle.TRANSPARENT);

    Label closeLabel = new Label("✕");
    closeLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18; -fx-font-weight: bold;");
    closeLabel.setOnMouseClicked(e -> popup.close());
    closeLabel.setCursor(Cursor.HAND);

    StackPane closePane = new StackPane(closeLabel);
    closePane.setAlignment(Pos.TOP_RIGHT);
    closePane.setPadding(new Insets(5, 10, 0, 0));

    Label nameLabel = new Label(zodiacName);
    nameLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: white;");

    Label traitsLabel = new Label("Traits");
    traitsLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold; -fx-text-fill: white;");

    Label traitsText = new Label(traits);
    traitsText.setStyle("-fx-font-size: 14; -fx-text-fill: white;");

    Label qualityLabel = new Label("Qualities");
    qualityLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold; -fx-text-fill: white;");

    Label qualityText = new Label(qualities);
    qualityText.setStyle("-fx-font-size: 14; -fx-text-fill: white;");

    VBox contentBox = new VBox(10);
    contentBox.setAlignment(Pos.TOP_LEFT);
    contentBox.setPadding(new Insets(10, 20, 20, 20));
    contentBox.setStyle(
        "-fx-background-color: linear-gradient(to bottom right,  #e79110ff, #f9d14fff);" +
        "-fx-background-radius: 25;" +
        "-fx-border-radius: 25;"
    );
    contentBox.setEffect(new DropShadow(10, Color.rgb(0, 0, 0, 0.25)));

    contentBox.getChildren().addAll(closePane, nameLabel, traitsLabel, traitsText, qualityLabel, qualityText);

    StackPane root = new StackPane(contentBox);
    root.setStyle("-fx-background-color: rgba(0, 0, 0, 0.0);");

    root.setOnMouseClicked(e -> {
        if (!contentBox.contains(e.getX() - contentBox.getLayoutX(), e.getY() - contentBox.getLayoutY())) {
            popup.close();
        }
    });

    Scene scene = new Scene(root, 320, 250);
    scene.setFill(Color.TRANSPARENT);
    popup.setScene(scene);

    Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
    double popupWidth = 320;
    double popupHeight = 250;
    double centerX = screenBounds.getMinX() + (screenBounds.getWidth() - popupWidth) / 2;
    double centerY = screenBounds.getMinY() + (screenBounds.getHeight() - popupHeight) / 2;

    popup.setX(centerX);
    popup.setY(centerY);

    popup.show();
}




public HBox createZodiacInfoSection() {
    // RIGHT SIDE (Info content)
    Label title = new Label("Why Astrology");
    title.setFont(Font.font("Georgia", FontWeight.BOLD, 26));
    title.setTextFill(Color.web("GOLD")); // Orange title


    Label questionMark = new Label("?");
questionMark.setFont(Font.font("Georgia", FontWeight.EXTRA_BOLD, 28));
questionMark.setTextFill(Color.GOLD);

// Animation: Rotating question mark
RotateTransition rotate = new RotateTransition(Duration.seconds(2), questionMark);
rotate.setByAngle(360);
rotate.setCycleCount(Animation.INDEFINITE);
rotate.setInterpolator(Interpolator.LINEAR);
rotate.play();

// HBox to combine title and question mark
HBox titleBox = new HBox(10, title, questionMark);
titleBox.setAlignment(Pos.CENTER_LEFT);


    Label subtitle = new Label("Where the stars align, your story begins!");
    subtitle.setFont(Font.font("Georgia", FontWeight.SEMI_BOLD, 18));
    subtitle.setTextFill(Color.web("#816e38ff"));
    subtitle.setPadding(new Insets(0,0,10,0));

    Label para = new Label("Astrology is the ancient science that connects the movements of celestial bodies with events in our lives. "
        + "It offers insight into our personality, relationships, strengths, and life challenges. "
        + "By understanding your zodiac sign and birth chart, you can make more informed decisions, find purpose, and align with the cosmic rhythm. "
        + "Whether you're seeking guidance or curious about your destiny, astrology empowers you with deeper self-awareness."
        + "More than just star signs, astrology serves as a mirror to our inner world — revealing hidden patterns, "
      + "karmic lessons, and untapped potential. It helps us navigate life's uncertainties with clarity and confidence. "
      + "From career choices to emotional healing, the wisdom of the cosmos offers personalized pathways for growth. "
      + "Astrology fosters mindfulness, compassion, and a greater understanding of both ourselves and others, "
      + "reminding us that we are part of a vast, interconnected universe.") ;
    para.setFont(Font.font("Serif", FontPosture.REGULAR, 15));
    para.setTextFill(Color.WHITE);
    para.setWrapText(true);  // This allows automatic line wrapping

    // LEFT SIDE (Zodiac image)
    Image zodiacImage = new Image("assets\\images\\circularastro2.png");
    ImageView zodiacImageView = new ImageView(zodiacImage);
    zodiacImageView.setFitWidth(400); // adjust size as needed
    zodiacImageView.setPreserveRatio(true);
    VBox leftBox = new VBox(zodiacImageView);
    leftBox.setAlignment(Pos.CENTER_LEFT);
    leftBox.setPadding(new Insets(30, 20, 0, 130));


    RotateTransition rotate1 = new RotateTransition(Duration.seconds(8), zodiacImageView);
    rotate1.setByAngle(360);
    rotate1.setCycleCount(Animation.INDEFINITE);
    rotate1.setInterpolator(Interpolator.LINEAR);
    rotate1.play();




    VBox rightBox = new VBox(15, titleBox, subtitle, para);
    rightBox.setPadding(new Insets(30, 0, 0, 100));
    rightBox.setAlignment(Pos.TOP_LEFT); // Ensures content starts from top left

    HBox mainLayout = new HBox(30, rightBox, leftBox); // reduced spacing between boxes
    mainLayout.setAlignment(Pos.CENTER);
    mainLayout.setPadding(new Insets(40));
    mainLayout.setStyle("-fx-background-color:Transparent");

    return mainLayout;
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
    //wrapper.setStyle("-fx-background-color: rgba(255,255,255,0.08);");

    Label title = new Label("Guest Reviews");
    title.setFont(Font.font("Arial", 24));

    HBox cardContainer = new HBox(20);
    cardContainer.setPadding(new Insets(20));
    cardContainer.setAlignment(Pos.CENTER_LEFT);
    cardContainer.setStyle("-fx-background-color:Transparent");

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


private VBox createReviewCard(String name, String timeAgo, String message) {
    VBox card = new VBox(10);
    card.setPadding(new Insets(20));
    card.setPrefWidth(300);
    card.setPrefHeight(220);
    card.setStyle("-fx-background-color: #e6f2ff; -fx-background-radius: 10; " +  // Changed to light blue
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 2, 2);");

    Circle avatar = new Circle(20, Color.DARKSLATEBLUE);
    Label avatarLabel = new Label(name.substring(0, 1).toUpperCase());
    avatarLabel.setTextFill(Color.WHITE);
    avatarLabel.setFont(Font.font(16));
    StackPane avatarPane = new StackPane(avatar, avatarLabel);
    avatarPane.setStyle("-fx-background:Transparent;-fx-background-color:Transparent");

    VBox userInfo = new VBox(
            new Label(name),
            new Label("New to Airbnb · " + timeAgo)
    );
    userInfo.setStyle("-fx-font-size: 11; -fx-text-fill: gray;");

    HBox header = new HBox(10, avatarPane, userInfo);
    header.setAlignment(Pos.CENTER_LEFT);

    Label stars = new Label("\u2605\u2605\u2605\u2605\u2605");
    stars.setTextFill(Color.GOLDENROD);
    stars.setStyle("-fx-font-size: 14px;");

    Label reviewText = new Label(message);
    reviewText.setWrapText(true);
    reviewText.setStyle("-fx-font-size: 13px;");

    Label showMore = new Label("Show more");
    showMore.setTextFill(Color.BLUE);
    showMore.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");

    card.getChildren().addAll(header, stars, reviewText );
    return card;
}


private VBox createFooter() {
    VBox footer = new VBox(20);
    footer.setPadding(new Insets(30,30,10,30));
    //footer.setStyle("-fx-background-color: linear-gradient(to right, #004e92, #000428);");
    footer.setStyle("-fx-background-color: rgba(255, 255, 255, 0.08);");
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

    Label aboutUs = createLabel("About us");
    Label gemstones = createLabel("Gemstones");
    Label talkWithAstrologer = createLabel("Talk with Astrologer");
    Label kundliReading = createLabel("Kundli Reading");
    Label astroLearning = createLabel("Astro learning hub");
    Label careerGuidance = createLabel("Career Guidance");
    Label calculators = createLabel("Calculators");

    // 👉 Set navigation handlers
    aboutUs.setOnMouseClicked(e -> {
        try {
            Stage stage = (Stage) aboutUs.getScene().getWindow();
            AboutUs aboutUsPage = new AboutUs();
            aboutUsPage.aboutus(stage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });

    gemstones.setOnMouseClicked(e -> {
        try {
            Stage stage = (Stage) gemstones.getScene().getWindow();
            StonePage stonePage = new StonePage();
            stonePage.stonePage(stage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });

    talkWithAstrologer.setOnMouseClicked(e -> {
        try {
            Stage stage = (Stage) talkWithAstrologer.getScene().getWindow();
            TalkWithAstro talkPage = new TalkWithAstro();
            talkPage.talkWithAstro(stage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });

    kundliReading.setOnMouseClicked(e -> {
        try {
            Stage stage = (Stage) kundliReading.getScene().getWindow();
            KundliReadingApp app = new KundliReadingApp();
            app.kundliReading(stage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });

    astroLearning.setOnMouseClicked(e -> {
        try {
            Stage stage = (Stage) astroLearning.getScene().getWindow();
            AstroLearningHub hub = new AstroLearningHub();
            hub.astroLearningHub(stage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });

    careerGuidance.setOnMouseClicked(e -> {
        try {
            Stage stage = (Stage) careerGuidance.getScene().getWindow();
            CareerSuggestionPage page = new CareerSuggestionPage();
            page.careerSuggestionPage(stage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });

    calculators.setOnMouseClicked(e -> {
        try {
            Stage stage = (Stage) calculators.getScene().getWindow();
            MulyankCalculatorPage page = new MulyankCalculatorPage();
            page.calculatorMethod(stage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });

    linksBox.getChildren().addAll(
            linksTitle, aboutUs, gemstones, talkWithAstrologer,
            kundliReading, astroLearning, careerGuidance, calculators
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



}
