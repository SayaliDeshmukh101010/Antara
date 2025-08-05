package com.project.view;

import org.kordamp.ikonli.javafx.FontIcon;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AdminpanelView  {

    private StackPane dashboardContent;

    public Stage adminpanelView(Stage stage) {
        BorderPane root = new BorderPane();
        dashboardContent = new StackPane();
        DashboardView.mainContent = dashboardContent;

        dashboardContent.setStyle("-fx-background-color: #1e2547;");
        Region initialView = DashboardView.getView();
        dashboardContent.getChildren().add(initialView);

        VBox sidebar = createSidebar();

        root.setCenter(dashboardContent);
        root.setLeft(sidebar);

        Scene scene = new Scene(root, 1534, 800); // Changed to 1534x800
        stage.setScene(scene);
        stage.setTitle("Admin Dashboard");
        stage.show();
        return stage;
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: #0B0F2A;");
        sidebar.setPrefWidth(250); // Increased from 220 to 250

        // Profile Image
        ImageView profile = new ImageView(new Image("assets\\Logo.jpeg"));
        profile.setFitWidth(100); // Increased from 80 to 100
        profile.setFitHeight(100); // Increased from 80 to 100

        Circle clip = new Circle(50, 50, 50); // Increased radius from 40 to 50
        profile.setClip(clip);

        // Yellow Ring
        Circle yellowRing = new Circle(50); // Increased radius from 40 to 50
        yellowRing.setStroke(Color.GOLD);
        yellowRing.setStrokeWidth(3);
        yellowRing.setFill(Color.TRANSPARENT);

        StackPane imageStack = new StackPane(yellowRing, profile);
        imageStack.setPrefSize(100, 100); // Increased from 80x80 to 100x100

        // Name
        Text name = new Text("Antara");
        name.setFill(Color.web("#FFD700")); // Gold color
        name.setFont(Font.font("Verdana", FontWeight.BOLD, 20)); // Increased font size from 18 to 20

        VBox profileBox = new VBox(imageStack, name);
        profileBox.setAlignment(Pos.CENTER);
        profileBox.setSpacing(15); // Increased from 10 to 15

        // Menu Buttons
        VBox buttonsBox = new VBox(
            createSidebarButtonWithIcon("fas-tachometer-alt", "Dashboard", DashboardView.getView(), false),
            createSidebarButtonWithIcon("fas-mountain", "Mines Management", MinesManagementView.getView(dashboardContent), true),
            createSidebarButtonWithIcon("fas-industry", "Stones tracking", StonesTrackingView.getView(), true),
            createSidebarButtonWithIcon("fas-dollar-sign", "Pricing & Inventory", PricingInventoryView.getView(), true),
            createSidebarButtonWithIcon("fas-receipt", "Orders & Customers", OrdersAndCustomersView.getView(), true),
            createSidebarButtonWithIcon("fas-users", "Users & Roles", UsersRolesView.getView(), true),
             createSidebarButtonWithIcon("fas-users", "Notifications", Notifications.getView(), true)
        );
        buttonsBox.setSpacing(20); // Increased from 15 to 20

        // Spacer to push logout icon to bottom
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        // Logout Icon Button (bottom-right)
        FontIcon logoutIcon = new FontIcon("fas-sign-out-alt");
        logoutIcon.setIconSize(24); // Increased from 20 to 24
        logoutIcon.setIconColor(Color.WHITE);

        Button logoutBtn = new Button();
        logoutBtn.setGraphic(logoutIcon);
        logoutBtn.setStyle("-fx-background-color: transparent;");
        logoutBtn.setPrefSize(50, 50); // Increased from 40x40 to 50x50

        logoutBtn.setOnMouseEntered(e -> logoutBtn.setStyle("-fx-background-color: #2E3F50;"));
        logoutBtn.setOnMouseExited(e -> logoutBtn.setStyle("-fx-background-color: transparent;"));

        logoutBtn.setOnAction(e -> {
            System.out.println("Logout clicked");
             Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
            confirmAlert.setTitle("Confirm Logout");
            confirmAlert.setHeaderText(null);
            confirmAlert.setContentText("Do you want to log out?");
            
            ButtonType yesButton = new ButtonType("Yes", ButtonBar.ButtonData.YES);
            
            ButtonType noButton = new ButtonType("No", ButtonBar.ButtonData.NO);
            confirmAlert.getButtonTypes().setAll(yesButton, noButton);

            confirmAlert.showAndWait().ifPresent(response -> {
                    if (response == yesButton) {
                        Stage currentStage = (Stage) dashboardContent.getScene().getWindow();
                        
                            // ✅ Navigate to ChooseRolePage
                            ChooseRolePage choose= new ChooseRolePage();
                            choose.start(currentStage);
                    
                    }
                });
        });

        HBox logoutContainer = new HBox(logoutBtn);
        logoutContainer.setAlignment(Pos.BOTTOM_RIGHT);
        logoutContainer.setPadding(new Insets(15, 0, 0, 0)); // Increased from 10 to 15

        // Main Sidebar
        sidebar.getChildren().addAll(profileBox, buttonsBox, spacer, logoutContainer);
        return sidebar;
    }

    private Button createSidebarButtonWithIcon(String iconLiteral, String text, Region targetContent, boolean wrapInScroll) {
        FontIcon icon = new FontIcon(iconLiteral);
        icon.setIconSize(18); // Increased from 16 to 18
        icon.setIconColor(Color.WHITE);

        Button button = new Button(text, icon);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setGraphicTextGap(15); // Increased from 10 to 15
        button.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 16px;"); // Increased font size from 14 to 16
        button.setAlignment(Pos.CENTER_LEFT);
        button.setPrefHeight(40); // Added pref height

        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #2E3F50; -fx-text-fill: white; -fx-font-size: 16px;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 16px;"));

        button.setOnAction(e -> {
            if (text.equals("Mine Safety Compliant")) {
                CompilanceView.show(dashboardContent);
                return;
            }
            dashboardContent.getChildren().clear();
            if (wrapInScroll) {
                dashboardContent.getChildren().add(wrapInScrollPane(targetContent));
            } else {
                dashboardContent.getChildren().add(targetContent);
            }
        });

        return button;
    }

    private ScrollPane wrapInScrollPane(Region content) {
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        return scrollPane;
    }
}