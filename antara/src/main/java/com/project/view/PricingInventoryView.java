package com.project.view;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.project.config.FirebaseIntialization;
import javafx.application.Platform;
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

import java.util.Map;
import java.util.concurrent.ExecutionException;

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

        table.getColumns().addAll(idCol, typeCol, priceCtCol, priceCol, stockCol);

        // Load data from Firebase
        loadDataFromFirebase(table);

        // Add empty row for manual entry
        stones.add(new Stone("", "", "", "", ""));

        table.setItems(stones);

        container.getChildren().addAll(title, cardBox, table);
        return container;
    }

   private static void loadDataFromFirebase(TableView<Stone> table) {
    new Thread(() -> {
        try {
            ApiFuture<QuerySnapshot> query = FirebaseIntialization.db.collection("Customer_Orders").get();
            QuerySnapshot querySnapshot = query.get();

            Platform.runLater(() -> {
                stones.clear();

                for (DocumentSnapshot document : querySnapshot.getDocuments()) {
                    Map<String, Object> data = document.getData();
                    System.out.println("Document ID: " + document.getId());
                    System.out.println("All Fields: " + data); // Debug output

                    // 1. Get Stone ID (using document ID as fallback)
                    String stoneId = document.getId();
                    if (data != null && data.containsKey("stoneId")) {
                        stoneId = String.valueOf(data.get("stoneId"));
                    }

                    // 2. Get Stone Name/Type (check multiple possible field names)
                    String stoneType = "";
                    if (data != null) {
                        if (data.containsKey("StoneName")) {
                            stoneType = String.valueOf(data.get("StoneName"));
                        } 
                        else if (data.containsKey("stoneType")) {
                            stoneType = String.valueOf(data.get("stoneType"));
                        }
                        else if (data.containsKey("name")) {
                            stoneType = String.valueOf(data.get("name"));
                        }
                        else if (data.containsKey("type")) {
                            stoneType = String.valueOf(data.get("type"));
                        }
                    }

                    // 3. Get Price (check multiple possible field names)
                    String price = "0";
                    if (data != null) {
                        if (data.containsKey("Price")) {
                            price = String.valueOf(data.get("Price"));
                        } 
                        else if (data.containsKey("totalPrice")) {
                            price = String.valueOf(data.get("totalPrice"));
                        }
                        else if (data.containsKey("amount")) {
                            price = String.valueOf(data.get("amount"));
                        }
                    }

                    // 4. Get Price per Carat (if available)
                    String pricePerCt = "0";
                    if (data != null && data.containsKey("pricePerCt")) {
                        pricePerCt = String.valueOf(data.get("pricePerCt"));
                    }

                    System.out.println("Extracted values - ID: " + stoneId + 
                                     ", Type: " + stoneType + 
                                     ", Price: " + price); // Debug output

                    stones.add(new Stone(
                        stoneId,
                        stoneType,
                        pricePerCt,
                        price,
                        "" // Empty stock for manual entry
                    ));
                }

                // Add empty row for manual entry
                stones.add(new Stone("", "", "", "", ""));
                
                updateStats();
                table.refresh();
            });

        } catch (InterruptedException | ExecutionException e) {
            Platform.runLater(() -> {
                System.err.println("Error loading data: " + e.getMessage());
                showAlert(Alert.AlertType.ERROR, "Firebase Error", 
                         "Failed to load data: " + e.getMessage());
                
                // Fallback to sample data
                stones.addAll(
                    new Stone("STONE123", "Emerald", "2500", "25000", ""),
                    new Stone("STONE124", "Ruby", "3500", "35000", ""),
                    new Stone("", "", "", "", "")
                );
                updateStats();
            });
        }
    }).start();
}
private static void showAlert(Alert.AlertType alertType, String title, String message) {
    Platform.runLater(() -> {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    });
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
                if (!s.getTotalPrice().isEmpty()) {
                    total += Double.parseDouble(s.getTotalPrice());
                }
                if (!s.getPricePerCt().isEmpty()) {
                    totalPerCt += Double.parseDouble(s.getPricePerCt());
                }
                if (!s.getId().isEmpty()) {
                    count++;
                }
            } catch (NumberFormatException ignored) {
            }
        }

        totalInventoryText.setText("₹" + String.format("%,.0f", total));
        avgPriceCtText.setText("₹" + (count > 0 ? String.format("%,.0f", (totalPerCt / count)) : 0));

        double profit = total * 0.2; // Assuming 20% profit for example
        double percent = (total != 0) ? (profit / total) * 100 : 0;
        profitText.setText("₹" + String.format("%,.0f", profit) + " (" + String.format("%.1f", percent) + "%)");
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