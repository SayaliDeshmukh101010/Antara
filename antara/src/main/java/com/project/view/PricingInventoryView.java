package com.project.view;



import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class PricingInventoryView {

    private static Text totalInventoryText;
    private static Text avgPriceCtText;
    private static Text profitText;
    private static ObservableList<Stone> stones = FXCollections.observableArrayList();

    public static VBox getView() {
        VBox container = new VBox(20);
        container.setPadding(new Insets(20));
        container.setStyle("-fx-background-color: #1e2547;");

        Label title = new Label("Pricing & Inventory");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setStyle("-fx-text-fill: #f4dcc0;");

        HBox cardBox = new HBox(20);
        cardBox.setAlignment(Pos.CENTER);

        totalInventoryText = new Text("₹0");
        totalInventoryText.setFill(Color.WHITE);
        totalInventoryText.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        avgPriceCtText = new Text("₹0");
        avgPriceCtText.setFill(Color.WHITE);
        avgPriceCtText.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        profitText = new Text("₹0 (0%)");
        profitText.setFill(Color.WHITE);
        profitText.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        cardBox.getChildren().addAll(
                createCard("Total Inventory", totalInventoryText, "assets\\shopping-tag.png"),
                createCard("Avg. Price(ct) Price", avgPriceCtText, "assets\\average.png"),
                createCard("Stock Ratio: 25% | 75%", new Text(""), "assets\\graph.png"),
                createCard("Profit", profitText, "assets\\money-bag.png")
        );

        TableView<Stone> table = new TableView<>();
        table.setPrefHeight(300);
        table.setEditable(true);
        table.setStyle("-fx-control-inner-background: #fefefe;");

        // Stone ID
        TableColumn<Stone, String> idCol = new TableColumn<>("Stone ID");
        idCol.setCellValueFactory(cell -> cell.getValue().id);
        idCol.setCellFactory(TextFieldTableCell.forTableColumn());
        idCol.setOnEditCommit(e -> e.getRowValue().id.set(e.getNewValue()));
        idCol.setStyle("-fx-font-weight: bold; -fx-text-fill: black;");

        // Type
        TableColumn<Stone, String> typeCol = new TableColumn<>("Type (cts)");
        typeCol.setCellValueFactory(cell -> cell.getValue().type);
        typeCol.setCellFactory(TextFieldTableCell.forTableColumn());
        typeCol.setOnEditCommit(e -> e.getRowValue().type.set(e.getNewValue()));
        typeCol.setStyle("-fx-font-weight: bold; -fx-text-fill: black;");

        // Price/ct
        TableColumn<Stone, String> priceCtCol = new TableColumn<>("Price/ct (₹)");
        priceCtCol.setCellValueFactory(cell -> cell.getValue().pricePerCt);
        priceCtCol.setCellFactory(TextFieldTableCell.forTableColumn());
        priceCtCol.setOnEditCommit(e -> e.getRowValue().pricePerCt.set(e.getNewValue()));
        priceCtCol.setStyle("-fx-font-weight: bold; -fx-text-fill: black;");

        // Price
        TableColumn<Stone, String> priceCol = new TableColumn<>("Price (₹)");
        priceCol.setCellValueFactory(cell -> cell.getValue().totalPrice);
        priceCol.setCellFactory(TextFieldTableCell.forTableColumn());
        priceCol.setOnEditCommit(e -> e.getRowValue().totalPrice.set(e.getNewValue()));
        priceCol.setStyle("-fx-font-weight: bold; -fx-text-fill: black;");

        // Stock
        TableColumn<Stone, String> stockCol = new TableColumn<>("Stock");
        stockCol.setCellValueFactory(cell -> cell.getValue().stock);
        stockCol.setCellFactory(TextFieldTableCell.forTableColumn());
        stockCol.setOnEditCommit(e -> e.getRowValue().stock.set(e.getNewValue()));
        stockCol.setStyle("-fx-font-weight: bold; -fx-text-fill: black;");

        // Add all columns
        table.getColumns().addAll(idCol, typeCol, priceCtCol, priceCol, stockCol);

        stones.addAll(
                new Stone("STONE123", "Emerald", "2500", "25000", "10"),
                new Stone("STONE124", "Ruby", "3500", "3500", "7"),
                new Stone("STONE127", "Sapphire", "3000", "7500", "15"),
                new Stone("STONE130", "Ruby", "3000", "6000", "8"),
                new Stone("", "", "", "", "") // Blank row to allow manual entry
        );
        table.setItems(stones);

        updateStats();

        container.getChildren().addAll(title, cardBox, table);
        return container;
    }

    private static VBox createCard(String label, Text valueText, String iconPath) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: #0B0F2A; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);");
        card.setPrefSize(250, 140);

        ImageView icon = new ImageView(new Image(iconPath));
        icon.setFitWidth(40);
        icon.setFitHeight(40);

        Label text = new Label(label);
        text.setTextFill(Color.WHITE);
        text.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 16));

        card.getChildren().addAll(icon, valueText, text);
        return card;
    }

    private static void updateStats() {
        double total = 0;
        double totalPerCt = 0;
        int count = 0;

        for (Stone s : stones) {
            try {
                total += Double.parseDouble(s.getTotalPrice());
                totalPerCt += Double.parseDouble(s.getPricePerCt());
                count++;
            } catch (NumberFormatException ignored) {
            }
        }

        totalInventoryText.setText("₹" + total);
        avgPriceCtText.setText("₹" + (count > 0 ? (int) (totalPerCt / count) : 0));

        double profit = 50000; // Example profit
        double percent = (total != 0) ? (profit / total) * 100 : 0;
        profitText.setText("₹" + (int) profit + " (" + String.format("%.1f", percent) + "%)");
    }

    public static class Stone {
        private final SimpleStringProperty id;
        private final SimpleStringProperty type;
        private final SimpleStringProperty pricePerCt;
        private final SimpleStringProperty totalPrice;
        private final SimpleStringProperty stock;

        public Stone(String id, String type, String pricePerCt, String totalPrice, String stock) {
            this.id = new SimpleStringProperty(id);
            this.type = new SimpleStringProperty(type);
            this.pricePerCt = new SimpleStringProperty(pricePerCt);
            this.totalPrice = new SimpleStringProperty(totalPrice);
            this.stock = new SimpleStringProperty(stock);
        }

        public String getId() {
            return id.get();
        }

        public String getType() {
            return type.get();
        }

        public String getPricePerCt() {
            return pricePerCt.get();
        }

        public String getTotalPrice() {
            return totalPrice.get();
        }

        public String getStock() {
            return stock.get();
        }
    }
}
