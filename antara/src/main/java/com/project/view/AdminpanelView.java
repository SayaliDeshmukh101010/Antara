package com.project.view;

import org.kordamp.ikonli.javafx.FontIcon;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AdminpanelView extends Application {

    private StackPane dashboardContent;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        VBox sidebar = createSidebar();

        dashboardContent = new StackPane();
        dashboardContent.setStyle("-fx-background-color: #1e2547;");

        // Load initial dashboard view wrapped in scroll pane
        Region initialView = DashboardView.getView();
        dashboardContent.getChildren().add(wrapInScrollPane(initialView));

        root.setCenter(dashboardContent);
        root.setLeft(sidebar);

        Scene scene = new Scene(root, 1290, 650);
        stage.setScene(scene);
        stage.setTitle("Admin Dashboard");
        stage.show();
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: #0B0F2A;");

        ImageView profile = new ImageView(new Image("assets/adminImage.png"));
        profile.setFitWidth(80);
        profile.setFitHeight(80);
        Circle clip = new Circle(40, 40, 40);
        profile.setClip(clip);

        Text name = new Text("Admin John");
        name.setFill(Color.WHITE);

        VBox profileBox = new VBox(profile, name);
        profileBox.setAlignment(Pos.CENTER);
        profileBox.setSpacing(10);

        sidebar.getChildren().addAll(
            profileBox,
            createSidebarButtonWithIcon("fas-tachometer-alt", "Dashboard", DashboardView.getView()),
            createSidebarButtonWithIcon("fas-mountain", "Mines Management", MinesManagementView.getView()),
            createSidebarButtonWithIcon("fas-industry", "Refinement & Cutting", RefinementCuttingView.getView()),
            createSidebarButtonWithIcon("fas-certificate", "Certification Tracking", CertificationTrackingView.getView()),
            createSidebarButtonWithIcon("fas-dollar-sign", "Pricing & Inventory", PricingInventoryView.getView()),
            createSidebarButtonWithIcon("fas-receipt", "Orders & Customers", OrdersAndCustomersView.getView()),
            createSidebarButtonWithIcon("fas-truck", "Logistics & Delivery", LogisticsDeliveryView.getView()),
            createSidebarButtonWithIcon("fas-chart-line", "Analytics & Reports", AnalyticsReportsView.getView()),
            createSidebarButtonWithIcon("fas-users", "Users & Roles", UsersRolesView.getView()),
            createSidebarButtonWithIcon("fas-cog", "Settings", SettingsView.getSettingsContent())
        );

        return sidebar;
    }

    private Button createSidebarButtonWithIcon(String iconLiteral, String text, Region targetContent) {
        FontIcon icon = new FontIcon(iconLiteral);
        icon.setIconSize(16);
        icon.setIconColor(Color.WHITE);

        Button button = new Button(text, icon);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setGraphicTextGap(10);
        button.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px;");
        button.setAlignment(Pos.CENTER_LEFT);

        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #2E3F50; -fx-text-fill: white; -fx-font-size: 14px;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px;"));

        button.setOnAction(e -> {
            dashboardContent.getChildren().clear();

            // ✨ Don't wrap Analytics page in ScrollPane
            if (text.equals("Analytics & Reports")) {
                dashboardContent.getChildren().add(targetContent);
            } else {
                dashboardContent.getChildren().add(wrapInScrollPane(targetContent));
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
