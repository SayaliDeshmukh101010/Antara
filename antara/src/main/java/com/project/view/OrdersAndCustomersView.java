package com.project.view;



import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class OrdersAndCustomersView {

    public static VBox getView() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));

        // Header bar
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setSpacing(10);
        header.setPrefWidth(Double.MAX_VALUE);

        Label title = new Label("Orders & Customers");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setStyle("-fx-text-fill: #f4dcc0;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button historyButton = new Button("History of Orders");
        historyButton.setStyle("-fx-background-color: #2e7d32; -fx-text-fill: white;");
        historyButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        historyButton.setOnAction(e -> showOrdersPopup());

        header.getChildren().addAll(title, spacer, historyButton);

        VBox profileCard = createProfileCard();

        // Info Cards moved to bottom with more spacing
        HBox cards = new HBox(100);
        cards.setPadding(new Insets(80, 0, 0, 0)); // More bottom spacing

        VBox card1 = createCard("📋", "Efficient Processing", "Orders are processed within 24 hours");
        VBox card2 = createCard("🛡️", "Secure Payments", "Transactions processed securely");
        VBox card3 = createCard("🎧", "Real-time Support", "Customer inquiries handled promptly");

        cards.getChildren().addAll(card1, card2, card3);

        root.getChildren().addAll(header, profileCard, cards);
        return root;
    }

    private static void showOrdersPopup() {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Order History");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().add(createOrdersTable());

        Scene scene = new Scene(layout, 850, 400);
        popupStage.setScene(scene);
        popupStage.showAndWait();
    }

    private static TableView<Order> createOrdersTable() {
        TableView<Order> table = new TableView<>();
        table.setItems(FXCollections.observableArrayList(
                new Order("Mr. Green", "Miami", "$25,000", "Completed"),
                new Order("Michelle", "San Jose", "$40,000", "Completed"),
                new Order("Rider", "Seattle", "$20,000", "Completed"),
                new Order("Mr. Khan", "Paris", "$50,000", "Completed"),
                new Order("Mr. James", "Houston", "$30,000", "Completed")
        ));

        TableColumn<Order, String> col1 = new TableColumn<>("Customer");
        col1.setCellValueFactory(new PropertyValueFactory<>("name"));
        col1.setPrefWidth(200);

        TableColumn<Order, String> col2 = new TableColumn<>("Address");
        col2.setCellValueFactory(new PropertyValueFactory<>("address"));
        col2.setPrefWidth(200);

        TableColumn<Order, String> col3 = new TableColumn<>("Order Amount");
        col3.setCellValueFactory(new PropertyValueFactory<>("amount"));
        col3.setPrefWidth(200);

        TableColumn<Order, String> col4 = new TableColumn<>("Delivery Status");
        col4.setCellValueFactory(new PropertyValueFactory<>("status"));
        col4.setPrefWidth(200);

        table.getColumns().addAll(col1, col2, col3, col4);

        return table;
    }

    private static VBox createProfileCard() {
        VBox profileCard = new VBox();
        profileCard.setPadding(new Insets(20));
        profileCard.setStyle("-fx-background-color: #0B0F2A; -fx-background-radius: 10;");
        profileCard.setPrefWidth(600);

        HBox contentBox = new HBox(20);
        contentBox.setAlignment(Pos.CENTER_LEFT);

        // Circular Image
        ImageView imageView = new ImageView(new Image("https://www.w3schools.com/w3images/avatar2.png"));
        imageView.setFitWidth(100);
        imageView.setFitHeight(100);

        Circle clip = new Circle(50, 50, 50);
        imageView.setClip(clip);

        VBox infoBox = new VBox(25);

        Label name = new Label("Name: Mr. Green");
        Label address = new Label("Address: Miami");
        Label email = new Label("Email: mr.green@example.com");
        Label phone = new Label("Phone: +1-123-456-7890");

        name.setTextFill(Color.WHITE);
        address.setTextFill(Color.WHITE);
        email.setTextFill(Color.WHITE);
        phone.setTextFill(Color.WHITE);

        name.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        address.setFont(Font.font("Arial", 14));
        email.setFont(Font.font("Arial", 14));
        phone.setFont(Font.font("Arial", 14));

        Button assignButton = new Button("Assign");
        assignButton.setStyle("-fx-background-color: #1976d2; -fx-text-fill: white;");
        assignButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        assignButton.setOnAction(e -> showAssignPopup());

        infoBox.getChildren().addAll(name, address, email, phone, assignButton);
        contentBox.getChildren().addAll(imageView, infoBox);
        profileCard.getChildren().add(contentBox);

        return profileCard;
    }

    private static void showAssignPopup() {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Delivery Assignment");

        VBox box = new VBox(20);
        box.setPadding(new Insets(30));
        box.setAlignment(Pos.CENTER);

        Label msg = new Label("Delivery person has been successfully assigned!");
        msg.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        msg.setTextFill(Color.DARKGREEN);

        Button close = new Button("OK");
        close.setOnAction(e -> popup.close());

        box.getChildren().addAll(msg, close);
        Scene scene = new Scene(box, 400, 150);
        popup.setScene(scene);
        popup.showAndWait();
    }

    private static VBox createCard(String icon, String title, String subtitle) {
        VBox box = new VBox(40);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-background-color: #0B0F2A; -fx-border-radius: 10; -fx-background-radius: 10;");
        box.setPrefWidth(260);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(24));

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", 16));
        titleLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: white;");

        Label subtitleLabel = new Label(subtitle);
        subtitleLabel.setTextFill(Color.DARKGRAY);
        subtitleLabel.setFont(Font.font(13));

        box.getChildren().addAll(iconLabel, titleLabel, subtitleLabel);
        return box;
    }

    // Table model class
    public static class Order {
        private final String name;
        private final String address;
        private final String amount;
        private final String status;

        public Order(String name, String address, String amount, String status) {
            this.name = name;
            this.address = address;
            this.amount = amount;
            this.status = status;
        }

        public String getName() { return name; }
        public String getAddress() { return address; }
        public String getAmount() { return amount; }
        public String getStatus() { return status; }
    }
}
