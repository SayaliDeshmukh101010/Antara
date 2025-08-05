package com.project.view;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.project.config.FirebaseIntialization;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class StonesTrackingView {

    private static final ObservableList<Batch> data = FXCollections.observableArrayList();
    private static Label refiningLabel = new Label();
    private static Label completedLabel = new Label();
    private static Label totalLabel = new Label(); // Added for dynamic total count

    public static VBox getView() {
        VBox container = new VBox(20);
        container.setPadding(new Insets(20));
        container.setStyle("-fx-background-color: #1e2547; -fx-border-radius: 10;");

        // Initialize data from Firebase
        loadDataFromFirebase();

        // Title
        Label title = new Label("Stones Tracking");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setStyle("-fx-text-fill:  #f4dcc0;");

        // Submit Button aligned top-right
        Button submitButton = new Button("Submit Stone");
        submitButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        submitButton.setStyle("-fx-background-color: #2e7d32; -fx-text-fill: white;");
        submitButton.setOnAction(e -> showSubmitStonePopup());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox titleRow = new HBox(title, spacer, submitButton);
        titleRow.setAlignment(Pos.CENTER_LEFT);

        // Cards - Changed first card to use dynamic totalLabel
        HBox cardContainer = new HBox(20);
        cardContainer.setAlignment(Pos.CENTER_LEFT);
        cardContainer.getChildren().addAll(
                createDynamicCard("Total Stones", totalLabel, "assets\\pie-graph.png"),
                createDynamicCard("Refining", refiningLabel, "assets\\calendar.png"),
                createDynamicCard("Completed", completedLabel, "assets\\check.png")
        );

        // Table
        TableView<Batch> table = new TableView<>();
        table.setPrefHeight(300);

        TableColumn<Batch, String> idCol = new TableColumn<>("Stone ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setCellFactory(column -> getStyledCell());

        TableColumn<Batch, String> statusCol = new TableColumn<>("Refinement Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setCellFactory(column -> getStyledCell());

        TableColumn<Batch, String> startDateCol = new TableColumn<>("Start Date");
        startDateCol.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        startDateCol.setCellFactory(column -> getStyledCell());

        TableColumn<Batch, String> endDateCol = new TableColumn<>("End Date");
        endDateCol.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        endDateCol.setCellFactory(column -> getStyledCell());

        TableColumn<Batch, String> stoneCol = new TableColumn<>("Total Cost (₹)");
        stoneCol.setCellValueFactory(new PropertyValueFactory<>("total"));
        stoneCol.setCellFactory(column -> getStyledCell());

        TableColumn<Batch, Void> actionCol = new TableColumn<>("Certificate Status");
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final ComboBox<String> comboBox = new ComboBox<>(FXCollections.observableArrayList("In Progress", "Completed"));

            {
                comboBox.setOnAction(e -> {
                    Batch batch = getTableView().getItems().get(getIndex());
                    batch.setStatus(comboBox.getValue());
                    getTableView().refresh();
                    updateStatusCounts();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : comboBox);
                if (!empty) comboBox.setValue(getTableView().getItems().get(getIndex()).getStatus());
            }
        });

        table.getColumns().addAll(idCol, statusCol, startDateCol, endDateCol, stoneCol, actionCol);
        table.setItems(data);

        table.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(Batch item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(item != null && "Completed".equalsIgnoreCase(item.getStatus()) ?
                        "-fx-background-color: #2e7d32; -fx-text-fill: white;" : "");
            }
        });

        // Dark column headers
        table.skinProperty().addListener((obs, oldSkin, newSkin) -> {
            if (newSkin != null) {
                table.lookupAll(".column-header").forEach(header ->
                        header.setStyle("-fx-background-color: lightgray; -fx-text-fill: black;"));
            }
        });

        // Initialize labels with default values
        updateStatusCounts();
        container.getChildren().addAll(titleRow, cardContainer, table);
        return container;
    }

    private static void loadDataFromFirebase() {
        new Thread(() -> {
            try {
                ApiFuture<QuerySnapshot> query = FirebaseIntialization.db.collection("Customer_Orders").get();
                QuerySnapshot querySnapshot = query.get();
                
                Platform.runLater(() -> {
                    data.clear();
                    
                    for (DocumentSnapshot document : querySnapshot.getDocuments()) {
                        System.out.println("=== Document Data ===");
                        System.out.println("ID: " + document.getId());
                        System.out.println("All Fields: " + document.getData());
                        
                        String stoneId = document.getId();
                        
                        Number priceValue = null;
                        Map<String, Object> fields = document.getData();
                        
                        for (String fieldName : fields.keySet()) {
                            if (fieldName.toLowerCase().contains("price") || 
                                fieldName.toLowerCase().contains("amount") ||
                                fieldName.toLowerCase().contains("cost")) {
                                Object value = fields.get(fieldName);
                                if (value instanceof Number) {
                                    priceValue = (Number) value;
                                    System.out.println("Found price field: " + fieldName + " = " + priceValue);
                                    break;
                                }
                            }
                        }
                        
                        String price;
                        if (priceValue != null) {
                            price = "₹ " + String.format("%,d", priceValue.longValue());
                        } else {
                            price = "₹ 0";
                            System.out.println("Warning: No valid price field found in document " + document.getId());
                        }
                        
                        data.add(new Batch(
                            stoneId,
                            "In Progress", 
                            "N/A",
                            "N/A",
                            price
                        ));
                    }
                    
                    updateStatusCounts(); // Update counts after data is loaded
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    System.err.println("Error loading data: " + e.getMessage());
                    e.printStackTrace();
                    showAlert(Alert.AlertType.ERROR, "Error", "Failed to load stone data: " + e.getMessage());
                });
            }
        }).start();
    }

    private static TableCell<Batch, String> getStyledCell() {
        return new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle("-fx-text-fill: black;");
            }
        };
    }

    private static VBox createCard(String label, String value, String iconPath) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: #0B0F2A; -fx-background-radius: 10;");
        card.setPrefSize(250, 140);

        ImageView icon = new ImageView(new Image(iconPath));
        icon.setFitWidth(40);
        icon.setFitHeight(40);

        Text val = new Text(value);
        val.setFill(Color.WHITE);
        val.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Label text = new Label(label);
        text.setTextFill(Color.WHITE);
        text.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 16));

        card.getChildren().addAll(icon, val, text);
        return card;
    }

    private static VBox createDynamicCard(String label, Label dynamicValueLabel, String iconPath) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: #0B0F2A; -fx-background-radius: 10;");
        card.setPrefSize(250, 140);

        ImageView icon = new ImageView(new Image(iconPath));
        icon.setFitWidth(40);
        icon.setFitHeight(40);

        dynamicValueLabel.setTextFill(Color.WHITE);
        dynamicValueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Label text = new Label(label);
        text.setTextFill(Color.WHITE);
        text.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 16));

        card.getChildren().addAll(icon, dynamicValueLabel, text);
        return card;
    }

    private static void updateStatusCounts() {
        int totalCount = data.size();
        int refiningCount = (int) data.stream().filter(b -> "In Progress".equalsIgnoreCase(b.getStatus())).count();
        int completedCount = (int) data.stream().filter(b -> "Completed".equalsIgnoreCase(b.getStatus())).count();
        
        Platform.runLater(() -> {
            totalLabel.setText(String.valueOf(totalCount));
            refiningLabel.setText(String.valueOf(refiningCount));
            completedLabel.setText(String.valueOf(completedCount));
        });
    }

    private static void showSubmitStonePopup() {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Submit Completed Stone");

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #1e2547;");

        Label label = new Label("Enter Completed Stone ID:");
        label.setStyle("-fx-text-fill: white;");

        TextField stoneIdField = new TextField();
        stoneIdField.setPromptText("e.g. STONE005");

        Button submitBtn = new Button("Submit");
        submitBtn.setStyle("-fx-background-color: #2e7d32; -fx-text-fill: white;");
        submitBtn.setOnAction(e -> {
            try {
                String entered = stoneIdField.getText().trim();
                if (entered.isEmpty()) {
                    throw new IllegalArgumentException("Please enter a Stone ID.");
                }

                Batch matched = data.stream()
                        .filter(b -> b.getId().equalsIgnoreCase(entered))
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Stone ID not found."));

                if (!"Completed".equalsIgnoreCase(matched.getStatus())) {
                    throw new IllegalArgumentException("Only 'Completed' stones can be submitted.");
                }

                showAlert(Alert.AlertType.INFORMATION, "Success", "Stone ID '" + entered + "' submitted to customer!");
                popupStage.close();
            } catch (IllegalArgumentException ex) {
                showAlert(Alert.AlertType.WARNING, "Error", ex.getMessage());
            }
        });

        layout.getChildren().addAll(label, stoneIdField, submitBtn);

        Scene scene = new Scene(layout, 320, 180);
        popupStage.setScene(scene);
        popupStage.showAndWait();
    }

    private static void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class Batch {
        private String id;
        private String status;
        private String startDate;
        private String endDate;
        private String total;

        public Batch(String id, String status, String startDate, String endDate, String total) {
            this.id = id;
            this.status = status;
            this.startDate = startDate;
            this.endDate = endDate;
            this.total = total;
        }

        public String getId() { return id; }
        public String getStatus() { return status; }
        public String getStartDate() { return startDate; }
        public String getEndDate() { return endDate; }
        public String getTotal() { return total; }

        public void setStatus(String status) { this.status = status; }
    }
}