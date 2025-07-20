package com.project.view;



import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class OrdersAndCustomersView {

    public  static VBox getView() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));

        Label title = new Label("Orders & Customers");
         title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
       
        title.setStyle("-fx-text-fill:  #f4dcc0;;");

        // Table
        TableView<Order> table = new TableView<>();
        table.setItems(FXCollections.observableArrayList(
                new Order("Mr. Green", "Miami", "$25,000", "Completed"),
                new Order("Michelle", "San Jose", "$40,000", "in Progress"),
                new Order("Rider", "Seattle", "$20,000", "Completed"),
                new Order("Mr. Khan", "Paris", "$50,000", "Pending"),
                new Order("Mr. James", "Houston", "$30,000", "Shipped")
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

        // Cards
        HBox cards = new HBox(100);
        cards.setPadding(new Insets(20, 0, 0, 0));

        VBox card1 = createCard("📋", "Efficient Processing", "Orders are processed within 24 hours");
        VBox card2 = createCard("🛡️", "Secure Payments", "Transactions processed securely");
        VBox card3 = createCard("🎧", "Real-time Support", "Customer inquiries handled promptly");

        cards.getChildren().addAll(card1, card2, card3);

        root.getChildren().addAll(title, table, cards);
        return root;
    }

    private static VBox createCard(String icon, String title, String subtitle) {
        VBox box = new VBox(8);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-background-color: #0B0F2A ; -fx-border-radius: 10; -fx-background-radius: 10;");
        box.setPrefWidth(260);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(24));

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", 16));
        titleLabel.setStyle("-fx-font-weight: bold;");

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
