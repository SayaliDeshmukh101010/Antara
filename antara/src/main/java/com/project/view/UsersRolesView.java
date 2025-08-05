package com.project.view;

import com.google.cloud.firestore.*;
import com.project.controller.FirebaseInitilizationAuth;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import java.util.List;

public class UsersRolesView {

    public static class UserData {
        private final SimpleStringProperty user;
        private final SimpleStringProperty email;
        private final SimpleStringProperty role;
        private final SimpleStringProperty status;

        public UserData(String user, String email, String role, String status) {
            this.user = new SimpleStringProperty(user);
            this.email = new SimpleStringProperty(email);
            this.role = new SimpleStringProperty(role);
            this.status = new SimpleStringProperty(status);
        }

        public String getUser() { return user.get(); }
        public void setUser(String value) { user.set(value); }

        public String getEmail() { return email.get(); }
        public void setEmail(String value) { email.set(value); }

        public String getRole() { return role.get(); }
        public void setRole(String value) { role.set(value); }

        public String getStatus() { return status.get(); }
        public void setStatus(String value) { status.set(value); }
    }

    public static VBox getView() {
        Label title = new Label("Users & Roles");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setStyle("-fx-text-fill: #f4dcc0;");

        TableView<UserData> table = new TableView<>();
        table.setPrefHeight(400);
        table.setEditable(true);

        // Initialize with empty data - will be populated from Firebase
        ObservableList<UserData> data = FXCollections.observableArrayList();

        // User column
        TableColumn<UserData, String> colUser = new TableColumn<>("User");
        colUser.setCellValueFactory(new PropertyValueFactory<>("user"));
        colUser.setCellFactory(TextFieldTableCell.forTableColumn());
        colUser.setOnEditCommit(event -> event.getRowValue().setUser(event.getNewValue()));

        // Email column
        TableColumn<UserData, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colEmail.setCellFactory(TextFieldTableCell.forTableColumn());
        colEmail.setOnEditCommit(event -> event.getRowValue().setEmail(event.getNewValue()));

        // Role column with dropdown
        TableColumn<UserData, String> colRole = new TableColumn<>("Role");
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        colRole.setCellFactory(ComboBoxTableCell.forTableColumn("User", "Delivery Person", "Admin"));
        colRole.setOnEditCommit(event -> event.getRowValue().setRole(event.getNewValue()));

        // Status column with dropdown
        TableColumn<UserData, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colStatus.setCellFactory(ComboBoxTableCell.forTableColumn("Active", "Inactive"));
        colStatus.setOnEditCommit(event -> event.getRowValue().setStatus(event.getNewValue()));

        table.setItems(data);
        table.getColumns().addAll(colUser, colEmail, colRole, colStatus);

        // Load data from Firebase
        loadUserData(data);

        VBox cards = new VBox(10);
        cards.setAlignment(Pos.CENTER);
        cards.setPadding(new Insets(10));

        cards.getChildren().addAll(
            createCard("Secure Access", "User accounts protected with security measures"),
            createCard("Role Assignment", "Users are assigned roles based on responsibilities"),
            createCard("Access Control", "Admins manage user privileges and actions")
        );

        VBox content = new VBox(20, title, table, cards);
        content.setPadding(new Insets(20));
        return content;
    }

   private static void loadUserData(ObservableList<UserData> data) {
    new Thread(() -> {
        try {
            FirebaseInitilizationAuth firebaseAuth = new FirebaseInitilizationAuth();
            
            // Load from Users collection
            List<QueryDocumentSnapshot> userDocs = firebaseAuth.getAllDocuments("Users");
            
            javafx.application.Platform.runLater(() -> {
                data.clear();
                
                if (userDocs == null || userDocs.isEmpty()) {
                    System.out.println("No user documents found in Firestore");
                    return;
                }
                
                for (QueryDocumentSnapshot doc : userDocs) {
                    try {
                        String name = doc.getString("name"); // Changed from "user" to "name"
                        String email = doc.getString("email");
                        String role = doc.getString("role");
                        String status = doc.getString("status");
                        
                        // Debug print
                        System.out.println("Loading user: " + name + ", " + email + ", " + role + ", " + status);
                        
                        // Validate required fields
                        if (email == null || email.isEmpty()) {
                            System.err.println("Skipping user with missing email: " + doc.getId());
                            continue;
                        }
                        
                        // Use defaults if not specified
                        if (name == null || name.isEmpty()) {
                            name = email.split("@")[0]; // Use email prefix as name if not provided
                        }
                        if (role == null || role.isEmpty()) {
                            role = "User";
                        }
                        if (status == null || status.isEmpty()) {
                            status = "Active";
                        }
                        
                        data.add(new UserData(name, email, role, status));
                    } catch (Exception e) {
                        System.err.println("Error processing user: " + doc.getId());
                        e.printStackTrace();
                    }
                }
                
                // Debug print
                System.out.println("Total users loaded: " + data.size());
                
                // Add empty row for adding new entries if needed
                if (data.isEmpty()) {
                    data.add(new UserData("", "", "User", "Active"));
                }
            });
        } catch (Exception e) {
            System.err.println("Error loading user data: " + e.getMessage());
            e.printStackTrace();
            javafx.application.Platform.runLater(() -> {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Data Loading Error");
                alert.setHeaderText(null);
                alert.setContentText("Failed to load user data: " + e.getMessage());
                alert.showAndWait();
            });
        }
    }).start();
}

    private static VBox createCard(String title, String description) {
        Label heading = new Label(title);
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        heading.setTextFill(Color.WHITE);

        Label desc = new Label(description);
        desc.setWrapText(true);
        desc.setTextFill(Color.WHITE);
        desc.setTextAlignment(TextAlignment.LEFT);

        VBox card = new VBox(5, heading, desc);
        card.setPadding(new Insets(10));
        card.setStyle("-fx-background-color: #0B0F2A ; -fx-border-color: #ddd; -fx-border-radius: 8; -fx-background-radius: 8;");
        return card;
    }
}