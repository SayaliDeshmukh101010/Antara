package com.project.view;

import com.google.cloud.firestore.*;
import com.project.config.FirebaseIntialization;
import com.project.controller.FirebaseInitilizationAuth;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Notifications {

    private List<Notification> notifications = new ArrayList<>();
    private VBox notificationContainer;
    private Label unreadCountLabel;
    private boolean showOnlyUnreadFlag = false;

    public Notifications() {
        // Constructor now empty - initialization happens in createView()
    }

    public static VBox getView() {
        Notifications instance = new Notifications();
        return instance.createView();
    }

    private void loadNotificationsFromFirebase() {
        // Show loading indicator
        notificationContainer.getChildren().clear();
        notificationContainer.getChildren().add(new Label("Loading notifications..."));
        
        // Run in background thread to avoid blocking UI
        new Thread(() -> {
            try {
                FirebaseInitilizationAuth firebaseAuth = new FirebaseInitilizationAuth();
                List<QueryDocumentSnapshot> documents = firebaseAuth.getAllDocuments("Customer_Notify_Admin");
                
                // Update UI on JavaFX Application Thread
                Platform.runLater(() -> {
                    notifications.clear();
                    
                    if (documents.isEmpty()) {
                        notificationContainer.getChildren().clear();
                        notificationContainer.getChildren().add(
                            new Label("No notifications found"));
                        return;
                    }
                    
                    for (QueryDocumentSnapshot doc : documents) {
                        try {
                            // Add null checks for all fields
                            String orderId = doc.getString("OrderId");
                            if (orderId == null) {
                                System.err.println("Document " + doc.getId() + " has null OrderId");
                                continue; // Skip this document
                            }
                            
                            Notification notification = new Notification(
                                orderId,
                                doc.getString("OrderName"),
                                doc.getString("CustomerName"),
                                doc.getString("CustomerEmail"),
                                doc.getString("Date"),
                                doc.getDouble("TotalAmount") != null ? doc.getDouble("TotalAmount") : 0.0,
                                doc.getBoolean("Read") != null ? doc.getBoolean("Read") : false
                            );
                            
                            List<Map<String, String>> stones = 
                                (List<Map<String, String>>) doc.get("Stones");
                            if (stones != null) {
                                notification.setStoneDetails(stones);
                            }
                            
                            notifications.add(notification);
                        } catch (Exception e) {
                            System.err.println("Error processing document " + doc.getId());
                            e.printStackTrace();
                        }
                    }
                    
                    refreshNotifications(showOnlyUnreadFlag);
                    updateUnreadCount();
                });
                
            } catch (Exception e) {
                Platform.runLater(() -> {
                    notificationContainer.getChildren().clear();
                    notificationContainer.getChildren().add(
                        new Label("Error loading notifications: " + e.getMessage()));
                    System.err.println("Firestore error: " + e.getMessage());
                });
                e.printStackTrace();
            }
        }).start();
    }

    private VBox createView() {
        VBox mainContainer = new VBox();
        mainContainer.setPadding(new Insets(20));
        mainContainer.setSpacing(20);
        mainContainer.setStyle("-fx-background-color: #f5f5f5;");

        // Header
        Label headerLabel = new Label("ORDER NOTIFICATIONS");
        headerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        headerLabel.setTextFill(Color.web("#00008B"));
        headerLabel.setPadding(new Insets(0, 0, 10, 0));

        // Filter buttons
        HBox filterBox = new HBox(10);
        filterBox.setAlignment(Pos.CENTER_LEFT);
        Button showAllButton = new Button("All Notifications");
        // Button showUnreadButton = new Button("Unread Only");
        
        showAllButton.setStyle("-fx-background-color: #3f51b5; -fx-text-fill: white;");
        // showUnreadButton.setStyle("-fx-background-color: #f5f5f5; -fx-text-fill: #3f51b5; -fx-border-color: #3f51b5;");
        
        showAllButton.setOnAction(e -> {
            showOnlyUnreadFlag = false;
            refreshNotifications(false);
            showAllButton.setStyle("-fx-background-color: #3f51b5; -fx-text-fill: white;");
           // showUnreadButton.setStyle("-fx-background-color: #f5f5f5; -fx-text-fill: #3f51b5; -fx-border-color: #3f51b5;");
        });
        
        // showUnreadButton.setOnAction(e -> {
        //     showOnlyUnreadFlag = true;
        //     refreshNotifications(true);
        //     showUnreadButton.setStyle("-fx-background-color: #3f51b5; -fx-text-fill: white;");
        //     showAllButton.setStyle("-fx-background-color: #f5f5f5; -fx-text-fill: #3f51b5; -fx-border-color: #3f51b5;");
        // });

        filterBox.getChildren().addAll(showAllButton);

        // Initialize notification container
        notificationContainer = new VBox(15);
        notificationContainer.setPadding(new Insets(10));

        ScrollPane scrollPane = new ScrollPane(notificationContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: #f5f5f5; -fx-border-color: #f5f5f5;");
        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        // Bottom panel
        HBox bottomPanel = new HBox(10);
        bottomPanel.setAlignment(Pos.CENTER_RIGHT);
        bottomPanel.setPadding(new Insets(10, 0, 0, 0));

        unreadCountLabel = new Label();
        updateUnreadCount();
        unreadCountLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Button clearAllButton = new Button("Mark All as Read");
        clearAllButton.setStyle("-fx-background-color: #3f51b5; -fx-text-fill: white;");
        clearAllButton.setOnAction(e -> markAllAsRead());

        bottomPanel.getChildren().addAll(unreadCountLabel, clearAllButton);

        mainContainer.getChildren().addAll(headerLabel, filterBox, scrollPane, bottomPanel);

        // Load notifications after UI is set up
        loadNotificationsFromFirebase();

        return mainContainer;
    }

    private void refreshNotifications(boolean showOnlyUnread) {
        notificationContainer.getChildren().clear();

        for (Notification notification : notifications) {
            if (!showOnlyUnread || !notification.isRead()) {
                HBox notificationBox = createNotificationBox(notification);
                notificationContainer.getChildren().add(notificationBox);
            }
        }
    }

    private HBox createNotificationBox(Notification notification) {
        HBox box = new HBox(15);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(15));
        box.setStyle(getNotificationStyle(notification));
        box.setMaxWidth(Double.MAX_VALUE);

        // Left part - icon
        VBox iconBox = new VBox();
        iconBox.setAlignment(Pos.CENTER);
        iconBox.setMinWidth(40);

        Label iconLabel = new Label("!");
        iconLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        iconLabel.setTextFill(Color.WHITE);
        iconBox.getChildren().add(iconLabel);

        // Middle part - content
        VBox contentBox = new VBox(5);
        contentBox.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(contentBox, Priority.ALWAYS);

        // Safely handle null orderId
        String orderId = notification.getOrderId() != null ? notification.getOrderId() : "N/A";
        String shortId = orderId.length() > 8 
            ? "..." + orderId.substring(orderId.length() - 5) 
            : orderId;
        
        Label orderLabel = new Label("Order #" + shortId);
        orderLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        // Safely handle other potentially null fields
        String customerName = notification.getCustomerName() != null ? notification.getCustomerName() : "Unknown";
        String customerEmail = notification.getCustomerEmail() != null ? notification.getCustomerEmail() : "Unknown";
        String date = notification.getDate() != null ? notification.getDate() : "Unknown";
        Double totalAmount = notification.getTotalAmount();

        Label customerLabel = new Label("Customer: " + customerName);
        Label emailLabel = new Label("Email: " + customerEmail);
        Label dateLabel = new Label("Date: " + date);
        Label amountLabel = new Label("Total: ₹" + totalAmount);
        
        // Stone details - handle null case
        StringBuilder stonesBuilder = new StringBuilder("Stones: ");
        List<Map<String, String>> stoneDetails = notification.getStoneDetails();
        if (stoneDetails != null) {
            for (Map<String, String> stone : stoneDetails) {
                String name = stone.get("name") != null ? stone.get("name") : "Unknown";
                String id = stone.get("id") != null ? stone.get("id") : "Unknown";
                stonesBuilder.append(name).append(" (").append(id).append("), ");
            }
        }
        String stonesText = stonesBuilder.toString();
        if (stonesText.endsWith(", ")) {
            stonesText = stonesText.substring(0, stonesText.length() - 2);
        }
        Label stonesLabel = new Label(stonesText);
        stonesLabel.setWrapText(true);

        contentBox.getChildren().addAll(
            orderLabel, customerLabel, emailLabel, 
            dateLabel, amountLabel, stonesLabel
        );

        // Right part - mark as read button
        if (!notification.isRead()) {
            Button markReadButton = new Button("✓");
            markReadButton.setStyle("-fx-background-radius: 15; -fx-min-width: 30; -fx-min-height: 30; " +
                                  "-fx-background-color: #4CAF50; -fx-text-fill: white;");
            markReadButton.setOnAction(e -> {
                markAsRead(notification.getOrderId());
                notification.setRead(true);
                refreshNotifications(showOnlyUnreadFlag);
                updateUnreadCount();
            });
            
            StackPane buttonContainer = new StackPane(markReadButton);
            StackPane.setAlignment(markReadButton, Pos.CENTER_RIGHT);
            box.getChildren().addAll(iconBox, contentBox, buttonContainer);
        } else {
            box.getChildren().addAll(iconBox, contentBox);
        }

        return box;
    }

   private void markAsRead(String orderId) {
    new Thread(() -> {
        try {
            DocumentReference docRef = FirebaseIntialization.db
                .collection("Customer_Notify_Admin")
                .document(orderId);
            
            // Use update() instead of set() to preserve existing fields
            Map<String, Object> updates = new HashMap<>();
            updates.put("Read", true);
            
            docRef.update(updates).get(); // Wait for completion
            
            System.out.println("Successfully marked order " + orderId + " as read");
        } catch (Exception e) {
            Platform.runLater(() -> {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Update Error");
                alert.setContentText("Failed to mark as read: " + e.getMessage());
                alert.showAndWait();
            });
            e.printStackTrace();
        }
    }).start();
}

    private String getNotificationStyle(Notification notification) {
        String baseStyle = "-fx-background-radius: 5; -fx-border-radius: 5; -fx-border-width: 1; " +
                         "-fx-border-color: #e0e0e0; -fx-padding: 15; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 0);";
        
        if (notification.isRead()) {
            return baseStyle + " -fx-background-color: white;";
        } else {
            return baseStyle + " -fx-background-color: #E3F2FD;";
        }
    }

    private void updateUnreadCount() {
        long unreadCount = notifications.stream().filter(n -> !n.isRead()).count();
        unreadCountLabel.setText(unreadCount + " unread notifications");
    }

   private void markAllAsRead() {
    new Thread(() -> {
        try {
            WriteBatch batch = FirebaseIntialization.db.batch();
            
            for (Notification notification : notifications) {
                if (!notification.isRead()) {
                    DocumentReference docRef = FirebaseIntialization.db
                        .collection("Customer_Notify_Admin")
                        .document(notification.getOrderId());
                    
                    batch.update(docRef, "Read", true);
                    notification.setRead(true);
                }
            }
            
            batch.commit().get(); // Commit all updates at once
            
            Platform.runLater(() -> {
                refreshNotifications(showOnlyUnreadFlag);
                updateUnreadCount();
            });
            
        } catch (Exception e) {
            Platform.runLater(() -> {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Update Error");
                alert.setContentText("Failed to mark all as read: " + e.getMessage());
                alert.showAndWait();
            });
            e.printStackTrace();
        }
    }).start();
}

    private static class Notification {
        private String orderId;
        private String orderName;
        private String customerName;
        private String customerEmail;
        private String date;
        private double totalAmount;
        private boolean isRead;
        private List<Map<String, String>> stoneDetails;

        public Notification(String orderId, String orderName, String customerName, 
                          String customerEmail, String date, double totalAmount, 
                          boolean isRead) {
            this.orderId = orderId;
            this.orderName = orderName;
            this.customerName = customerName;
            this.customerEmail = customerEmail;
            this.date = date;
            this.totalAmount = totalAmount;
            this.isRead = isRead;
            this.stoneDetails = new ArrayList<>();
        }

        public String getOrderId() { return orderId; }
        public String getOrderName() { return orderName; }
        public String getCustomerName() { return customerName; }
        public String getCustomerEmail() { return customerEmail; }
        public String getDate() { return date; }
        public double getTotalAmount() { return totalAmount; }
        public boolean isRead() { return isRead; }
        public void setRead(boolean read) { isRead = read; }
        public List<Map<String, String>> getStoneDetails() { return stoneDetails; }
        public void setStoneDetails(List<Map<String, String>> stoneDetails) { 
            this.stoneDetails = stoneDetails; 
        }
    }
}