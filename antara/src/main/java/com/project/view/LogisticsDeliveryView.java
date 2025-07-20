package com.project.view;

// LogisticsDeliveryView.java


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LogisticsDeliveryView {

    public static class LogisticsData {
        private final String courier, origin, destination, status;
        public LogisticsData(String courier, String origin, String destination, String status) {
            this.courier = courier;
            this.origin = origin;
            this.destination = destination;
            this.status = status;
        }
        public String getCourier() { return courier; }
        public String getOrigin() { return origin; }
        public String getDestination() { return destination; }
        public String getStatus() { return status; }
    }

    public static VBox getView() {
        Label title = new Label("Logistics & Delivery");
         title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setStyle("-fx-text-fill:   #f4dcc0;;");

        TableView<LogisticsData> table = new TableView<>();
        table.setPrefHeight(400);

        TableColumn<LogisticsData, String> colCourier = new TableColumn<>("Courier");
        colCourier.setCellValueFactory(new PropertyValueFactory<>("courier"));

        TableColumn<LogisticsData, String> colOrigin = new TableColumn<>("Origin");
        colOrigin.setCellValueFactory(new PropertyValueFactory<>("origin"));

        TableColumn<LogisticsData, String> colDestination = new TableColumn<>("Destination");
        colDestination.setCellValueFactory(new PropertyValueFactory<>("destination"));

        TableColumn<LogisticsData, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        table.getColumns().addAll(colCourier, colOrigin, colDestination, colStatus);
        table.getItems().addAll(
            new LogisticsData("DHL", "Miami", "Chicago", "In Transit"),
            new LogisticsData("UPS", "Seattle", "Houston", "Pending"),
            new LogisticsData("FedEx", "Paris", "London", "Delivered"),
            new LogisticsData("Gati", "Bangalore", "Delhi", "In Transit"),
            new LogisticsData("USPS", "San Jose", "New York", "Pending")
        );

        VBox cards = new VBox(10);
        cards.setAlignment(Pos.CENTER);
        cards.setPadding(new Insets(10));

        cards.getChildren().addAll(
            createCard("Reliable Couriers", "Partnered with trusted courier services"),
            createCard("On-Time Delivery", "90% of shipments delivered on schedule"),
            createCard("Tracking Support", "Customer can track shipments in real-time")
        );

        VBox content = new VBox(20, title, table, cards);
        content.setPadding(new Insets(20));

        return content;
    }

    private static VBox createCard(String heading, String description) {
        Label title = new Label(heading);
        title.setFont(new Font("Arial", 16));
        Label desc = new Label(description);
        desc.setWrapText(true);

        VBox card = new VBox(5, title, desc);
        card.setPadding(new Insets(10));
        card.setStyle("-fx-background-color: #0B0F2A ; -fx-border-color: #ddd; -fx-border-radius: 8; -fx-background-radius: 8;");
        return card;
    }
}
