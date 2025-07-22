package com.project.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.scene.effect.BoxBlur;
import javafx.scene.Node;

import java.util.ArrayList;
import java.util.List;

public class CompilanceView {

    public static void show(StackPane mainRoot) {
        Stage popup = new Stage(StageStyle.TRANSPARENT);
        popup.initModality(Modality.APPLICATION_MODAL);

        VBox container = new VBox(20);
        container.setPadding(new Insets(30));
        container.setAlignment(Pos.TOP_LEFT);
        container.setStyle("-fx-background-color: rgba(255, 255, 255, 0.98); -fx-background-radius: 15;");
        container.setPrefSize(620, 460);

        Label title = new Label("Mine Safety Compliance Rules");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 22));
        title.setTextFill(Color.web("#0B0F2A"));

        VBox rulesBox = new VBox(15);
        rulesBox.setPadding(new Insets(10));
        rulesBox.setFillWidth(true);

        List<Label> labels = new ArrayList<>();
        List<TextField> textFields = new ArrayList<>();

        String[] complianceRules = {
            "All workers must wear safety helmets and boots at all times.",
            "Regular air quality checks must be conducted every 4 hours.",
            "Emergency exits should be clearly marked and unobstructed.",
            "Explosives must be stored and handled by certified personnel.",
            "First aid kits must be available at every site.",
            "Workers must undergo monthly safety training drills.",
            "Site must maintain communication channels for emergencies.",
            "Protective eyewear is mandatory in blasting zones.",
            "Machinery must be inspected weekly.",
            "Noise protection must be used in high-decibel zones."
        };

        for (String rule : complianceRules) {
            Label label = new Label("• " + rule);
            label.setFont(Font.font("Arial", 14));
            label.setWrapText(true);
            label.setStyle("-fx-text-fill: #0B0F2A; -fx-font-size: 14px; -fx-font-weight: bold;");
            label.setMaxWidth(500);

            TextField textField = new TextField(rule);
            textField.setFont(Font.font("Arial", 14));
            textField.setVisible(false);
            textField.setMaxWidth(500);

            VBox box = new VBox(label, textField);
            box.setAlignment(Pos.CENTER_LEFT);
            box.setMaxWidth(Double.MAX_VALUE);
            rulesBox.getChildren().add(box);

            labels.add(label);
            textFields.add(textField);
        }

        ScrollPane scrollPane = new ScrollPane(rulesBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setMaxHeight(300);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        Button toggleBtn = new Button("Edit");
        toggleBtn.setStyle("-fx-background-color: #0B0F2A; -fx-text-fill: white; -fx-background-radius: 8;");

        Button addRuleBtn = new Button("Add Rule");
        addRuleBtn.setStyle("-fx-background-color: #0B0F2A; -fx-text-fill: white; -fx-background-radius: 8;");

        toggleBtn.setOnAction(e -> {
            boolean editing = toggleBtn.getText().equals("Save");
            if (editing) {
                for (int i = 0; i < labels.size(); i++) {
                    String text = textFields.get(i).getText().trim();
                    labels.get(i).setText("• " + (text.isEmpty() ? "Rule was empty." : text));
                    labels.get(i).setVisible(true);
                    textFields.get(i).setVisible(false);
                }
                toggleBtn.setText("Edit");
            } else {
                for (int i = 0; i < labels.size(); i++) {
                    textFields.get(i).setText(labels.get(i).getText().replaceFirst("•\\s*", ""));
                    labels.get(i).setVisible(false);
                    textFields.get(i).setVisible(true);
                }
                toggleBtn.setText("Save");
            }
        });

        addRuleBtn.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Add New Rule");
            dialog.setHeaderText("Enter a new compliance rule:");
            dialog.setContentText("Rule:");

            dialog.showAndWait().ifPresent(input -> {
                if (!input.trim().isEmpty()) {
                    Label label = new Label("• " + input.trim());
                    label.setFont(Font.font("Arial", 14));
                    label.setWrapText(true);
                    label.setStyle("-fx-text-fill: #0B0F2A; -fx-font-size: 14px; -fx-font-weight: bold;");
                    label.setMaxWidth(500);

                    TextField textField = new TextField(input.trim());
                    textField.setFont(Font.font("Arial", 14));
                    textField.setVisible(false);
                    textField.setMaxWidth(500);

                    VBox box = new VBox(label, textField);
                    box.setAlignment(Pos.CENTER_LEFT);
                    box.setMaxWidth(Double.MAX_VALUE);

                    labels.add(label);
                    textFields.add(textField);
                    rulesBox.getChildren().add(box);

                    if (toggleBtn.getText().equals("Save")) {
                        label.setVisible(false);
                        textField.setVisible(true);
                    }
                }
            });
        });

        Button closeBtn = new Button("Close");
        closeBtn.setStyle("-fx-background-color: #0B0F2A; -fx-text-fill: white; -fx-background-radius: 8;");
        closeBtn.setOnAction(e -> {
            popup.close();
            mainRoot.setEffect(null); // Remove blur
        });

        HBox buttonBox = new HBox(10, addRuleBtn, toggleBtn, closeBtn);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        container.getChildren().addAll(title, scrollPane, buttonBox);

        StackPane popupContent = new StackPane(container);
        popupContent.setStyle("-fx-background-color: rgba(0,0,0,0.4);");

        // Apply blur effect to background
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainRoot.setEffect(blur);

        Scene scene = new Scene(popupContent, 700, 500);
        scene.setFill(Color.TRANSPARENT);
        popup.setScene(scene);
        popup.showAndWait();
    }
}
