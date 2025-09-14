package com.project.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class MinesManagementView {

    private static final ObservableList<Mine> mineData = FXCollections.observableArrayList(
        new Mine("Ruby Mine", "India", "Owned", "1,200"),
        new Mine("Sapphire Mine", "Sri Lanka", "Partnered", "900"),
        new Mine("Emerald Mine", "Brazil", "Partnered", "1,100")
    );

    // Corrected getView method
    public static HBox getView(StackPane root) {
        HBox mainLayout = new HBox(20);
        mainLayout.setPadding(new Insets(30));

        VBox content = new VBox(20);
         content.setMaxWidth(Double.MAX_VALUE);
         content.setPrefWidth(Region.USE_COMPUTED_SIZE);
        Label mainTitle = new Label("Mines Management");
        mainTitle.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        mainTitle.setStyle("-fx-text-fill: #f4dcc0;");

        TableView<Mine> table = createEditableTable();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        HBox cards = new HBox(20);
        cards.setPadding(new Insets(20, 0, 0, 0));
        cards.getChildren().addAll(
            createCard("\uD83C\uDFED", "Current Mining Operations", "Total of 3 mines", root),
            createCard("\uD83D\uDEE1️", "Mine Safety Compliant", "Follow safety regulations", root)
        );

        content.getChildren().addAll(mainTitle, table, cards);

        VBox rightPanel = new VBox();
        rightPanel.setAlignment(Pos.TOP_CENTER);
        Button addPartnerButton = new Button("➕ Add Partner");
        addPartnerButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        addPartnerButton.setStyle("-fx-background-color: #f4dcc0; -fx-text-fill: #0B0F2A;");
        addPartnerButton.setOnAction(e -> showAddPartnerForm());

        rightPanel.getChildren().add(addPartnerButton);

        mainLayout.getChildren().addAll(content, rightPanel);
        return mainLayout;
    }

    private static TableView<Mine> createEditableTable() {
        TableView<Mine> table = new TableView<>(mineData);
        table.setEditable(true);
        table.setPrefWidth(1050);

        TableColumn<Mine, String> col1 = createEditableColumn("Mine", "name", 200);
        TableColumn<Mine, String> col2 = createEditableColumn("Location", "location", 200);
        TableColumn<Mine, String> col3 = createEditableColumn("Owned/Partnered", "status", 200);
        TableColumn<Mine, String> col4 = createEditableColumn("Annual Production", "production", 200);

        table.getColumns().addAll(col1, col2, col3, col4);
        return table;
    }

    private static TableColumn<Mine, String> createEditableColumn(String title, String property, int width) {
        TableColumn<Mine, String> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(property));
        col.setCellFactory(TextFieldTableCell.forTableColumn());
        col.setPrefWidth(width);

        col.setOnEditCommit(event -> {
            Mine mine = event.getRowValue();
            String newValue = event.getNewValue();
            switch (property) {
                case "name" -> mine.setName(newValue);
                case "location" -> mine.setLocation(newValue);
                case "status" -> mine.setStatus(newValue);
                case "production" -> mine.setProduction(newValue);
            }
        });

        return col;
    }

    private static VBox createCard(String icon, String title, String subtitle, StackPane root) {
        VBox box = new VBox(8);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-background-color: #0B0F2A; -fx-border-radius: 10; -fx-background-radius: 10;");
        box.setPrefWidth(480);
        box.setPrefHeight(180);
        box.setFocusTraversable(false);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(24));

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", 16));
        titleLabel.setStyle("-fx-font-weight: bold;");

        Label subtitleLabel = new Label(subtitle);
        subtitleLabel.setTextFill(Color.DARKGRAY);
        subtitleLabel.setFont(Font.font(13));

        box.getChildren().addAll(iconLabel, titleLabel, subtitleLabel);

        if (title.equals("Current Mining Operations")) {
            box.setOnMouseClicked(event -> MiningOperation.show());
        }

        if (title.equals("Mine Safety Compliant")) {
    box.setOnMouseClicked(event -> CompilanceView.show(DashboardView.mainContent));
}


        return box;
    }

    private static void showAddPartnerForm() {
        Dialog<Mine> dialog = new Dialog<>();
        dialog.setTitle("Add New Partner");

        Label nameLabel = new Label("Mine Name:");
        TextField nameField = new TextField();
        nameField.setStyle("-fx-text-fill: #0B0F2A");

        Label locationLabel = new Label("Location:");
        TextField locationField = new TextField();
        locationField.setStyle("-fx-text-fill: #0B0F2A");

        Label productionLabel = new Label("Annual Production:");
        TextField productionField = new TextField();
        productionField.setStyle("-fx-text-fill: #0B0F2A");

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(20));

        grid.add(nameLabel, 0, 0); grid.add(nameField, 1, 0);
        grid.add(locationLabel, 0, 1); grid.add(locationField, 1, 1);
        grid.add(productionLabel, 0, 2); grid.add(productionField, 1, 2);

        dialog.getDialogPane().setContent(grid);

        ButtonType submitButtonType = new ButtonType("Submit", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(submitButtonType, ButtonType.CANCEL);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == submitButtonType) {
                try {
                    String name = nameField.getText().trim();
                    String location = locationField.getText().trim();
                    String production = productionField.getText().trim();

                    if (name.isEmpty() || location.isEmpty() || production.isEmpty()) {
                        throw new IllegalArgumentException("All fields are required.");
                    }

                    if (!name.matches("[a-zA-Z ]+")) {
                        throw new IllegalArgumentException("Mine name should contain only letters.");
                    }

                    if (!location.matches("[a-zA-Z ]+")) {
                        throw new IllegalArgumentException("Location should contain only letters.");
                    }

                    if (!production.matches("\\d+")) {
                        throw new IllegalArgumentException("Annual production should be numeric.");
                    }

                    return new Mine(name, location, "Partnered", production);

                } catch (IllegalArgumentException ex) {
                    showAlert("Input Error", ex.getMessage());
                } catch (Exception ex) {
                    showAlert("Unexpected Error", "Something went wrong.");
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(mine -> mineData.add(mine));
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // POJO
    public static class Mine {
        private String name;
        private String location;
        private String status;
        private String production;

        public Mine(String name, String location, String status, String production) {
            this.name = name;
            this.location = location;
            this.status = status;
            this.production = production;
        }

        public String getName() { return name; }
        public String getLocation() { return location; }
        public String getStatus() { return status; }
        public String getProduction() { return production; }

        public void setName(String name) { this.name = name; }
        public void setLocation(String location) { this.location = location; }
        public void setStatus(String status) { this.status = status; }
        public void setProduction(String production) { this.production = production; }
    }
}
