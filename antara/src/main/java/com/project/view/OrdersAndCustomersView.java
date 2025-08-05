package com.project.view;

import com.google.cloud.firestore.*;
import com.project.config.FirebaseIntialization;
import com.project.controller.FirebaseInitilizationAuth;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class OrdersAndCustomersView {

    public static String deliveryemail;

    public static VBox getView() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #1a1a2e;");

        // Header bar
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setSpacing(10);
        header.setPrefWidth(Double.MAX_VALUE);

        Label title = new Label("Orders & Customers");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setStyle("-fx-text-fill: #f4dcc0;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button historyButton = new Button("History of Orders");
        historyButton.setStyle("-fx-background-color: #2e7d32; -fx-text-fill: white;");
        historyButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        historyButton.setOnAction(e -> showOrdersPopup());

        header.getChildren().addAll(title, spacer, historyButton);

        // Delivery Persons Section
        Label deliveryTitle = new Label("Available Delivery Persons");
        deliveryTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        deliveryTitle.setStyle("-fx-text-fill: #f4dcc0;");

        FlowPane deliveryPersonsContainer = new FlowPane();
        deliveryPersonsContainer.setHgap(20);
        deliveryPersonsContainer.setVgap(20);
        deliveryPersonsContainer.setPadding(new Insets(20));
        
        // Load delivery persons from Firebase
        loadDeliveryPersons(deliveryPersonsContainer);

        ScrollPane deliveryScroll = new ScrollPane(deliveryPersonsContainer);
        deliveryScroll.setFitToWidth(true);
        deliveryScroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        VBox deliverySection = new VBox(10, deliveryTitle, deliveryScroll);
        deliverySection.setPadding(new Insets(20, 0, 20, 0));

        // Info Cards
        HBox cards = new HBox(100);
        cards.setPadding(new Insets(80, 0, 0, 0));

        VBox card1 = createCard("📋", "Efficient Processing", "Orders are processed within 24 hours");
        VBox card2 = createCard("🛡️", "Secure Payments", "Transactions processed securely");
        VBox card3 = createCard("🎧", "Real-time Support", "Customer inquiries handled promptly");

        cards.getChildren().addAll(card1, card2, card3);

        root.getChildren().addAll(header, deliverySection, cards);
        return root;
    }

    private static void loadDeliveryPersons(FlowPane container) {
        new Thread(() -> {
            try {
                FirebaseInitilizationAuth firebaseAuth = new FirebaseInitilizationAuth();
                List<QueryDocumentSnapshot> documents = firebaseAuth.getAllDocuments("Dilevery");
                
                javafx.application.Platform.runLater(() -> {
                    container.getChildren().clear();
                    
                    if (documents.isEmpty()) {
                        Label noData = new Label("No delivery persons registered yet");
                        noData.setStyle("-fx-text-fill: white;");
                        container.getChildren().add(noData);
                        return;
                    }
                    
                    for (QueryDocumentSnapshot doc : documents) {
                        try {
                            String name = doc.getString("name");
                            String email = doc.getString("email");
                            String city = doc.getString("city");
                            String vehicle = doc.getString("Vehicle");
                            String age = doc.getString("age");
                            String gender = doc.getString("Gender");
                            
                            VBox deliveryCard = createDeliveryPersonCard(
                                name, 
                                email, 
                                city, 
                                vehicle,
                                age,
                                gender
                            );

                            deliveryemail=email;
                            container.getChildren().add(deliveryCard);
                        } catch (Exception e) {
                            System.err.println("Error processing delivery person: " + e.getMessage());
                        }
                    }
                });
            } catch (Exception e) {
                javafx.application.Platform.runLater(() -> {
                    Label errorLabel = new Label("Error loading delivery persons: " + e.getMessage());
                    errorLabel.setStyle("-fx-text-fill: red;");
                    container.getChildren().add(errorLabel);
                });
                e.printStackTrace();
            }
        }).start();
    }

    private static VBox createDeliveryPersonCard(String name, String email, String city, 
                                              String vehicle, String age, String gender) {
        VBox card = new VBox(15);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: #16213e; -fx-background-radius: 10;");
        card.setPrefWidth(300);
        
        // Header with icon and name
        HBox header = new HBox(10);
        header.setAlignment(Pos.CENTER_LEFT);
        
        ImageView personIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/3135/3135715.png"));
        personIcon.setFitWidth(50);
        personIcon.setFitHeight(50);
        
        Circle clip = new Circle(25, 25, 25);
        personIcon.setClip(clip);
        
        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        nameLabel.setStyle("-fx-text-fill: white;");
        
        header.getChildren().addAll(personIcon, nameLabel);
        
        // Details section
        VBox details = new VBox(5);
        
        Label cityLabel = new Label("📍 " + city);
        Label vehicleLabel = new Label("🚚 " + vehicle);
        Label ageGenderLabel = new Label("👤 " + age + " years | " + gender);
        Label emailLabel = new Label("✉️ " + email);
        
        cityLabel.setStyle("-fx-text-fill: #e2e2e2;");
        vehicleLabel.setStyle("-fx-text-fill: #e2e2e2;");
        ageGenderLabel.setStyle("-fx-text-fill: #e2e2e2;");
        emailLabel.setStyle("-fx-text-fill: #e2e2e2;");
        
        details.getChildren().addAll(cityLabel, vehicleLabel, ageGenderLabel, emailLabel);
        
        // Assign button
        Button assignBtn = new Button("Assign Delivery");
        assignBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        assignBtn.setMaxWidth(Double.MAX_VALUE);
        assignBtn.setOnAction(e -> showAssignPopup(name,email));
        
        card.getChildren().addAll(header, details, assignBtn);
        return card;
    }

    private static void showAssignPopup(String deliveryPersonName,String deliverypersonemail) {
    Stage popup = new Stage();
    popup.initModality(Modality.APPLICATION_MODAL);
    popup.setTitle("Assign Order to " + deliveryPersonName);

    VBox box = new VBox(20);
    box.setPadding(new Insets(30));
    box.setAlignment(Pos.CENTER);
    box.setStyle("-fx-background-color: #1a1a2e;");

    Label instruction = new Label("Enter Order ID to assign:");
    instruction.setFont(Font.font("Arial", FontWeight.BOLD, 16));
    instruction.setTextFill(Color.WHITE);

    TextField orderIdField = new TextField();
    orderIdField.setPromptText("Order ID");
    orderIdField.setPrefWidth(200);
    orderIdField.setStyle("-fx-background-color: #16213e; -fx-text-fill: white;");

    HBox buttonBox = new HBox(10);
    buttonBox.setAlignment(Pos.CENTER);

    Button assignButton = new Button("Assign");
    assignButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
    assignButton.setOnAction(e -> {
    String orderId = orderIdField.getText().trim();
    if (orderId.isEmpty()) {
        showAlert("Error", "Please enter an order ID");
        return;
    }
    
    if (!orderId.matches("ORD-\\d+")) {
        showAlert("Invalid Format", "Order ID must be in format ORD-123456");
        return;
    }
    
    fetchAndAssignOrder(orderId, deliveryPersonName,deliverypersonemail, popup);
});

    Button cancelButton = new Button("Cancel");
    cancelButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");
    cancelButton.setOnAction(e -> popup.close());

    buttonBox.getChildren().addAll(assignButton, cancelButton);

    box.getChildren().addAll(instruction, orderIdField, buttonBox);
    
    Scene scene = new Scene(box, 400, 200);
    popup.setScene(scene);
    popup.showAndWait();
}

private static void fetchAndAssignOrder(String orderId, String deliveryPersonName, String deliverypersonemail, Stage popup) {
    new Thread(() -> {
        try {
            System.out.println("Processing order: " + orderId);
            
            // Get the order document
            DocumentReference docRef = FirebaseIntialization.db
                .collection("Customer_Notify_Admin")
                .document(orderId);
            
            DocumentSnapshot orderDoc = docRef.get().get();
            
            if (!orderDoc.exists()) {
                Platform.runLater(() -> {
                    showAlert("Order Not Found", 
                        "No order found with ID: " + orderId + 
                        "\nPlease check the ID and try again.");
                });
                return;
            }

            // Check if already assigned
            String currentStatus = orderDoc.getString("Status");
            if (currentStatus != null && currentStatus.contains("Assigned")) {
                Platform.runLater(() -> {
                    showAlert("Already Assigned", 
                        "This order is already assigned to: " + 
                        orderDoc.getString("assignedDeliveryPerson"));
                });
                return;
            }

            // Find the delivery person document by email
            Query query = FirebaseIntialization.db.collection("Dilevery")
                .whereEqualTo("email", deliverypersonemail)
                .limit(1);
            
            QuerySnapshot querySnapshot = query.get().get();
            
            if (querySnapshot.isEmpty()) {
                Platform.runLater(() -> {
                    showAlert("Delivery Person Not Found", 
                        "No delivery person found with email: " + deliverypersonemail);
                });
                return;
            }

            // Get the delivery person document
            DocumentSnapshot deliveryPersonDoc = querySnapshot.getDocuments().get(0);
            String deliveryPersonDocId = deliveryPersonDoc.getId(); // Get the document ID
            DocumentReference deliveryPersonRef = FirebaseIntialization.db
                .collection("Dilevery")
                .document(deliveryPersonDocId); // Use the document ID

            // Prepare updates for the order
            Map<String, Object> orderData = orderDoc.getData();
            Map<String, Object> updates = new HashMap<>();
            
            // Fields to add/update
            updates.put("assignedDelivery", deliverypersonemail);
            updates.put("assignedDeliveryPerson", deliveryPersonName);
            updates.put("assignedTimestamp", FieldValue.serverTimestamp());
            updates.put("deliveryStatus", "Pending");
            updates.put("Status", "Assigned to " + deliveryPersonName);
            updates.put("isAssigned", true);

            // Create a new document in assigned_orders collection
            DocumentReference assignedOrderRef = FirebaseIntialization.db
                .collection("assigned_orders")
                .document(orderId);
            
            // Copy all order data and add assignment info
            Map<String, Object> assignedOrderData = new HashMap<>(orderData);
            assignedOrderData.putAll(updates);
            assignedOrderData.put("originalCollection", "Customer_Notify_Admin");

            // Perform all operations in a batch
            WriteBatch batch = FirebaseIntialization.db.batch();
            
            // 1. Update original order document
            batch.update(docRef, updates);
            
            // 2. Create new document in assigned_orders
            batch.set(assignedOrderRef, assignedOrderData);
            
            // 3. Update delivery person's document
            batch.update(deliveryPersonRef, 
                "assignedOrders", FieldValue.arrayUnion(orderId),
                "available", false
            );
            
            // Commit the batch
            batch.commit().get();

            Platform.runLater(() -> {
                showAlert("Success", "Order " + orderId + " successfully assigned to " + deliveryPersonName);
                popup.close();
            });

        } catch (Exception e) {
            Platform.runLater(() -> {
                showAlert("Error", "Failed to process order: " + e.getMessage());
                e.printStackTrace();
            });
        }
    }).start();

    new Thread(() -> {
        try {
            System.out.println("Processing order: " + orderId);
            
            // Get the order document
            DocumentReference docRef = FirebaseIntialization.db
                .collection("Customer_Notify_Admin")
                .document(orderId);
            
            DocumentSnapshot orderDoc = docRef.get().get();
            
            if (!orderDoc.exists()) {
                Platform.runLater(() -> {
                    showAlert("Order Not Found", 
                        "No order found with ID: " + orderId + 
                        "\nPlease check the ID and try again.");
                });
                return;
            }

            // Check if already assigned
            String currentStatus = orderDoc.getString("Status");
            if (currentStatus != null && currentStatus.contains("Assigned")) {
                Platform.runLater(() -> {
                    showAlert("Already Assigned", 
                        "This order is already assigned to: " + 
                        orderDoc.getString("assignedDeliveryPerson"));
                });
                return;
            }

            // Find the delivery person document by email
            Query query = FirebaseIntialization.db.collection("Dilevery")
                .whereEqualTo("email", deliverypersonemail)
                .limit(1);
            
            QuerySnapshot querySnapshot = query.get().get();
            
            if (querySnapshot.isEmpty()) {
                Platform.runLater(() -> {
                    showAlert("Delivery Person Not Found", 
                        "No delivery person found with email: " + deliverypersonemail);
                });
                return;
            }

            // Get the delivery person document
            DocumentSnapshot deliveryPersonDoc = querySnapshot.getDocuments().get(0);
            DocumentReference deliveryPersonRef = deliveryPersonDoc.getReference();

            // Prepare updates for the order
            Map<String, Object> orderData = orderDoc.getData();
            Map<String, Object> updates = new HashMap<>();
            
            // Fields to add/update
            updates.put("assignedDelivery", deliverypersonemail);
            updates.put("assignedDeliveryPerson", deliveryPersonName);
            updates.put("assignedTimestamp", FieldValue.serverTimestamp());
            updates.put("deliveryStatus", "Pending");
            updates.put("Status", "Assigned to " + deliveryPersonName);
            updates.put("isAssigned", true);

            // Create a new document in assigned_orders collection
            DocumentReference assignedOrderRef = FirebaseIntialization.db
                .collection("assigned_orders")
                .document(orderId);
            
            // Copy all order data and add assignment info
            Map<String, Object> assignedOrderData = new HashMap<>(orderData);
            assignedOrderData.putAll(updates);
            assignedOrderData.put("originalCollection", "Customer_Notify_Admin");

            // Perform all operations in a batch
            WriteBatch batch = FirebaseIntialization.db.batch();
            
            // 1. Update original order document
            batch.update(docRef, updates);
            
            // 2. Create new document in assigned_orders
            batch.set(assignedOrderRef, assignedOrderData);
            
            // 3. Update delivery person's document
            batch.update(deliveryPersonRef, 
                "assignedOrders", FieldValue.arrayUnion(orderId),
                "available", false
            );
            
            // Commit the batch
            batch.commit().get();

            Platform.runLater(() -> {
                showAlert("Success", "Order " + orderId + " successfully assigned to " + deliveryPersonName);
                popup.close();
            });

        } catch (Exception e) {
            Platform.runLater(() -> {
                showAlert("Error", "Failed to process order: " + e.getMessage());
                e.printStackTrace();
            });
        }
    }).start();

    new Thread(() -> {
        try {
            // Get the document directly by ID
            DocumentReference docRef = FirebaseIntialization.db
                .collection("Customer_Notify_Admin")
                .document(orderId);
            
            DocumentSnapshot orderDoc = docRef.get().get();
            
            if (!orderDoc.exists()) {
                Platform.runLater(() -> {
                    showAlert("Order Not Found", 
                        "No order found with ID: " + orderId + 
                        "\nPlease check the ID and try again.");
                });
                return;
            }

            // Debug output
            System.out.println("Found document ID: " + orderDoc.getId());
            System.out.println("Order data: " + orderDoc.getData());

            String currentStatus = orderDoc.getString("Status");
            System.out.println("current status "+currentStatus);
            if (currentStatus != null && currentStatus.contains("Assigned")) {
                Platform.runLater(() -> {
                    showAlert("Already Assigned", 
                        "This order is already assigned to: " + 
                        orderDoc.getString("assignedDeliveryPerson"));
                });
                return;
            }

            // Get all fields from the original order document
            Map<String, Object> orderData = orderDoc.getData();
            
            // Create a new document in assigned_orders collection
            DocumentReference assignedOrderRef = FirebaseIntialization.db
                .collection("assigned_orders")
                .document(orderId);
            
            // Add additional assignment information
           orderData.put("assignedDelivery", deliverypersonemail);
            orderData.put("assignedDeliveryPerson", deliveryPersonName);
            
            orderData.put("assignedTimestamp", FieldValue.serverTimestamp());
            orderData.put("deliveryStatus", "Pending");
            orderData.put("originalCollection", "Customer_Notify_Admin");
            
            // Update the original document with assignment status
            Map<String, Object> updates = new HashMap<>();
            updates.put("Status", "Assigned to " + deliveryPersonName);
            updates.put("assignedDeliveryPerson", deliveryPersonName);
            updates.put("assignedTimestamp", FieldValue.serverTimestamp());
            updates.put("deliveryStatus", "Pending");
            updates.put("isAssigned", true);

            // Update the delivery person's document
            DocumentReference deliveryPersonRef = FirebaseIntialization.db
                .collection("Dilevery")
                .document(deliveryPersonName);
            
            // Perform all operations in a batch for atomicity
            WriteBatch batch = FirebaseIntialization.db.batch();
            
            // 1. Update original order document
            batch.update(docRef, updates);
            
            // 2. Create new document in assigned_orders
            batch.set(assignedOrderRef, orderData);
            
            // 3. Update delivery person's document
            batch.update(deliveryPersonRef, 
                "assignedOrders", FieldValue.arrayUnion(orderId),
                "available", false
            );
            
            batch.commit().get();

            Platform.runLater(() -> {
                showAlert("Success", "Order " + orderId + " assigned to " + deliveryPersonName + 
                    "\nOrder details copied to assigned_orders collection.");
                popup.close();
            });

        } catch (Exception e) {
            Platform.runLater(() -> {
                showAlert("Error", "Failed to process order: " + e.getMessage());
            });
            e.printStackTrace();
        }
    }).start();
}
// Add this helper method to validate order ID format
private static boolean isValidOrderId(String orderId) {
    // Example validation: ORD- followed by numbers
    return orderId != null && orderId.matches("ORD-\\d+");
}

private static void showAlert(String title, String message) {
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
}
    private static void showOrdersPopup() {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Order History");
        popupStage.getIcons().add(new Image("https://cdn-icons-png.flaticon.com/512/3144/3144456.png"));

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #1a1a2e;");
        layout.getChildren().add(createOrdersTable());

        Scene scene = new Scene(layout, 850, 400);
        popupStage.setScene(scene);
        popupStage.showAndWait();
    }

    private static TableView<Order> createOrdersTable() {
        TableView<Order> table = new TableView<>();
        table.setStyle("-fx-background-color: #16213e;");
        table.setItems(FXCollections.observableArrayList(
                new Order("Mr. Green", "Miami", "$25,000", "Completed"),
                new Order("Michelle", "San Jose", "$40,000", "Completed"),
                new Order("Rider", "Seattle", "$20,000", "Completed"),
                new Order("Mr. Khan", "Paris", "$50,000", "Completed"),
                new Order("Mr. James", "Houston", "$30,000", "Completed")
        ));

        // Custom cell factory for styling
        javafx.util.Callback<TableColumn<Order, String>, TableCell<Order, String>> cellFactory =
                column -> new TableCell<Order, String>() {
                    @Override
                    protected void updateItem(String item, boolean empty) {
                        super.updateItem(item, empty);
                        if (item == null || empty) {
                            setText(null);
                        } else {
                            setText(item);
                            setTextFill(Color.WHITE);
                        }
                    }
                };

        TableColumn<Order, String> col1 = new TableColumn<>("Customer");
        col1.setCellValueFactory(new PropertyValueFactory<>("name"));
        col1.setCellFactory(cellFactory);
        col1.setPrefWidth(200);
        col1.setStyle("-fx-background-color: #0f3460; -fx-text-fill: white;");

        TableColumn<Order, String> col2 = new TableColumn<>("Address");
        col2.setCellValueFactory(new PropertyValueFactory<>("address"));
        col2.setCellFactory(cellFactory);
        col2.setPrefWidth(200);
        col2.setStyle("-fx-background-color: #0f3460; -fx-text-fill: white;");

        TableColumn<Order, String> col3 = new TableColumn<>("Order Amount");
        col3.setCellValueFactory(new PropertyValueFactory<>("amount"));
        col3.setCellFactory(cellFactory);
        col3.setPrefWidth(200);
        col3.setStyle("-fx-background-color: #0f3460; -fx-text-fill: white;");

        TableColumn<Order, String> col4 = new TableColumn<>("Delivery Status");
        col4.setCellValueFactory(new PropertyValueFactory<>("status"));
        col4.setCellFactory(cellFactory);
        col4.setPrefWidth(200);
        col4.setStyle("-fx-background-color: #0f3460; -fx-text-fill: white;");

        table.getColumns().addAll(col1, col2, col3, col4);
        return table;
    }

    private static VBox createCard(String icon, String title, String subtitle) {
        VBox box = new VBox(15);
        box.setPadding(new Insets(20));
        box.setStyle("-fx-background-color: #16213e; -fx-background-radius: 10;");
        box.setPrefWidth(260);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(24));
        iconLabel.setStyle("-fx-text-fill: #f8b500;");

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titleLabel.setStyle("-fx-text-fill: white;");

        Label subtitleLabel = new Label(subtitle);
        subtitleLabel.setTextFill(Color.LIGHTGRAY);
        subtitleLabel.setFont(Font.font(13));
        subtitleLabel.setWrapText(true);

        box.getChildren().addAll(iconLabel, titleLabel, subtitleLabel);
        return box;
    }

    public static class Order {
        private final String name;
        private final String address;
        private final String amount;
        private final String status;

        public Order(String name, String address, String amount, String status) {
            this.name = name;
            this.address = address;
            this.amount = amount;
            this.status = status;
        }

        public String getName() { return name; }
        public String getAddress() { return address; }
        public String getAmount() { return amount; }
        public String getStatus() { return status; }
    }
}