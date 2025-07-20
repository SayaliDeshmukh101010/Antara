package com.project.view;





import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class MinesManagementView {

    public static VBox getView() {
        VBox content = new VBox(20);
        content.setPadding(new Insets(30));

        Label mainTitle = new Label("Mines Management");
        mainTitle.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        
        mainTitle.setStyle("-fx-text-fill:  #f4dcc0;");


        // Table
        TableView<Mine> table = new TableView<>();
        table.setItems(FXCollections.observableArrayList(
                new Mine("Ruby Mine", "India", "Owned", "1,200"),
                new Mine("Sapphire Mine", "Sri Lanka", "Partnered", "900"),
                new Mine("Emerald Mine", "Brazil", "Partnered", "1,100")
        ));

        TableColumn<Mine, String> col1 = new TableColumn<>("Mine");
        col1.setCellValueFactory(new PropertyValueFactory<>("name"));
        col1.setPrefWidth(200);

        TableColumn<Mine, String> col2 = new TableColumn<>("Location");
        col2.setCellValueFactory(new PropertyValueFactory<>("location"));
        col2.setPrefWidth(200);

        TableColumn<Mine, String> col3 = new TableColumn<>("Owned/Partnered");
        col3.setCellValueFactory(new PropertyValueFactory<>("status"));
        col3.setPrefWidth(200);

        TableColumn<Mine, String> col4 = new TableColumn<>("Annual Production");
        col4.setCellValueFactory(new PropertyValueFactory<>("production"));
        col4.setPrefWidth(200);

        table.getColumns().addAll(col1, col2, col3, col4);

        // Info Cards
        HBox cards = new HBox(20);
        cards.setPadding(new Insets(20, 0, 0, 0));

        VBox card1 = createCard("🏭", "Current Mining Operations", "Total of 3 mines");
        VBox card2 = createCard("🛡️", "Mine Safety Compliant", "Follow safety regulations");
        VBox card3 = createCard("🌍", "Resource Allocation", "Operations use optimized resources");

        cards.getChildren().addAll(card1, card2, card3);

        content.getChildren().addAll(mainTitle, table, cards);
        return content;
    }

    private static VBox createCard(String icon, String title, String subtitle) {
        VBox box = new VBox(8);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-background-color: #0B0F2A ; -fx-border-radius: 10; -fx-background-radius: 10;");
        box.setPrefWidth(260);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(24));

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", 16));
        titleLabel.setStyle("-fx-font-weight: bold;");

        Label subtitleLabel = new Label(subtitle);
        subtitleLabel.setTextFill(Color.DARKGRAY);
        subtitleLabel.setFont(Font.font(13));

        box.getChildren().addAll(iconLabel, titleLabel, subtitleLabel);
        return box;
    }

    // POJO for table data
    public static class Mine {
        private final String name;
        private final String location;
        private final String status;
        private final String production;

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
    }
}
