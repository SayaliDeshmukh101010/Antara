package com.project.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class AnalyticsReportsView {

    public static VBox getView() {
        VBox container = new VBox(20);
        container.setPadding(new Insets(20));
        container.setStyle("-fx-background-color: #1e2547;");

        Label title = new Label("Analytics & Reports");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setStyle("-fx-text-fill: #f4dcc0;");

        HBox chartsRow1 = new HBox(20);
        chartsRow1.getChildren().addAll(
            createStonesMinedChart(), 
            createOrderOverviewChart()
        );

        HBox chartsRow2 = new HBox(20);
        chartsRow2.getChildren().addAll(
            createStonesMinedByType(), 
            createCertificationRate(), 
            createAveragePriceChart()
        );

        // Make charts fill available width
        HBox.setHgrow(chartsRow1, Priority.ALWAYS);
        HBox.setHgrow(chartsRow2, Priority.ALWAYS);
        VBox.setVgrow(chartsRow1, Priority.ALWAYS);
        VBox.setVgrow(chartsRow2, Priority.ALWAYS);

        container.getChildren().addAll(title, chartsRow1, chartsRow2);
        return container;
    }

    // 1. Line Chart for Stones Mined (scaled up)
    private static VBox createStonesMinedChart() {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Month");
        yAxis.setLabel("Count");

        LineChart<String, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Stones Mined");
        lineChart.setMinWidth(800);  // Increased from 650
        lineChart.setMinHeight(400); // Added height

        XYChart.Series<String, Number> series1 = new XYChart.Series<>();
        series1.setName("Mined");
        series1.getData().addAll(
            new XYChart.Data<>("Jan", 1000),
            new XYChart.Data<>("Feb", 1300),
            new XYChart.Data<>("Mar", 1700),
            new XYChart.Data<>("Apr", 1500),
            new XYChart.Data<>("May", 1900),
            new XYChart.Data<>("Jun", 2100),
            new XYChart.Data<>("Jul", 2500),
            new XYChart.Data<>("Aug", 2800),
            new XYChart.Data<>("Sep", 2300),
            new XYChart.Data<>("Oct", 3200),
            new XYChart.Data<>("Nov", 3400),
            new XYChart.Data<>("Dec", 3600)
        );

        XYChart.Series<String, Number> series2 = new XYChart.Series<>();
        series2.setName("Refined");
        series2.getData().addAll(
            new XYChart.Data<>("Jan", 1200),
            new XYChart.Data<>("Feb", 1400),
            new XYChart.Data<>("Mar", 1600),
            new XYChart.Data<>("Apr", 1600),
            new XYChart.Data<>("May", 1700),
            new XYChart.Data<>("Jun", 1800),
            new XYChart.Data<>("Jul", 2000),
            new XYChart.Data<>("Aug", 2200),
            new XYChart.Data<>("Sep", 2600),
            new XYChart.Data<>("Oct", 3000),
            new XYChart.Data<>("Nov", 3300),
            new XYChart.Data<>("Dec", 3500)
        );

        lineChart.getData().addAll(series1, series2);
        return wrapInCard(lineChart);
    }

    // 2. Donut Chart for Orders Overview (scaled up)
    private static VBox createOrderOverviewChart() {
        PieChart chart = new PieChart();
        chart.setTitle("Orders Overview");
        chart.getData().addAll(
            new PieChart.Data("Completed", 52),
            new PieChart.Data("In Progress", 29),
            new PieChart.Data("Pending", 19)
        );
        chart.setLabelsVisible(false);
        chart.setLegendVisible(true);
        chart.setMinWidth(400);  // Increased from 300
        chart.setMinHeight(400); // Added height

        VBox box = wrapInCard(chart);

        Label percent = new Label("78%");
        percent.setFont(new Font("Arial", 28)); // Increased font size
        percent.setTextFill(Color.BLACK);
        percent.setAlignment(Pos.CENTER);

        box.getChildren().add(1, percent);
        box.setAlignment(Pos.CENTER);
        return box;
    }

    // 3. Bar Chart for Stones Mined by Type (scaled up)
    private static VBox createStonesMinedByType() {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Type");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Count");

        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Stones Mined by Type");
        barChart.setMinWidth(400);  // Increased from 300
        barChart.setMinHeight(400); // Added height

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("Emerald", 800));
        series.getData().add(new XYChart.Data<>("Ruby", 1050));
        series.getData().add(new XYChart.Data<>("Sapphire", 720));
        series.getData().add(new XYChart.Data<>("Other", 890));

        barChart.getData().add(series);
        return wrapInCard(barChart);
    }

    // 4. Certification Rate (scaled up)
    private static VBox createCertificationRate() {
        PieChart chart = new PieChart();
        chart.setTitle("Certification Rate");
        chart.getData().add(new PieChart.Data("Certified", 78));
        chart.getData().add(new PieChart.Data("Remaining", 22));
        chart.setLabelsVisible(false);
        chart.setLegendVisible(false);
        chart.setMinWidth(350);  // Increased from 250
        chart.setMinHeight(400); // Added height

        VBox box = wrapInCard(chart);
        Label rateLabel = new Label("78%");
        rateLabel.setFont(new Font("Arial", 28)); // Increased font size
        rateLabel.setTextFill(Color.BLACK);
        rateLabel.setAlignment(Pos.CENTER);

        box.getChildren().add(1, rateLabel);
        return box;
    }

    // 5. Bar Chart for Average Price per Carat (scaled up)
    private static VBox createAveragePriceChart() {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Average Price per Carat");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("₹");

        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Average Price per Carat");
        barChart.setMinWidth(500);  // Increased from 350
        barChart.setMinHeight(400); // Added height

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("1.0", 10000));
        series.getData().add(new XYChart.Data<>("1.5", 20000));
        series.getData().add(new XYChart.Data<>("2.0", 32000));
        series.getData().add(new XYChart.Data<>("2.5", 45000));
        series.getData().add(new XYChart.Data<>("3.0", 60000));
        series.getData().add(new XYChart.Data<>("4.0", 78000));

        barChart.getData().add(series);
        return wrapInCard(barChart);
    }

    // Helper to create cards (unchanged)
    private static VBox wrapInCard(Region content) {
        VBox card = new VBox(content);
        card.setPadding(new Insets(15));
        card.setSpacing(10);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                     "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.08), 4, 0, 2, 2);");
        return card;
    }
}