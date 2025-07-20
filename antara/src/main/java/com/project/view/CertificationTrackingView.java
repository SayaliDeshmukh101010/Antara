package com.project.view;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class CertificationTrackingView {

    public static VBox getView() {
        VBox container = new VBox(20);
        container.setPadding(new Insets(20));
        container.setStyle("-fx-background-color: #1e2547;");

        // Title
        Label title = new Label("Certification Tracking");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        
        title.setStyle("-fx-text-fill: #f4dcc0;");


        // Cards
        HBox cards = new HBox(20);
        cards.setAlignment(Pos.CENTER);

        cards.getChildren().addAll(
                createCard("Total Stones", "2,000", "assets\\pie chart.png"),
                createCard("Avg.3 Days", "", "assets\\pie chart.png"),
                createCard("Certified Stones", "1,250", "assets\\pie chart.png"),
                createCard("Pending Certification", "750", "assets\\pie chart.png")
        );

        // Table
        TableView<Stone> table = new TableView<>();
        table.setPrefHeight(300);

        TableColumn<Stone, String> idCol = new TableColumn<>("Stone ID");
        idCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("id"));

        TableColumn<Stone, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("type"));

        TableColumn<Stone, String> statusCol = new TableColumn<>("Certification Status");
        statusCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("status"));

        TableColumn<Stone, String> dateCol = new TableColumn<>("Cert. Date");
        dateCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("date"));

        TableColumn<Stone, String> labCol = new TableColumn<>("Cert. Lab");
        labCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("lab"));

        table.getColumns().addAll(idCol, typeCol, statusCol, dateCol, labCol);

        table.getItems().addAll(
                new Stone("STONE123", "Emerald", "Pending", "15 Feb 2023", "Lab A"),
                new Stone("STONE124", "Ruby", "Certified", "15 Feb 2023", "Lab A"),
                new Stone("STONE125", "Sapphire", "Certified", "01 Jan 2023", "Lab B"),
                new Stone("STONE126", "Ruby", "Certified", "05 Jan 2023", "Lab C")
        );

        container.getChildren().addAll(title, cards, table);
        return container;
    }

    private static VBox createCard(String label, String value, String iconPath) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER);
        card.setPrefSize(230, 140);
        card.setStyle("-fx-background-color: #0B0F2A;; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        ImageView icon = new ImageView(new Image(iconPath));
        icon.setFitWidth(40);
        icon.setFitHeight(40);

        Text val = new Text(value);
        val.setFill(Color.WHITE);
        val.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Label text = new Label(label);
        text.setTextFill(Color.WHITE);
        text.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 16));
        text.setWrapText(true);
        text.setAlignment(Pos.CENTER);

        card.getChildren().addAll(icon, val, text);
        return card;
    }

    // Inner class model for table rows
    public static class Stone {
        private final String id;
        private final String type;
        private final String status;
        private final String date;
        private final String lab;

        public Stone(String id, String type, String status, String date, String lab) {
            this.id = id;
            this.type = type;
            this.status = status;
            this.date = date;
            this.lab = lab;
        }

        public String getId() { return id; }
        public String getType() { return type; }
        public String getStatus() { return status; }
        public String getDate() { return date; }
        public String getLab() { return lab; }
    }
}
