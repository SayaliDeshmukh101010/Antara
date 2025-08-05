package com.project.view;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MulyankCalculatorPage  {

    private Label mulyankResultLabel;
    private TextArea mulyankTraitsBox;

    private Label bhagyankResultLabel;
    private TextArea bhagyankTraitsBox;

    
    
    public Stage calculatorMethod(Stage primaryStage) {
    primaryStage.setTitle("🔮 Mulyank & Bhagyank Calculator");

    // Top right close button
  
Button closeButton = new Button("✖");
closeButton.setStyle("-fx-font-size: 18px; -fx-background-color: transparent; -fx-text-fill: WHITE; -fx-cursor: hand;");


closeButton.setOnAction(e -> {
    Stage currentStage = (Stage) closeButton.getScene().getWindow();
    HomeView hv1 = new HomeView();
    hv1.createHomeView(currentStage);  // ✅ navigate to HomeView
});



   
    // or your stage reference
    

    // Wrap in a Pane and position
    StackPane.setAlignment(closeButton, Pos.TOP_RIGHT);
    StackPane.setMargin(closeButton, new Insets(0, 10, 200, 10)); // top, right, bottom, left

    // StackPane.getChildren().add(closeButton); // Add on top

   

    HBox topBar = new HBox(closeButton);
    topBar.setAlignment(Pos.TOP_RIGHT);
    topBar.setPadding(new Insets(10, 10, 0, 0));

    VBox mulyankCard = createCard("🔢 Mulyank Calculator", "🌙 Enter your birth date (1-31):", true);
    VBox bhagyankCard = createCard("💫 Bhagyank Calculator", "📅 Select your full birth date:", false);

    HBox cardsContainer = new HBox(40, mulyankCard, bhagyankCard);
    cardsContainer.setAlignment(Pos.CENTER);

    VBox layout = new VBox(topBar, cardsContainer);
    layout.setAlignment(Pos.TOP_CENTER);
    layout.setSpacing(20);
    layout.setPadding(new Insets(20));

    StackPane root = new StackPane(layout);
    root.setPadding(new Insets(30));
    root.setStyle("-fx-background-color: linear-gradient(to bottom, #1e2547, #0B0F2A);");

    ScrollPane scrollPane = new ScrollPane(root);
    scrollPane.setFitToWidth(true);
    scrollPane.setStyle("""
        -fx-background: linear-gradient(to bottom, #1e2547, #0B0F2A);
        -fx-background-color: linear-gradient(to bottom, #1e2547, #0B0F2A);
        -fx-border-color: transparent;
    """);

    Scene scene = new Scene(scrollPane, 1534, 800);
    primaryStage.setScene(scene);
    primaryStage.show();
    return primaryStage;
}


    private VBox createCard(String titleText, String promptText, boolean isMulyank) {
        Label title = new Label(titleText);
        title.setFont(Font.font("Georgia", FontWeight.EXTRA_BOLD, 26));
        title.setTextFill(Color.web("#f4dcc0"));

        Label prompt = new Label(promptText);
        prompt.setFont(Font.font("Georgia", FontWeight.SEMI_BOLD, 16));
        prompt.setTextFill(Color.web("#f4dcc0"));

        TextField mulyankInputField = new TextField();
        mulyankInputField.setPromptText("e.g., 25");
        mulyankInputField.setMaxWidth(220);
        mulyankInputField.setStyle("-fx-background-radius: 8; -fx-padding: 8; -fx-background-color: #F4FAFC;");

        DatePicker bhagyankDatePicker = new DatePicker();
        bhagyankDatePicker.setPromptText("Select date");
        bhagyankDatePicker.setMaxWidth(220);
        bhagyankDatePicker.setStyle("-fx-background-radius: 8; -fx-padding: 8; -fx-background-color: #F4FAFC;");

        Button calculateButton = new Button(isMulyank ? "✨ Calculate Mulyank" : "🔮 Calculate Bhagyank");
        calculateButton.setFont(Font.font("Georgia", FontWeight.BOLD, 14));
        calculateButton.setStyle("""
            -fx-background-color: linear-gradient(to right, #5e3a1c, #0B0F2A);
            -fx-text-fill: white;
            -fx-padding: 10 20;
            -fx-background-radius: 12;
        """);

        Label resultLabel = new Label();
        resultLabel.setFont(Font.font("Georgia", FontWeight.BOLD, 20));
        resultLabel.setTextFill(Color.web("#f4dcc0"));

        TextArea traitsBox = new TextArea();
        traitsBox.setWrapText(true);
        traitsBox.setEditable(false);
        traitsBox.setPrefHeight(220);
        traitsBox.setPrefWidth(500);
        traitsBox.setFont(Font.font("Georgia", FontPosture.ITALIC, 14));
        traitsBox.setStyle("""
            -fx-control-inner-background: #1e2547;
            -fx-text-fill: #f4dcc0;
            -fx-padding: 15;
            -fx-border-color: #deb887;
            -fx-border-radius: 10;
            -fx-background-radius: 10;
        """);

        if (isMulyank) {
            mulyankResultLabel = resultLabel;
            mulyankTraitsBox = traitsBox;
        } else {
            bhagyankResultLabel = resultLabel;
            bhagyankTraitsBox = traitsBox;
        }

        calculateButton.setOnAction(e -> {
            try {
                if (isMulyank) {
                    String input = mulyankInputField.getText().trim();
                    int value = Integer.parseInt(input);
                    if (value < 1 || value > 31) {
                        showError("Please enter a valid birth date between 1 and 31.");
                        return;
                    }
                    int mulyank = reduceToSingleDigit(value);
                    mulyankResultLabel.setText("🌟 Your Mulyank is: " + mulyank);
                    mulyankTraitsBox.setText(getMulyankTraits(mulyank));
                } else {
                    LocalDate selectedDate = bhagyankDatePicker.getValue();
                    if (selectedDate == null) {
                        showError("Please select a birth date from the calendar.");
                        return;
                    }

                    String formatted = selectedDate.format(DateTimeFormatter.ofPattern("ddMMyyyy"));
                    int sum = 0;
                    for (char c : formatted.toCharArray()) {
                        sum += Character.getNumericValue(c);
                    }
                    int bhagyank = reduceToSingleDigit(sum);
                    bhagyankResultLabel.setText("🔯 Your Bhagyank is: " + bhagyank);
                    bhagyankTraitsBox.setText(getBhagyankTraits(bhagyank));
                }
            } catch (NumberFormatException ex) {
                showError("Please enter a valid number.");
            }
        });

        VBox card;
        if (isMulyank) {
            card = new VBox(15, title, prompt, mulyankInputField, calculateButton, resultLabel, traitsBox);
        } else {
            card = new VBox(15, title, prompt, bhagyankDatePicker, calculateButton, resultLabel, traitsBox);
        }

        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setMaxWidth(600);
        card.setStyle("""
            -fx-background-color: rgba(255, 255, 255, 0.1);
            -fx-background-radius: 20;
            -fx-border-color: #f4dcc0;
            -fx-border-radius: 20;
            -fx-border-width: 2;
        """);

        return card;
    }

    private int reduceToSingleDigit(int number) {
        while (number > 9) {
            int sum = 0;
            while (number != 0) {
                sum += number % 10;
                number /= 10;
            }
            number = sum;
        }
        return number;
    }

    

    // Reuse your getMulyankTraits() and getBhagyankTraits() methods here exactly as in your code

    private String getMulyankTraits(int number) {
        // Paste your updated getMulyankTraits() code here
        return switch (number) {
            case 1 -> "🌞 Mulyank 1:\nYou are independent, strong-willed, and born to lead. You're confident and ambitious.\n"
                    + "🔮 Traits: Leadership, originality, courage.\n💎 Gemstone: Ruby\n🔅 Ruling Planet: Sun";
            case 2 -> "🌛 Mulyank 2:\nYou’re empathetic, diplomatic, and sensitive to others’ emotions. You value peace and cooperation.\n"
                    + "🔮 Traits: Emotional intelligence, harmony, patience.\n💎 Gemstone: Pearl\n🔅 Ruling Planet: Moon";
            case 3 -> "📚 Mulyank 3:\nYou are expressive, joyful, and excel in communication and creative fields.\n"
                    + "🔮 Traits: Creativity, charisma, optimism.\n💎 Gemstone: Yellow Sapphire\n🔅 Ruling Planet: Jupiter";
            case 4 -> "🔧 Mulyank 4:\nYou’re practical, reliable, and have a strong work ethic. You build foundations for the future.\n"
                    + "🔮 Traits: Stability, dedication, loyalty.\n💎 Gemstone: Hessonite (Gomed)\n🔅 Ruling Planet: Rahu";
            case 5 -> "💬 Mulyank 5:\nYou are curious, witty, and love freedom and travel. You adapt quickly and communicate well.\n"
                    + "🔮 Traits: Adaptability, curiosity, enthusiasm.\n💎 Gemstone: Emerald\n🔅 Ruling Planet: Mercury";
            case 6 -> "🎨 Mulyank 6:\nYou are artistic, nurturing, and strive for balance and beauty in life and relationships.\n"
                    + "🔮 Traits: Love, harmony, aesthetics.\n💎 Gemstone: Diamond\n🔅 Ruling Planet: Venus";
            case 7 -> "🔍 Mulyank 7:\nYou are intuitive, intellectual, and drawn to deep spiritual or philosophical inquiry.\n"
                    + "🔮 Traits: Wisdom, analysis, introspection.\n💎 Gemstone: Cat’s Eye\n🔅 Ruling Planet: Ketu";
            case 8 -> "💼 Mulyank 8:\nYou are ambitious, organized, and focused on long-term success and discipline.\n"
                    + "🔮 Traits: Power, justice, endurance.\n💎 Gemstone: Blue Sapphire\n🔅 Ruling Planet: Saturn";
            case 9 -> "🔥 Mulyank 9:\nYou are passionate, energetic, and courageous. You fight for justice and care deeply.\n"
                    + "🔮 Traits: Strength, compassion, determination.\n💎 Gemstone: Red Coral\n🔅 Ruling Planet: Mars";
            default -> "🌟 Unknown Mulyank.";
        };
    }

    private String getBhagyankTraits(int number) {
        // Paste your updated getBhagyankTraits() code here
        return switch (number) {
            case 1 -> "🔆 Bhagyank 1:\nYour destiny favors leadership, originality, and confidence. Great achievements await you.\n"
                    + "💎 Suggested Gemstone: Ruby\n🔅 Dominant Influence: Sun";
            case 2 -> "🌊 Bhagyank 2:\nYour path supports peace, intuition, and nurturing energy. You are a natural mediator.\n"
                    + "💎 Suggested Gemstone: Pearl\n🔅 Dominant Influence: Moon";
            case 3 -> "🎓 Bhagyank 3:\nYou’re destined for optimism, self-expression, and expansion through learning and joy.\n"
                    + "💎 Suggested Gemstone: Yellow Sapphire\n🔅 Dominant Influence: Jupiter";
            case 4 -> "🧱 Bhagyank 4:\nYou build through discipline and perseverance. You’re destined for strong foundations.\n"
                    + "💎 Suggested Gemstone: Hessonite\n🔅 Dominant Influence: Rahu";
            case 5 -> "🚀 Bhagyank 5:\nYour destiny brings opportunities through flexibility, communication, and travel.\n"
                    + "💎 Suggested Gemstone: Emerald\n🔅 Dominant Influence: Mercury";
            case 6 -> "💗 Bhagyank 6:\nDestiny guides you to create harmony, beauty, and love in the world.\n"
                    + "💎 Suggested Gemstone: Diamond\n🔅 Dominant Influence: Venus";
            case 7 -> "🧘 Bhagyank 7:\nYour path involves deep thinking, solitude, and spiritual awareness.\n"
                    + "💎 Suggested Gemstone: Cat’s Eye\n🔅 Dominant Influence: Ketu";
            case 8 -> "🏆 Bhagyank 8:\nYou're destined for material success and influence through effort and karma.\n"
                    + "💎 Suggested Gemstone: Blue Sapphire\n🔅 Dominant Influence: Saturn";
            case 9 -> "🌋 Bhagyank 9:\nYou’re called to serve, inspire, and uplift others through your courage and sacrifice.\n"
                    + "💎 Suggested Gemstone: Red Coral\n🔅 Dominant Influence: Mars";
            default -> "🌠 Unknown Bhagyank.";
        };
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Invalid Input");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

   
}
