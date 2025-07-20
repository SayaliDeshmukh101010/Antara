
package com.project.view;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;


public class RefinementCuttingView {

    public static VBox getView() {
        VBox container = new VBox(20);
        container.setPadding(new Insets(20));
        container.setStyle("-fx-background-color: #1e2547 ; -fx-border-radius: 10;");

        // Title
        HBox titleBox = new HBox();
        Label title = new Label("Refinement & Cutting");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
         
        title.setStyle("-fx-text-fill:  #f4dcc0;");

        titleBox.getChildren().add(title);

        // Cards
        HBox cardBox = new HBox(20);
        cardBox.setAlignment(Pos.CENTER);

        cardBox.getChildren().addAll(
                createCard("Total Batches", "16", "assets\\pie chart.png"),
                createCard("In Progress", "11", "assets\\progress.png"),
                createCard("Completed", "5", "assets\\tick.png"),
                createCard("Avg Refinement Time", "7 days", "assets\\alaram.png")
        );

        // TableView
        TableView<Batch> table = new TableView<>();
        table.setPrefHeight(300);

        TableColumn<Batch, String> idCol = new TableColumn<>("Batch ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Batch, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        TableColumn<Batch, String> startDateCol = new TableColumn<>("Batch Start Date");
        startDateCol.setCellValueFactory(new PropertyValueFactory<>("startDate"));

        TableColumn<Batch, String> endDateCol = new TableColumn<>("Batch End Date");
        endDateCol.setCellValueFactory(new PropertyValueFactory<>("endDate"));

        TableColumn<Batch, String> stoneCol = new TableColumn<>("Total Stones (₹)");
        stoneCol.setCellValueFactory(new PropertyValueFactory<>("total"));

        table.getColumns().addAll(idCol, statusCol, startDateCol, endDateCol, stoneCol);

        table.getItems().addAll(
                new Batch("BATCH001", "In Progress", "14/Jan 2023", "18/Jan 2023", "₹ 200 Lakhs"),
                new Batch("BATCH002", "Completed", "10/Jan 2023", "18/Jan 2023", "₹ 250 Lakhs"),
                new Batch("BATCH003", "In Progress", "05/Jan 2023", "06/Jan 2023", "₹ 180 Lakhs"),
                new Batch("BATCH004", "Completed", "01/Jan 2023", "22/Jan 2023", "₹ 300 Lakhs")
        );

        container.getChildren().addAll(titleBox, cardBox, table);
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
        val.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Label text = new Label(label);
        text.setTextFill(Color.WHITE);
        text.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 16));

        card.getChildren().addAll(icon, val, text);
        return card;
    }

    // Inner class for table row model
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
    }
}
