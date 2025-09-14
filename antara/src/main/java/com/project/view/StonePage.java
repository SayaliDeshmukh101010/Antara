package com.project.view;

import com.project.model.Gemstone;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

public class StonePage {

    public static Object rootPane;
    public static String StoneId;
    private ScrollPane mainScrollPane;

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
        root.getChildren().addAll(navbar, createBackIconRow(), sectionTitle, cards, productCards, createFooter());

        // Wrap root in scroll pane (whole page scrollable)
        mainScrollPane = new ScrollPane(root);
        mainScrollPane.setFitToWidth(true);
        mainScrollPane.setStyle("-fx-background-color: #ffffff;");
        mainScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        mainScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        Scene scene1 = new Scene(mainScrollPane, 1534, 800);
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
        searchBar.setPromptText("Search gemstones...");
        searchBar.setPrefWidth(400);
        searchBar.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
        searchBar.setOnAction(event -> handleSearch(searchBar.getText()));

        // Button searchButton = new Button("Search");
        // searchButton.setStyle("-fx-background-color: goldenrod; -fx-text-fill: white;");
        // searchButton.setOnAction(event -> handleSearch(searchBar.getText()));

        searchBox.getChildren().addAll(searchIcon, searchBar);

        // Profile image with circular border
        StackPane profile = createCircularFramedImage("assets/images/profileIcon.png", 25);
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

    // 🔥 Hover + Click Animation for Profile
    applyHoverAndClickEffect(profile);

        // Car icon
        ImageView carIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/whiteCarIcon.png")));
        carIcon.setFitWidth(30);
        carIcon.setFitHeight(30);
        StackPane carStack = new StackPane(carIcon);
        carStack.setPadding(new Insets(0, 5, 0, 0));
        carIcon.setOnMouseClicked(e -> {
            System.out.println("cart clicked");
            try {
                Stage currentStage1 = (Stage) carIcon.getScene().getWindow();
                ShoppingCartUI cartPage = new ShoppingCartUI();
                cartPage.shoppingCartUI(currentStage1);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        applyHoverAndClickEffect(carIcon);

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
        applyHoverAndClickEffect(heartIcon);

        // Spacers
        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        navbar.getChildren().addAll(logoTextBox, spacerLeft, searchBox, spacerRight, carStack, heartStack, profile);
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

    private void handleSearch(String searchText) {
        if (searchText == null || searchText.trim().isEmpty()) {
            return;
        }
        
        String searchLower = searchText.toLowerCase().trim();
        
        // Find matching gemstone
        for (Node node : ((GridPane)mainScrollPane.getContent().lookup(".grid-pane")).getChildren()) {
            if (node instanceof VBox) {
                VBox card = (VBox) node;
                for (Node child : card.getChildren()) {
                    if (child instanceof Text) {
                        Text text = (Text) child;
                        if (text.getText().toLowerCase().contains(searchLower)) {
                            // Scroll to the card
                            double targetY = card.getBoundsInParent().getMinY() + 
                                           card.getParent().getBoundsInParent().getMinY() - 30;
                            
                            // Animate the scroll
                            Timeline timeline = new Timeline(
                                new KeyFrame(Duration.millis(500),
                                new KeyValue(mainScrollPane.vvalueProperty(), 
                                          targetY / mainScrollPane.getContent().getBoundsInLocal().getHeight())
                                )
                            );
                            timeline.play();
                            
                            // Highlight the card temporarily
                            card.setStyle("-fx-background-color: #fffacd; -fx-background-radius: 10;");
                            PauseTransition pause = new PauseTransition(Duration.seconds(2));
                            pause.setOnFinished(e -> 
                                card.setStyle("-fx-background-color: white; -fx-background-radius: 10;")
                            );
                            pause.play();
                            
                            return;
                        }
                    }
                }
            }
        }
        
        // If no match found
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("No Results");
        alert.setHeaderText(null);
        alert.setContentText("No gemstone found matching: " + searchText);
        alert.showAndWait();
    }

    private StackPane createCircularFramedImage(String path, double radius) {
        Image image;
        try {
            InputStream imageStream = getClass().getResourceAsStream("/" + path);
            if (imageStream == null) {
                throw new Exception("Image not found");
            }
            image = new Image(imageStream);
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

    private HBox createBackIconRow() {
        ImageView backIcon = new ImageView(new Image(getClass().getResourceAsStream("/assets/Stone/left-arrow.png")));
        backIcon.setFitWidth(30);
        backIcon.setFitHeight(30);
        backIcon.setCursor(Cursor.HAND);
        backIcon.setOnMouseClicked(e -> {
            System.out.println("🔙 Back icon clicked");
            try {
                Stage currentStage = (Stage) backIcon.getScene().getWindow();
                HomeView home = new HomeView();
                home.createHomeView(currentStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox box = new HBox(backIcon);
        box.setAlignment(Pos.TOP_LEFT);
        box.setPadding(new Insets(0, 0, 0, 20));
        return box;
    }

    private ImageView createCircularImage(String path, double size) {
        Image image;
        try {
            image = new Image(getClass().getResourceAsStream("/" + path));
            if (image.isError()) throw new Exception();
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
                InputStream imageStream = getClass().getResourceAsStream("/assets/Stone/" + imagePath);
                if (imageStream == null) {
                    throw new Exception("Image not found");
                }
                image = new Image(imageStream);
            } catch (Exception e) {
                System.out.println("Image not found: " + imagePath);
                image = new Image("https://via.placeholder.com/250x150.png?text=Missing");
            }

            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(300);
            imageView.setFitHeight(200);
            imageView.setPreserveRatio(false);

            Rectangle clip = new Rectangle(300, 200);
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

            // ➕ Hover animation
            card.setOnMouseEntered(event -> {
                ScaleTransition scale = new ScaleTransition(Duration.millis(200), card);
                scale.setToX(1.05);
                scale.setToY(1.05);
                scale.play();

                FadeTransition fade = new FadeTransition(Duration.millis(200), card);
                fade.setToValue(0.9);
                fade.play();

                card.setCursor(Cursor.HAND);
            });

            card.setOnMouseExited(event -> {
                ScaleTransition scale = new ScaleTransition(Duration.millis(200), card);
                scale.setToX(1.0);
                scale.setToY(1.0);
                scale.play();

                FadeTransition fade = new FadeTransition(Duration.millis(200), card);
                fade.setToValue(1.0);
                fade.play();
            });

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
        grid.getStyleClass().add("grid-pane");

        List<Gemstone> gemstones = Arrays.asList(
            new Gemstone("ruby_001", "Ruby", Arrays.asList(
                "/assets/images/stonepics/ruby1.jpg",
                "/assets/images/stonepics/ruby2.jpg",
                "/assets/images/stonepics/ruby3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹9500", "Boosts confidence and brings fame", "9500"),
            
            new Gemstone("burmese_ruby_002", "Burmese Ruby", Arrays.asList(
                "/assets/images/stonepics/BurmeseRuby1.jpg",
                "/assets/images/stonepics/BurmeseRuby2.jpg",
                "/assets/images/stonepics/BurmeseRuby3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹8700", "Improves focus and prosperity", "8700"),
            
            new Gemstone("japanese_coral_003", "Japanese Red Coral", Arrays.asList(
                "/assets/images/stonepics/JapaneseRedCoral1.jpg",
                "/assets/images/stonepics/JapaneseRedCoral2.jpg",
                "/assets/images/stonepics/JapaneseRedCoral3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹10200", "Removes negativity", "10200"),
            
            new Gemstone("kashmir_sapphire_004", "Kashmir Blue Sapphire", Arrays.asList(
                "/assets/images/stonepics/KashmirBlueSapphire1.jpg",
                "/assets/images/stonepics/KashmirBlueSapphire2.jpg",
                "/assets/images/stonepics/KashmirBlueSapphire3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹11500", "Supports marriage & wealth", "11500"),
            
            new Gemstone("alexandrite_005", "Natural Alexandrite", Arrays.asList(
                "/assets/images/stonepics/NaturalAlexandrite1.jpg",
                "/assets/images/stonepics/NaturalAlexandrite2.jpg",
                "/assets/images/stonepics/NaturalAlexandrite3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹7400", "Increases courage and strength", "7400"),
            
            new Gemstone("zambian_emerald_006", "Natural Zambian Emerald", Arrays.asList(
                "/assets/images/stonepics/NaturalZambianEmerald1.jpg",
                "/assets/images/stonepics/NaturalZambianEmerald2.jpg",
                "/assets/images/stonepics/NaturalZambianEmerald3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹6600", "Removes Rahu effects", "6600"),
            
            new Gemstone("blue_sapphire_007", "Blue Sapphire", Arrays.asList(
                "/assets/images/stonepics/NaturalBlueSapphire1.jpg",
                "/assets/images/stonepics/NaturalBlueSapphire2.jpg",
                "/assets/images/stonepics/NaturalBlueSapphire3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹8500", "Protects from evil influences", "8500"),
            
            new Gemstone("cats_eye_008", "Cat's Eye", Arrays.asList(
                "/assets/images/stonepics/NaturalCat'sEye1.jpg",
                "/assets/images/stonepics/NaturalCat'sEye2.jpg",
                "/assets/images/stonepics/NaturalCat'sEye3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹5000", "Brings calm and emotional balance", "5000"),
            
            new Gemstone("hessonite_009", "Hessonite", Arrays.asList(
                "/assets/images/stonepics/NaturalHessonite1.jpg",
                "/assets/images/stonepics/NaturalHessonite2.jpg",
                "/assets/images/stonepics/NaturalHessonite3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹12500", "Symbol of love and beauty", "12500"),
            
            new Gemstone("opal_010", "Opal", Arrays.asList(
                "/assets/images/stonepics/NaturalOpal1.jpg",
                "/assets/images/stonepics/NaturalOpal2.jpg",
                "/assets/images/stonepics/NaturalOpal3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹9300", "Enhances creativity and passion", "9300"),
            
            new Gemstone("padparadscha_011", "Padparadscha", Arrays.asList(
                "/assets/images/stonepics/NaturalPadparadscha1.jpg",
                "/assets/images/stonepics/NaturalPadparadscha2.jpg",
                "/assets/images/stonepics/NaturalPadparadscha3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹7700", "Brings intelligence and success", "7700"),
            
            new Gemstone("peridot_012", "Peridot", Arrays.asList(
                "/assets/images/stonepics/NaturalPeridot1.jpg",
                "/assets/images/stonepics/NaturalPeridot2.jpg",
                "/assets/images/stonepics/NaturalPeridot3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹6900", "Heals and protects the wearer", "6900"),
            
            new Gemstone("pitambari_013", "Pitambari", Arrays.asList(
                "/assets/images/stonepics/NaturalPitambari1.jpg",
                "/assets/images/stonepics/NaturalPitambari2.jpg",
                "/assets/images/stonepics/NaturalPitambari3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹8100", "Boosts wisdom and truth", "8100"),
            
            new Gemstone("purple_sapphire_014", "Purple Sapphire", Arrays.asList(
                "/assets/images/stonepics/NaturalPurpleSapphire1.jpg",
                "/assets/images/stonepics/NaturalPurpleSapphire2.jpg",
                "/assets/images/stonepics/NaturalPurpleSapphire3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹5800", "Improves vitality and strength", "5800"),
            
            new Gemstone("turquoise_015", "Turquoise", Arrays.asList(
                "/assets/images/stonepics/NaturalTurquoise1.jpg",
                "/assets/images/stonepics/NaturalTurquoise2.jpg",
                "/assets/images/stonepics/NaturalTurquoise3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹6100", "Calms and stabilizes emotions", "6100"),
            
            new Gemstone("sulemani_hakik_016", "Sulemani Black Hakik", Arrays.asList(
                "/assets/images/stonepics/SulemaniBlackHakik1.jpg",
                "/assets/images/stonepics/SulemaniBlackHakik2.jpg",
                "/assets/images/stonepics/SulemaniBlackHakik3.jpg",
                "/assets/images/stonepics/StoneCertificate.png"
            ), "₹7200", "Brings good luck and confidence", "7200")
        );
        
        int cols = 4;
        for (int i = 0; i < gemstones.size(); i++) {
            Gemstone gem = gemstones.get(i);
            VBox card = createProductCard(gem);
            int row = i / cols;
            int col = i % cols;
            grid.add(card, col, row);
        }

        return grid;
    }

    private VBox createProductCard(Gemstone gem) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(10));
        card.setAlignment(Pos.TOP_LEFT);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0.2, 0, 2);");
        card.setPrefWidth(300); // Increased width

        // Load image with proper error handling
        Image image;
        try {
            String firstImagePath = gem.getImagePaths().get(0);
            InputStream imageStream = getClass().getResourceAsStream(firstImagePath);
            if (imageStream == null) {
                System.err.println("⚠️ Image not found: " + firstImagePath);
                imageStream = getClass().getResourceAsStream("/assets/default.jpg");
                if (imageStream == null) {
                    image = new Image("https://via.placeholder.com/300"); // Updated
                } else {
                    image = new Image(imageStream, 300, 300, true, true); // Updated
                }
            } else {
                image = new Image(imageStream, 300, 300, true, true); // Updated
            }
        } catch (Exception e) {
            System.err.println("Error loading image: " + gem.getImagePaths());
            image = new Image("https://via.placeholder.com/300"); // Updated
        }

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(300); // Updated
        imageView.setFitHeight(300); // Updated
        imageView.setPreserveRatio(false);

        Text titleText = new Text(gem.getTitle());
        titleText.setWrappingWidth(230);
        titleText.setFill(Color.web("#1a1a1a"));
        titleText.setFont(Font.font("Arial", 14));

        // Display the gemstone's specific price
        Text priceText = new Text(gem.getPrice());
        priceText.setFill(Color.web("#000000"));
        priceText.setStyle("-fx-font-weight: bold;");
        priceText.setFont(Font.font("Arial", 16));

        card.getChildren().addAll(imageView, titleText, priceText);

        // Click Event - will show the same price as displayed on card
        card.setOnMouseClicked(e -> {
            try {
                Stage currentStage = (Stage) ((Node) e.getSource()).getScene().getWindow();
                StoneView.displayGemstone(gem);
            } catch (Exception ex) {
                ex.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Could not display gemstone details");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });

        // Add hover effect
        card.setOnMouseEntered(event -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), card);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();

            FadeTransition fade = new FadeTransition(Duration.millis(200), card);
            fade.setToValue(0.9);
            fade.play();

            card.setCursor(Cursor.HAND);
        });

        card.setOnMouseExited(event -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), card);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();

            FadeTransition fade = new FadeTransition(Duration.millis(200), card);
            fade.setToValue(1.0);
            fade.play();
        });

        return card;
    }

    private VBox createFooter() {
        VBox footer = new VBox(20);
        footer.setPadding(new Insets(30,30,10,30));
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
        try {
            InputStream iconStream = getClass().getResourceAsStream(path);
            if (iconStream == null) {
                System.err.println("Image not found: " + path);
                return new ImageView(new Image("https://via.placeholder.com/24"));
            }
            Image image = new Image(iconStream);
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(24);
            imageView.setFitHeight(24);
            return imageView;
        } catch (Exception e) {
            System.err.println("Error loading image: " + path);
            return new ImageView(new Image("https://via.placeholder.com/24"));
        }
    }

    public Object getScene() {
        throw new UnsupportedOperationException("Unimplemented method 'getScene'");
    }
}