package com.project.view;

import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.project.controller.DeliveryDashboard;
import com.project.controller.FirebaseInitilizationAuth;

//import javafx.animation.KeyFrame;
//import javafx.animation.Timeline;
import javafx.application.Application;
//import javafx.beans.property.IntegerProperty;
//import javafx.beans.property.SimpleIntegerProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
//import javafx.util.Duration;
import org.kordamp.ikonli.javafx.FontIcon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DeliveryDashboardUI {

    private VBox sidebar;
    private VBox contentArea;
    public static Label status = new Label("Availability: Online");
    public static Map<String, String> profileData = new HashMap<>();
    private static ImageView profilePic;

    
    public Stage deliveryDashboardUI (Stage pstage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #0b0c17, #1b1b2f);");

        try {
        String currentUserEmail = session.loggedInEmail;
        List<QueryDocumentSnapshot> docs = new FirebaseInitilizationAuth().getAllDocuments("Dilevery");
        
        for (QueryDocumentSnapshot doc : docs) {
            if (doc.getString("email").equalsIgnoreCase(currentUserEmail)) {
                profileData.put("name", doc.getString("name"));
                profileData.put("email", currentUserEmail);
                break;
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

        sidebar = createSidebar();
        contentArea = new VBox();
        contentArea.setPrefSize(1214, 800);
        contentArea.setStyle("-fx-background-color: #1a1a2e;");

        root.setLeft(sidebar);
        root.setCenter(contentArea);

        setContent("Dashboard");

        Scene scene = new Scene(root, 1534, 800);
        pstage.setScene(scene);
        pstage.setTitle("Antara Delivery Dashboard");
        pstage.setResizable(false);
        pstage.show();
        return pstage;
    }

    private VBox createSidebar() {
        VBox menu = new VBox(10);
        menu.setPadding(new Insets(10));
        menu.setStyle("-fx-background-color: #100f30;");

        Object[][] menuItems = {
                {"Dashboard", FontAwesomeSolid.TACHOMETER_ALT},
                {"My Profile", FontAwesomeSolid.USER},
                {"Orders", FontAwesomeSolid.BOX},
                {"Wallet", FontAwesomeSolid.WALLET},
                {"Training", FontAwesomeSolid.CHALKBOARD_TEACHER},
                {"Emergency", FontAwesomeSolid.EXCLAMATION_TRIANGLE},
                {"Terms & Conditions", FontAwesomeSolid.FILE_ALT}
        };

        for (Object[] item : menuItems) {
            String title = (String) item[0];
            FontAwesomeSolid iconType = (FontAwesomeSolid) item[1];

            FontIcon icon = new FontIcon(iconType);
            icon.setIconSize(18);
            icon.setIconColor(Color.LIGHTGOLDENRODYELLOW);

            Button btn = new Button(title, icon);
            btn.setPrefWidth(220);
            btn.setFont(Font.font("Verdana", 15));
            btn.setAlignment(Pos.CENTER_LEFT);
            btn.setPadding(new Insets(5, 10, 5, 20));
            btn.setStyle("-fx-background-color: #100f30; -fx-text-fill: #f9c851;");
            btn.setContentDisplay(ContentDisplay.LEFT);
            btn.setGraphicTextGap(10);

            btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #2d2959; -fx-text-fill: #f9c851;"));
            btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #100f30; -fx-text-fill: #f9c851;"));
            btn.setOnAction(e -> setContent(title));

            menu.getChildren().add(btn);
        }

        Image defaultImage = new Image(getClass().getResource("/assets/images/deliverylogo.png").toExternalForm());
        profilePic = new ImageView(defaultImage);
        profilePic.setFitWidth(100);
        profilePic.setFitHeight(100);
        profilePic.setClip(new Circle(50, 50, 50));

        Label name = new Label("Astro Rider");
        name.setFont(Font.font("Georgia", 18));
        name.setTextFill(Color.web("#e6c36b"));

        status.setFont(Font.font("Georgia", FontWeight.NORMAL, 14));
        status.setTextFill(Color.LIGHTGREEN);

        VBox profileBox = new VBox(10, profilePic, name, status);
        profileBox.setAlignment(Pos.CENTER);
        profileBox.setPadding(new Insets(30));
        profileBox.setStyle("-fx-background-color: #1a173b;");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        FontIcon logoutIcon = new FontIcon(FontAwesomeSolid.SIGN_OUT_ALT);
        logoutIcon.setIconColor(Color.LIGHTGOLDENRODYELLOW);
        logoutIcon.setIconSize(18);

        Button logoutBtn = new Button("Log Out", logoutIcon);
        logoutBtn.setPrefWidth(220);
        logoutBtn.setFont(Font.font("Verdana", 15));
        logoutBtn.setStyle("-fx-background-color: #100f30; -fx-text-fill: #f9c851;");
        logoutBtn.setContentDisplay(ContentDisplay.LEFT);
        logoutBtn.setGraphicTextGap(10);
        logoutBtn.setOnMouseEntered(e -> logoutBtn.setStyle("-fx-background-color: #2d2959; -fx-text-fill: #f9c851;"));
        logoutBtn.setOnMouseExited(e -> logoutBtn.setStyle("-fx-background-color: #100f30; -fx-text-fill: #f9c851;"));
        logoutBtn.setOnAction(e -> {clickFunctions();});

        VBox sidebar = new VBox();
        sidebar.setPrefWidth(230);
        sidebar.getChildren().addAll(profileBox, new Separator(), menu, spacer, logoutBtn);
        sidebar.setStyle("-fx-background-color: #100f30;");

        return sidebar;
    }
    

    private void setContent(String name) {
        DeliveryDashboard dashboard1 = new DeliveryDashboard(contentArea);
        switch (name) {
            case "Dashboard" -> dashboard1.loadDashboard();
            case "My Profile" -> dashboard1.loadProfile(contentArea, null);
            case "Orders" -> dashboard1.loadOrders();
            case "Wallet" -> dashboard1.loadWallet();
            case "Training" -> dashboard1.loadTraining();
            case "Emergency" -> dashboard1.loadEmergency();
            case "Terms & Conditions" -> dashboard1.loadTerms();
            default -> setContentWithTitle(name);
        }
    }

    private void setContentWithTitle(String titleText) {
        VBox box = new VBox(20);
        box.setAlignment(Pos.TOP_LEFT);
        box.setPadding(new Insets(40));
        box.setStyle("-fx-background-color: #1a1a2e;");
        Label title = new Label(titleText);
        title.setFont(Font.font("Georgia", 28));
        title.setTextFill(Color.web("#f9c851"));
        box.getChildren().add(title);
        contentArea.getChildren().setAll(box);
    }


    private void clickFunctions(){
        DeliveryDashboard dashboard = new DeliveryDashboard(contentArea);
        dashboard.loadLogout();
    }

    public Scene getScene() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getScene'");
    }
}


