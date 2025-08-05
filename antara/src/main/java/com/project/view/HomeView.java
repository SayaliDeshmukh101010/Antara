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
    private final List<ImageView> imageViews = new ArrayList<>();
    private final HBox hbox = new HBox(30);
    private int currentImageIndex = 0;
    private Stage activePopup = null; 

    public Stage createHomeView(Stage primaryStage) {
        Image backgroundImage = new Image("assets\\images\\HomeBackgroundNew.png");
        ImageView backgroundImageView = new ImageView(backgroundImage);
        backgroundImageView.setFitWidth(1534);
        backgroundImageView.setPreserveRatio(false);
        backgroundImageView.setFitHeight(800);

        CarouselView carousel = new CarouselView();
        VBox carouselRoot = carousel.createCarousel();

        HBox adminContainer = new HBox();
        adminContainer.setPadding(new Insets(5, 40, 5, 40));
        adminContainer.setAlignment(Pos.CENTER_RIGHT);

        Button adminButton = new Button("Admin Dashboard");
        adminButton.setStyle("-fx-background-color: goldenrod; -fx-text-fill: white; -fx-font-weight: bold;");
        adminButton.setOnAction(e -> {
            Stage currentStage = (Stage) adminButton.getScene().getWindow();
            AdminpanelView adminpanel = new AdminpanelView();
            adminpanel.adminpanelView(currentStage);
        });

        adminButton.setVisible(SessionContext.isAdmin);
        adminContainer.getChildren().add(adminButton);
        
        VBox container = new VBox();
        container.getChildren().addAll(createNavbar(),adminContainer,carouselRoot,createImageRows(), createImageGrid(6,2),createZodiacInfoSection(), createCircularImage() ,createReviewSection(), createFooter());
       
        StackPane rootStack = new StackPane(backgroundImageView,container);
        backgroundImageView.fitHeightProperty().bind(container.heightProperty());
        ScrollPane scrollPane = new ScrollPane(rootStack);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setPrefHeight(800);
        scrollPane.setMaxHeight(800);
        
        Scene scene = new Scene(scrollPane, 1534, 800);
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

        ImageView logo = createCircularImage("assets/images/Homelogo.jpg", 50);
        Circle border = new Circle(25);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.GOLDENROD);
        border.setStrokeWidth(3);

        StackPane homelogo = new StackPane();
        homelogo.getChildren().addAll(border, logo);

        Label brandName = new Label("ANTARA");
        brandName.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 25));
        brandName.setStyle("-fx-text-fill: GOLDENROD; ");

        HBox logoTextBox = new HBox(10);
        logoTextBox.setAlignment(Pos.CENTER_LEFT);
        logoTextBox.getChildren().addAll(homelogo, brandName);

        HBox searchBox = new HBox();
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.setSpacing(5);
        searchBox.setStyle("-fx-background-color: white; -fx-padding: 5px; -fx-background-radius: 10px;");

        ImageView searchIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/54/54481.png"));
        searchIcon.setFitWidth(25);
        searchIcon.setFitHeight(25);

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search...");
        searchBar.setPrefWidth(500);
        searchBar.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        searchBox.getChildren().addAll(searchIcon, searchBar);

        ImageView profileImage = createCircularImage("/assets/images/profileIcon.png", 50);
        profileImage.setCursor(Cursor.HAND);
        profileImage.setOnMouseClicked((MouseEvent e) -> {
            try {
                Stage currentStage = (Stage) profileImage.getScene().getWindow();
                CustomerProfile customerPage = new CustomerProfile();
                customerPage.showCustomerProfile(currentStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        
        Circle whiteBorder = new Circle(25);
        whiteBorder.setFill(Color.TRANSPARENT);
        whiteBorder.setStroke(Color.GOLDENROD);
        whiteBorder.setStrokeWidth(3);

        ImageView calculatorIcon = new ImageView(new Image("assets/images/GoldenCalculator.png"));
        calculatorIcon.setFitWidth(35);
        calculatorIcon.setFitHeight(35);
        calculatorIcon.setOnMouseClicked(event -> {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            MulyankCalculatorPage calculator = new MulyankCalculatorPage();
            calculator.calculatorMethod(stage);
        });

        StackPane calculatorStack = new StackPane(calculatorIcon);
        calculatorStack.setPadding(new Insets(0, 10, 0, 0));

        Button aboutUsButton = new Button("About Us");
        aboutUsButton.setStyle("-fx-background-color: transparent; -fx-text-fill: GOLDENROD; -fx-font-size: 18px; -fx-font-weight: bold;");
        aboutUsButton.setPadding(new Insets(5, 10, 5, 10));
        aboutUsButton.setOnAction(e -> {
            Stage currentStage = (Stage) aboutUsButton.getScene().getWindow();
            AboutUs aboutUsPage = new AboutUs();
            aboutUsPage.aboutus(currentStage);
        });

        StackPane profile = new StackPane();
        profile.getChildren().addAll(whiteBorder, profileImage);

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
            System.out.println("❌ Image not found at: " + path);
            return new ImageView();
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
            hbox.setMaxWidth(1534);
            hbox.setClip(new Rectangle(1534, 500));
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

            ImageView left = prepareImage(carouselImages.get(leftIndex), 350, 250, 0.6);
            ImageView center = prepareImage(carouselImages.get(centerIndex), 650, 450, 1.0);
            ImageView right = prepareImage(carouselImages.get(rightIndex), 350, 250, 0.6);

            hbox.getChildren().addAll(left, center, right);
            hbox.setSpacing(20);
            hbox.setAlignment(Pos.CENTER);
        }

        private void animateCarousel() {
            if (hbox.getChildren().size() < 3) return;

            ImageView leftView = (ImageView) hbox.getChildren().get(0);
            ImageView centerView = (ImageView) hbox.getChildren().get(1);
            ImageView rightView = (ImageView) hbox.getChildren().get(2);

            double moveDistance = 350;
            Timeline animation = new Timeline(
                new KeyFrame(Duration.seconds(0),
                    new KeyValue(centerView.translateXProperty(), 0),
                    new KeyValue(centerView.fitWidthProperty(), 650),
                    new KeyValue(centerView.fitHeightProperty(), 450),
                    new KeyValue(centerView.opacityProperty(), 1.0)
                ),
                new KeyFrame(Duration.seconds(1),
                    new KeyValue(centerView.translateXProperty(), -moveDistance),
                    new KeyValue(centerView.fitWidthProperty(), 350),
                    new KeyValue(centerView.fitHeightProperty(), 250),
                    new KeyValue(centerView.opacityProperty(), 0.6)
                ),
                new KeyFrame(Duration.seconds(0),
                    new KeyValue(rightView.translateXProperty(), 0),
                    new KeyValue(rightView.fitWidthProperty(), 350),
                    new KeyValue(rightView.fitHeightProperty(), 250),
                    new KeyValue(rightView.opacityProperty(), 0.6)
                ),
                new KeyFrame(Duration.seconds(1),
                    new KeyValue(rightView.translateXProperty(), -moveDistance),
                    new KeyValue(rightView.fitWidthProperty(), 650),
                    new KeyValue(rightView.fitHeightProperty(), 450),
                    new KeyValue(rightView.opacityProperty(), 1.0)
                ),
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
                    new KeyFrame(Duration.seconds(4), e -> animateCarousel())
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
        card.setPrefWidth(270);
        card.setPrefHeight(310);

        card.setStyle("-fx-background-color: Transparent; -fx-background-radius: 10; " +
                "-fx-border-color: #f4f3f2ff;-fx-border-radius: 10; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0.2, 0, 2);");

        Image image;
        try {
            image = new Image(getClass().getResourceAsStream(imagePath), 270, 310, false, false);
            if (image.isError()) throw new Exception("Error loading image.");
        } catch (Exception e) {
            System.out.println("Failed to load image: " + imagePath);
            image = new Image("https://via.placeholder.com/200x260.png?text=No+Image");
        }

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(270);
        imageView.setFitHeight(310);
        imageView.setPreserveRatio(false);

        Rectangle clip = new Rectangle(270, 310);
        clip.setArcWidth(20);
        clip.setArcHeight(20);
        imageView.setClip(clip);

        imageView.setOnMouseClicked(e -> {
            System.out.println("Clicked on: " + title);

            if (title.equals("Gemstones")) {
                try {
                    Stage currentStage = (Stage) imageView.getScene().getWindow();
                    StonePage stonePage = new StonePage();
                    stonePage.stonePage(currentStage);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            else if(title.equals("Talk with Astrologer")){
                try {
                    Stage currentStage = (Stage) imageView.getScene().getWindow();
                    TalkWithAstro t1 = new TalkWithAstro();
                    t1.talkWithAstro(currentStage);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            else if(title.equals("Kundli Prediction")){
                try {
                    Stage currentStage = (Stage) imageView.getScene().getWindow();
                    KundliReadingApp kundliPage = new KundliReadingApp();
                    kundliPage.kundliReading(currentStage);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            else if(title.equals("Astrolearning Hub")){
                try {
                    Stage currentStage = (Stage) imageView.getScene().getWindow();
                    AstroLearningHub a1=new AstroLearningHub();
                    a1.astroLearningHub(currentStage);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            else if(title.equals("Career Guidiance")){
                try {
                    Stage currentStage = (Stage) imageView.getScene().getWindow();
                    CareerSuggestionPage c1=new CareerSuggestionPage();
                    c1.careerSuggestionPage(currentStage);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        VBox imageCard = new VBox(imageView);
        imageCard.setAlignment(Pos.CENTER);
        imageCard.setPrefSize(270, 310);
        imageCard.setStyle("-fx-background-color: Transparent; -fx-background-radius: 10; " +
                "-fx-border-color: #f4f3f2ff; -fx-border-radius: 10; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0.2, 0, 2);");

        Text titleText = new Text(title);
        titleText.setFill(Color.web("white"));
        titleText.setFont(Font.font("Serif", FontPosture.REGULAR, 18));
        titleText.setTextAlignment(TextAlignment.CENTER);

        VBox cardWithTitle = new VBox(8, imageCard, titleText);
        cardWithTitle.setAlignment(Pos.TOP_CENTER);
        cardWithTitle.setPadding(new Insets(0));
        cardWithTitle.setPrefWidth(270);

        return cardWithTitle;
    }

    private VBox createImageGrid(int itemsPerRow, int totalRows) {
        Label animatedLabel = new Label("🔮 Explore Zodiac Signs");
        animatedLabel.setFont(Font.font("Palatino Linotype", FontWeight.BOLD, 30));
        animatedLabel.setTextFill(Color.web("GOLD"));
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
        vbox.getChildren().add(animatedLabel);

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
                    image = new Image(getClass().getResourceAsStream(imagePaths[count]), 150, 150, true, true);
                } catch (Exception e) {
                    System.out.println("Failed to load: " + imagePaths[count]);
                    image = new Image("https://via.placeholder.com/100.png?text=Image");
                }

                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(150);
                imageView.setFitHeight(150);
                imageView.setPreserveRatio(true);

                Text label = new Text(zodiacNames[count]);
                label.setFill(Color.WHITE);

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
        closeLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20; -fx-font-weight: bold;");
        closeLabel.setOnMouseClicked(e -> popup.close());
        closeLabel.setCursor(Cursor.HAND);

        StackPane closePane = new StackPane(closeLabel);
        closePane.setAlignment(Pos.TOP_RIGHT);
        closePane.setPadding(new Insets(5, 10, 0, 0));

        Label nameLabel = new Label(zodiacName);
        nameLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold; -fx-text-fill: white;");

        Label traitsLabel = new Label("Traits");
        traitsLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: white;");

        Label traitsText = new Label(traits);
        traitsText.setStyle("-fx-font-size: 16; -fx-text-fill: white;");

        Label qualityLabel = new Label("Qualities");
        qualityLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: white;");

        Label qualityText = new Label(qualities);
        qualityText.setStyle("-fx-font-size: 16; -fx-text-fill: white;");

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
        double popupWidth = 380;
        double popupHeight = 310;
        double centerX = screenBounds.getMinX() + (screenBounds.getWidth() - popupWidth) / 2;
        double centerY = screenBounds.getMinY() + (screenBounds.getHeight() - popupHeight) / 2;

        popup.setX(centerX);
        popup.setY(centerY);

        popup.show();
    }

    public HBox createZodiacInfoSection() {
        Label title = new Label("Why Astrology");
        title.setFont(Font.font("Georgia", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("GOLD"));

        Label questionMark = new Label("?");
        questionMark.setFont(Font.font("Georgia", FontWeight.EXTRA_BOLD, 30));
        questionMark.setTextFill(Color.GOLD);

        RotateTransition rotate = new RotateTransition(Duration.seconds(2), questionMark);
        rotate.setByAngle(360);
        rotate.setCycleCount(Animation.INDEFINITE);
        rotate.setInterpolator(Interpolator.LINEAR);
        rotate.play();

        HBox titleBox = new HBox(10, title, questionMark);
        titleBox.setAlignment(Pos.CENTER_LEFT);

        Label subtitle = new Label("Where the stars align, your story begins!");
        subtitle.setFont(Font.font("Georgia", FontWeight.SEMI_BOLD, 20));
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
            + "reminding us that we are part of a vast, interconnected universe.");
        para.setFont(Font.font("Serif", FontPosture.REGULAR, 17));
        para.setTextFill(Color.WHITE);
        para.setWrapText(true);

        Image zodiacImage = new Image("assets\\images\\circularastro2.png");
        ImageView zodiacImageView = new ImageView(zodiacImage);
        zodiacImageView.setFitWidth(450);
        zodiacImageView.setPreserveRatio(true);
        VBox leftBox = new VBox(zodiacImageView);
        leftBox.setAlignment(Pos.CENTER_LEFT);
        leftBox.setPadding(new Insets(30, 20, 0, 180));

        RotateTransition rotate1 = new RotateTransition(Duration.seconds(8), zodiacImageView);
        rotate1.setByAngle(360);
        rotate1.setCycleCount(Animation.INDEFINITE);
        rotate1.setInterpolator(Interpolator.LINEAR);
        rotate1.play();

        VBox rightBox = new VBox(15, titleBox, subtitle, para);
        rightBox.setPadding(new Insets(30, 0, 0, 150));
        rightBox.setAlignment(Pos.TOP_LEFT);

        HBox mainLayout = new HBox(30, rightBox, leftBox);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setPadding(new Insets(40));
        mainLayout.setStyle("-fx-background-color:Transparent");

        return mainLayout;
    }

    private HBox createCircularImage() {
        HBox hbox = new HBox(35);
        hbox.setAlignment(Pos.CENTER);
        hbox.setPadding(new Insets(40,20,40,0));

        String[] circularImagePaths = {
                "assets/images/girl1.jpeg",
                "assets/images/girl2.jpeg",
                "assets/images/girl3.jpeg",
                "assets/images/girl4.jpeg",
                "assets/images/girl5.jpeg"
        };

        for (String path : circularImagePaths) {
            ImageView imageView = createCircularImage(path, 250);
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

        Label title = new Label("Guest Reviews");
        title.setFont(Font.font("Arial", 28));

        HBox cardContainer = new HBox(20);
        cardContainer.setPadding(new Insets(20));
        cardContainer.setAlignment(Pos.CENTER_LEFT);
        cardContainer.setStyle("-fx-background-color:Transparent");

        String[][] reviews = {
                {"Rohan", "2 weeks ago", "Bought a yellow sapphire from Antara – the stone was certified and beautifully packed. I started seeing positive changes in my career within a few days."},
                {"Anita", "3 weeks ago", "I got a blue sapphire after a proper Kundali check. The team guided me so well, and the stone came with lab certification. Loved the service!"},
                {"Sagar", "1 month ago", "Perfect experience! The gemstone came directly from the mine with full transparency. No overpricing, no confusion. Very satisfied."},
                {"Neha", "5 days ago", "I ordered an emerald and got proper guidance on how and when to wear it. Loved how Antara connects astrology and authenticity."},
                {"Amit", "1 week ago", "The best part is no middlemen! Direct sourcing and affordable prices. Got my ruby with a proper certificate and explanation."},
                {"Priya", "4 days ago", "Ordered a pearl ring from Antara. It looks elegant and I can already feel a calming effect. Truly a trustworthy platform."},
                {"Rahul", "6 days ago", "Very smooth experience – from selecting the right gemstone to delivery. The Astro consultant was also very helpful."},
                {"Sneha", "2 weeks ago", "Great value for money. I got a customized gemstone recommendation based on my birth chart and the results are promising."}
        };

        for (String[] review : reviews) {
            VBox card = createReviewCard(review[0], review[1], review[2]);
            cardContainer.getChildren().add(card);
        }

        ScrollPane scrollPane = new ScrollPane(cardContainer);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setFitToHeight(true);
        scrollPane.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-background-insets: 0;" +
                "-fx-padding: 0;" +
                "-fx-hbar-policy: never;" +
                "-fx-border-color: transparent;" +
                "-fx-control-inner-background: transparent;"+
                "-fx-background-color: rgba(255,255,255,0.08);"
        );

        scrollPane.setPannable(true);

        wrapper.getChildren().addAll(title,scrollPane);
        return wrapper;
    }

    private VBox createReviewCard(String name, String timeAgo, String message) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setPrefWidth(320);
        card.setPrefHeight(240);
        card.setStyle("-fx-background-color: #e6f2ff; -fx-background-radius: 10; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 2, 2);");

        Circle avatar = new Circle(20, Color.DARKSLATEBLUE);
        Label avatarLabel = new Label(name.substring(0, 1).toUpperCase());
        avatarLabel.setTextFill(Color.WHITE);
        avatarLabel.setFont(Font.font(16));
        StackPane avatarPane = new StackPane(avatar, avatarLabel);
        avatarPane.setStyle("-fx-background:Transparent;-fx-background-color:Transparent");

        VBox userInfo = new VBox(
                new Label(name),
                new Label("New to Antara · " + timeAgo)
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

        card.getChildren().addAll(header, stars, reviewText);
        return card;
    }

    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30,30,10,30));
        footer.setStyle("-fx-background-color: rgba(255, 255, 255, 0.08);");
        footer.setAlignment(Pos.CENTER);

        HBox content = new HBox(120);
        content.setAlignment(Pos.TOP_CENTER);

        VBox contactBox = new VBox(10);
        Label title = new Label("Antara");
        title.setFont(Font.font("Arial", 20));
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

        VBox linksBox = new VBox(10);
        Label linksTitle = new Label("Useful Links");
        linksTitle.setFont(Font.font("Arial", 20));
        linksTitle.setTextFill(Color.GOLD);

        Label aboutUs = createLabel("About us");
        Label gemstones = createLabel("Gemstones");
        Label talkWithAstrologer = createLabel("Talk with Astrologer");
        Label kundliReading = createLabel("Kundli Reading");
        Label astroLearning = createLabel("Astro learning hub");
        Label careerGuidance = createLabel("Career Guidance");
        Label calculators = createLabel("Calculators");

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

        VBox servicesBox = new VBox(10);
        Label servicesTitle = new Label("Help & Support");
        servicesTitle.setFont(Font.font("Arial", 20));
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
            return new ImageView();
        }

        Image image = new Image(iconStream);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(24);
        imageView.setFitHeight(24);
        return imageView;
    }
}