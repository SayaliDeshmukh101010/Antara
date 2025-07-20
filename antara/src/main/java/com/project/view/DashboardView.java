package com.project.view;





import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class DashboardView {

    public static class CertificationTrackingData {
        private final String stoneId, type, cost;

        public CertificationTrackingData(String stoneId, String type, String cost) {
            this.stoneId = stoneId;
            this.type = type;
            this.cost = cost;
        }

        public String getStoneId() { return stoneId; }
        public String getType() { return type; }
        public String getCost() { return cost; }
    }

    public static class PendingDeliveryData {
        private final String stoneRate, approxValue;

        public PendingDeliveryData(String stoneRate, String approxValue) {
            this.stoneRate = stoneRate;
            this.approxValue = approxValue;
        }

        public String getStoneRate() { return stoneRate; }
        public String getApproxValue() { return approxValue; }
    }

    public  static VBox getView() {
        Label heading = new Label("Dashboard");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        heading.setStyle("-fx-text-fill: #f4dcc0;;");

         Label heading1 = new Label("Certification & tracking");
        heading1.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        heading1.setStyle("-fx-text-fill: #f4dcc0;;");

         Label heading2= new Label("Pending Deliveries");
         heading2.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        heading2.setStyle("-fx-text-fill:  #f4dcc0;;");



        // Top 4 summary cards
       // HBox topCards = new HBox(15,
         //   createCard("Total Stones Mined", "3,200"),
           // createCard("Stones in Retirement", "450"),
            //createCard("Certified & Ready", "1,870"),
            //createCard("Pending Deliveries", "23")
        //);
        //topCards.setAlignment(Pos.CENTER);
        //topCards.setPadding(new Insets(10));

        // Middle row cards
        HBox middleCards = new HBox(15,
            createWhiteCard("Total Stones Mined", "29%", "Increase\nLast 30 days"),
            createWhiteCard("Orders in Progress", "12%", "Increase\nLast 30 days"),
            createWhiteCard("Status Up Increase", "29%", "Increase\nLast 30 days"),
            createWhiteCard("Pending Deliveries", "13%", "Increase\nLast 30 days")
        );
        middleCards.setAlignment(Pos.CENTER);
        middleCards.setMaxHeight(10);
        middleCards.setPadding(new Insets(10));
        middleCards.setStyle("-fx-background-color: #0B0F2A; ;");
       

        // Table 1: Certification Tracking
        TableView<CertificationTrackingData> certTable = new TableView<>();
        certTable.setPrefHeight(150);
        TableColumn<CertificationTrackingData, String> stoneIdCol = new TableColumn<>("Stone ID");
        stoneIdCol.setCellValueFactory(new PropertyValueFactory<>("stoneId"));
        TableColumn<CertificationTrackingData, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        TableColumn<CertificationTrackingData, String> costCol = new TableColumn<>("Cost");
        costCol.setCellValueFactory(new PropertyValueFactory<>("cost"));
        certTable.getColumns().addAll(stoneIdCol, typeCol, costCol);
        certTable.getItems().addAll(
            new CertificationTrackingData("STONE123", "Ruby", "320% ♂ ↑")
        );

        // Table 2: Pending Deliveries
        TableView<PendingDeliveryData> deliveryTable = new TableView<>();
        deliveryTable.setPrefHeight(150);
        TableColumn<PendingDeliveryData, String> rateCol = new TableColumn<>("Stone Rate");
        rateCol.setCellValueFactory(new PropertyValueFactory<>("stoneRate"));
        TableColumn<PendingDeliveryData, String> valueCol = new TableColumn<>("Approximated Value");
        valueCol.setCellValueFactory(new PropertyValueFactory<>("approxValue"));
        deliveryTable.getColumns().addAll(rateCol, valueCol);
        deliveryTable.getItems().addAll(
            new PendingDeliveryData("Ruby 0.910", "₹58,000 ↑")
        );

        VBox layout = new VBox(20,
            heading,
           
            middleCards,
            heading1,
        
        
            certTable,
            heading2,
            deliveryTable
        );
        layout.setPadding(new Insets(20));
        return layout;
    }

    private static VBox createCard(String title, String value) {
        Label titleLabel = new Label(title);
        titleLabel.setFont(new Font("Arial", 14));
        titleLabel.setStyle("-fx-text-fill: white;");
        Label valueLabel = new Label(value);
        valueLabel.setFont(new Font("Arial", 22));
        valueLabel.setStyle("-fx-text-fill: white;");

        VBox card = new VBox(5, titleLabel, valueLabel);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(15));
        card.setPrefWidth(180);
        card.setStyle("-fx-background-color: #00796b; -fx-background-radius: 10;");
        return card;
    }

    private static VBox createWhiteCard(String title, String percent, String subtitle) {
        Label titleLabel = new Label(title);
        titleLabel.setFont(new Font("Arial", 14));
        Label percentLabel = new Label(percent);
        percentLabel.setFont(new Font("Arial", 22));
        percentLabel.setStyle("-fx-text-fill: #00796b;");
        Label subLabel = new Label(subtitle);
        subLabel.setStyle("-fx-text-fill: #777;");
        VBox card = new VBox(5, titleLabel, percentLabel, subLabel);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(15));
        card.setPrefWidth(200);
        card.setStyle("-fx-background-color: #ffffff; -fx-border-color: #ddd; -fx-border-radius: 10;");
        return card;
    }
}
