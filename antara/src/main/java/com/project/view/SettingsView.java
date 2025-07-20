package com.project.view;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class SettingsView {

    public static VBox getSettingsContent() {
        VBox settingsPane = new VBox(20);
        settingsPane.setPadding(new Insets(30));
        settingsPane.setStyle("-fx-background-color: #1e2547;");

        Label title = new Label("Settings");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setStyle("-fx-text-fill: #f4dcc0;");

        // Profile Section
        HBox profileBox = createClickableRow("Profile", "Admin account settings", () -> {
            showAlert("Admin Account Settings", "Change username, profile picture, etc.");
        });

        // Notification Section
        HBox notificationBox = new HBox(10);
        Label notifTitle = new Label("Notification");
        notifTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: white;");
        Label notifSubtitle = new Label("Receive email notifications");
        notifSubtitle.setStyle("-fx-text-fill: white;");

        VBox notificationText = new VBox(notifTitle, notifSubtitle);
        notificationText.setSpacing(5);

        ToggleSwitch toggleSwitch = new ToggleSwitch();
        notificationBox.getChildren().addAll(notificationText, toggleSwitch);
        notificationBox.setAlignment(Pos.CENTER_LEFT);
        notificationBox.setSpacing(200);
        notificationBox.setPadding(new Insets(15));
        notificationBox.setStyle("-fx-background-color: #0B0F2A;-fx-border-color: lightgray; -fx-border-width: 1px; -fx-border-radius: 5px;");

        // Security Section
        HBox securityBox = createClickableRow("Security", "Password, two-factor auth", () -> {
            showAlert("Security", "Manage your password, 2FA, and login logs.");
        });
       

        settingsPane.getChildren().addAll(title, profileBox, notificationBox, securityBox);
        return settingsPane;
    }

    private static HBox createClickableRow(String title, String subtitle, Runnable onClick) {
        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label subtitleLabel = new Label(subtitle);
        subtitleLabel.setStyle("-fx-text-fill: white;");

        VBox textBox = new VBox(titleLabel, subtitleLabel);
        textBox.setSpacing(5);

        Button arrow = new Button(">");
        arrow.setStyle("-fx-background-color: transparent; -fx-font-size: 18px; -fx-text-fill: white;");
        arrow.setOnAction(e -> onClick.run());

        HBox row = new HBox(textBox, arrow);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setSpacing(300);
        row.setPadding(new Insets(15));
        row.setStyle("-fx-background-color: #0B0F2A; -fx-border-color: lightgray; -fx-border-width: 1px; -fx-border-radius: 5px;");

        row.setOnMouseClicked(e -> onClick.run());

        return row;
    }

    private static void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static class ToggleSwitch extends StackPane {
        private final BooleanProperty switchedOn = new SimpleBooleanProperty(false);
        private final Label background = new Label();
        private final Circle trigger = new Circle(10);

        public ToggleSwitch() {
            background.setPrefWidth(40);
            background.setPrefHeight(20);
            background.setStyle("-fx-background-color: lightgray; -fx-background-radius: 10;");
            setMinSize(40, 20);
            setMaxSize(40, 20);
            setPadding(new Insets(2));

            trigger.setFill(Color.WHITE);
            trigger.setTranslateX(-10);

            getChildren().addAll(background, trigger);

            setOnMouseClicked(e -> switchedOn.set(!switchedOn.get()));

            switchedOn.addListener((obs, oldState, newState) -> {
                if (newState) {
                    background.setStyle("-fx-background-color: #00897b; -fx-background-radius: 10;");
                    trigger.setTranslateX(10);
                } else {
                    background.setStyle("-fx-background-color: lightgray; -fx-background-radius: 10;");
                    trigger.setTranslateX(-10);
                }
            });
        }

        public BooleanProperty switchedOnProperty() {
            return switchedOn;
        }
    }
}
