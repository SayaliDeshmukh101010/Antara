package com.project.view;



import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class PricingInventoryView {

    public static VBox getView() {
        VBox container = new VBox(20);
        container.setPadding(new Insets(20));
        container.setStyle("-fx-background-color: #1e2547;");

        // Title
        Label title = new Label("Pricing & Inventory");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
         
        title.setStyle("-fx-text-fill:  #f4dcc0;;");


        // Cards
        HBox cardBox = new HBox(20);
        cardBox.setAlignment(Pos.CENTER);

        cardBox.getChildren().addAll(
                createCard("Total Inventory", "₹1,07,50\n000", "assets\\pie chart.png"),
                createCard("Avg. Price(ct)\nPrice", "₹2,500", "assets\\pie chart.png"),
                createCard("Total Inventory\n40 cts", "", "assets\\progress.png"),
                createCard("Stock Ratio:\n25% | 75%", "", "assets\\progress.png")
        );

        // TableView
        TableView<Stone> table = new TableView<>();
        table.setPrefHeight(300);

        TableColumn<Stone, String> idCol = new TableColumn<>("Stone ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Stone, String> typeCol = new TableColumn<>("Type (cts)");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));

        TableColumn<Stone, String> priceCtCol = new TableColumn<>("Price/ct (₹)");
        priceCtCol.setCellValueFactory(new PropertyValueFactory<>("pricePerCt"));

        TableColumn<Stone, String> priceCol = new TableColumn<>("Price (₹)");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));

        TableColumn<Stone, String> stockCol = new TableColumn<>("Stock");
        stockCol.setCellValueFactory(new PropertyValueFactory<>("stock"));

        table.getColumns().addAll(idCol, typeCol, priceCtCol, priceCol, stockCol);

        table.getItems().addAll(
                new Stone("STONE123", "Emerald", "₹2,500", "₹25,000", "10"),
                new Stone("STONE124", "Ruby", "₹3,500", "₹3,500", "7"),
                new Stone("STONE127", "Sapphire", "₹3,000", "₹7,500", "15"),
                new Stone("STONE130", "Ruby", "₹3,000", "₹6,000", "8")
        );

        container.getChildren().addAll(title, cardBox, table);
        return container;
    }

    private static VBox createCard(String label, String value, String iconPath) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: #0B0F2A;; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);");
        card.setPrefSize(250, 140);

        ImageView icon = new ImageView(new Image(iconPath));
        icon.setFitWidth(40);
        icon.setFitHeight(40);

        Text val = new Text(value);
        val.setFill(Color.WHITE);
        val.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        Label text = new Label(label);
        text.setTextFill(Color.WHITE);
        text.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 16));

        card.getChildren().addAll(icon, val, text);
        return card;
    }

    public static class Stone {
        private String id;
        private String type;
        private String pricePerCt;
        private String totalPrice;
        private String stock;

        public Stone(String id, String type, String pricePerCt, String totalPrice, String stock) {
            this.id = id;
            this.type = type;
            this.pricePerCt = pricePerCt;
            this.totalPrice = totalPrice;
            this.stock = stock;
        }

        public String getId() { return id; }
        public String getType() { return type; }
        public String getPricePerCt() { return pricePerCt; }
        public String getTotalPrice() { return totalPrice; }
        public String getStock() { return stock; }
    }
}
