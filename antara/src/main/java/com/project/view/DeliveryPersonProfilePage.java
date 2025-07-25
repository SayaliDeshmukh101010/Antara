// package com.project.view;

// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Node;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.FileChooser;
// import javafx.stage.Stage;

// import java.io.File;
// import java.util.List;

// import com.google.cloud.firestore.QueryDocumentSnapshot;
// import com.project.config.FirebaseIntialization;

// public class DeliveryPersonProfilePage {
//      List<QueryDocumentSnapshot> documents;

//     private TextField createStyledTextField() {
//         TextField tf = new TextField();
//         tf.setPromptText("Enter here...");
//         tf.setStyle("-fx-background-color: white; -fx-text-fill: #333; -fx-border-radius: 5; -fx-background-radius: 5; -fx-border-color: #ccc;");
//         return tf;
//     }

//     private PasswordField createStyledPasswordField() {
//         PasswordField pf = new PasswordField();
//         pf.setPromptText("Enter password...");
//         pf.setStyle("-fx-background-color: white; -fx-text-fill: #333; -fx-border-radius: 5; -fx-background-radius: 5; -fx-border-color: #ccc;");
//         return pf;
//     }

//     private Label createStyledLabel(String text) {
//         Label label = new Label(text);
//         label.setFont(Font.font("Georgia", FontWeight.BOLD, 14));
//         label.setTextFill(Color.web("#4e342e")); // Earthy brown label color
//         return label;
//     }

//     public Stage deliveryPerson(Stage primaryStage) {
//         ScrollPane scrollPane = new ScrollPane();
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background: #172a57ff;"); // Astrological background color

//         VBox root = new VBox(30);
//         root.setPadding(new Insets(30));
//         root.setAlignment(Pos.TOP_CENTER);
//         root.setStyle("-fx-background-color: #172a57ff;"); // Same background

//         Label title = new Label("Delivery Person Profile");
//         title.setFont(Font.font("Georgia", FontWeight.BOLD, 26));
//         title.setTextFill(Color.web("#6a1b9a")); // Deep purple title

//         GridPane formGrid = new GridPane();
//         formGrid.setHgap(30);
//         formGrid.setVgap(20);
//         formGrid.setAlignment(Pos.CENTER);
//         formGrid.setPadding(new Insets(30));

//         int row = 0;

//         ImageView profileImageView = new ImageView();
//         profileImageView.setFitWidth(100);
//         profileImageView.setFitHeight(100);

//         Button uploadButton = new Button("Upload Photo");
//         File[] selectedImage = {null};
//         uploadButton.setOnAction(e -> {
//             FileChooser fileChooser = new FileChooser();
//             fileChooser.setTitle("Select Image");
//             File file = fileChooser.showOpenDialog(primaryStage);
//             if (file != null) {
//                 selectedImage[0] = file;
//                 profileImageView.setImage(new Image(file.toURI().toString()));
//             }
//         });

//         VBox imageBox = new VBox(10, profileImageView, uploadButton);
//         imageBox.setAlignment(Pos.CENTER_LEFT);
//         formGrid.add(createStyledLabel("Profile Photo*:"), 0, row);
//         formGrid.add(imageBox, 1, row++);

//         // Fields
//         TextField nameField = createStyledTextField();
//         TextField phoneField = createStyledTextField();
//         TextField emailField = createStyledTextField();
//         TextField countryField = createStyledTextField();
//         TextField addressField = createStyledTextField();
//         TextField zoneField = createStyledTextField();
//         TextField idNumberField = createStyledTextField();
//         TextField vehicleType = createStyledTextField();
//         TextField vehicleNumber = createStyledTextField();
//         TextField availableFrom = createStyledTextField();
//         TextField availableTo = createStyledTextField();
//         TextField experienceField = createStyledTextField();
//         PasswordField passwordField = createStyledPasswordField();
//         DatePicker dobPicker = new DatePicker();

//         ComboBox<String> genderBox = new ComboBox<>();
//         genderBox.getItems().addAll("Male", "Female", "Other");
//         genderBox.setPromptText("Select Gender");
//         genderBox.setStyle("-fx-background-color: white; -fx-border-color: #ccc;");

//         ToggleGroup workTypeGroup = new ToggleGroup();
//         RadioButton partTime = new RadioButton("Part Time");
//         RadioButton fullTime = new RadioButton("Full Time");
//         partTime.setToggleGroup(workTypeGroup);
//         fullTime.setToggleGroup(workTypeGroup);

//         HBox workTypeBox = new HBox(15, partTime, fullTime);
//         workTypeBox.setAlignment(Pos.CENTER_LEFT);

//         VBox zonesBox = new VBox(8);
//         CheckBox zoneA = new CheckBox("Zone A");
//         CheckBox zoneB = new CheckBox("Zone B");
//         CheckBox zoneC = new CheckBox("Zone C");
//         zonesBox.getChildren().addAll(zoneA, zoneB, zoneC);

//         // Add fields to grid
//         formGrid.add(createStyledLabel("Full Name*:"), 0, row);
//         formGrid.add(nameField, 1, row++);
//         formGrid.add(createStyledLabel("Phone Number*:"), 0, row);
//         formGrid.add(phoneField, 1, row++);
//         formGrid.add(createStyledLabel("Email*:"), 0, row);
//         formGrid.add(emailField, 1, row++);
//         formGrid.add(createStyledLabel("Country*:"), 0, row);
//         formGrid.add(countryField, 1, row++);
//         formGrid.add(createStyledLabel("Gender*:"), 0, row);
//         formGrid.add(genderBox, 1, row++);
//         formGrid.add(createStyledLabel("Address*:"), 0, row);
//         formGrid.add(addressField, 1, row++);
//         formGrid.add(createStyledLabel("Delivery Zone*:"), 0, row);
//         formGrid.add(zoneField, 1, row++);
//         formGrid.add(createStyledLabel("Work Type*:"), 0, row);
//         formGrid.add(workTypeBox, 1, row++);
//         formGrid.add(createStyledLabel("Government ID No.*:"), 0, row);
//         formGrid.add(idNumberField, 1, row++);
//         formGrid.add(createStyledLabel("Date of Birth*:"), 0, row);
//         formGrid.add(dobPicker, 1, row++);
//         formGrid.add(createStyledLabel("Vehicle Type*:"), 0, row);
//         formGrid.add(vehicleType, 1, row++);
//         formGrid.add(createStyledLabel("Vehicle Number*:"), 0, row);
//         formGrid.add(vehicleNumber, 1, row++);
//         formGrid.add(createStyledLabel("Available From*:"), 0, row);
//         formGrid.add(availableFrom, 1, row++);
//         formGrid.add(createStyledLabel("Available To*:"), 0, row);
//         formGrid.add(availableTo, 1, row++);
//         formGrid.add(createStyledLabel("Experience (months)*:"), 0, row);
//         formGrid.add(experienceField, 1, row++);
//         formGrid.add(createStyledLabel("Set Password*:"), 0, row);
//         formGrid.add(passwordField, 1, row++);
//         formGrid.add(createStyledLabel("Preferred Zones*:"), 0, row);

//         formGrid.add(zonesBox, 1, row++);

        
//                 //try {
//                   //  documents = getAllDocuments("Dilevery");
//                     //if (!documents.isEmpty()) {
//                       //  QueryDocumentSnapshot doc = documents.get(0); // First user for now
//                         //nameField.setText(doc.getString("name"));
//                         //phoneField.setText(doc.getString("Mobile Number"));
//                         //emailField.setText(doc.getString("email"));
//                         //genderBox.setValue(doc.getString("Gender"));
//                         //dobPicker.setText(doc.getValue("DOB"));
//                         //locationField.setText(doc.getString("Location"));
//                         //altMobileField.setText(doc.getString("Alternate Moblie"));
//                         //hintNameField.setText(doc.getString("HintName"));
//                     //}
//                 //} catch (Exception ex) {
//                 //    ex.printStackTrace();
//                // }

//         // Save button
//         Button saveButton = new Button("Save Profile");
//         saveButton.setFont(Font.font("Georgia", FontWeight.BOLD, 14));
//         saveButton.setStyle("-fx-background-color: #6a1b9a; -fx-text-fill: white; -fx-background-radius: 6;");
//         saveButton.setOnAction(e -> {
//             if (nameField.getText().isEmpty() || phoneField.getText().isEmpty() || emailField.getText().isEmpty()
//                     || countryField.getText().isEmpty() || genderBox.getValue() == null || addressField.getText().isEmpty()
//                     || zoneField.getText().isEmpty() || workTypeGroup.getSelectedToggle() == null || idNumberField.getText().isEmpty()
//                     || dobPicker.getValue() == null || vehicleType.getText().isEmpty() || vehicleNumber.getText().isEmpty()
//                     || availableFrom.getText().isEmpty() || availableTo.getText().isEmpty() || experienceField.getText().isEmpty()
//                     || passwordField.getText().isEmpty() || selectedImage[0] == null
//                     || !(zoneA.isSelected() || zoneB.isSelected() || zoneC.isSelected())) {
//                 showAlert(Alert.AlertType.ERROR, "Please fill all required fields.");
//                 return;
//             }

//             if (!emailField.getText().matches("^\\S+@\\S+\\.\\S+$")) {
//                 showAlert(Alert.AlertType.ERROR, "Invalid email format.");
//                 return;
//             }

//             if (!phoneField.getText().matches("\\d{10}")) {
//                 showAlert(Alert.AlertType.ERROR, "Phone number must be 10 digits.");
//                 return;
//             }

//             showAlert(Alert.AlertType.INFORMATION, "Profile saved successfully!");
//             Stage pstage = (Stage) ((Node) e.getSource()).getScene().getWindow();
//             DeliveryDashboardUI delivery = new DeliveryDashboardUI();
//             delivery.deliveryDashboardUI(pstage);
//         });

//         VBox card = new VBox(30, formGrid, saveButton);
//         card.setAlignment(Pos.CENTER);
//         card.setPadding(new Insets(40));
//         card.setStyle(
//             "-fx-background-color: #082846ff; " +
//             "-fx-background-radius: 15; " +
//             "-fx-border-color: #f5f5f5ff; " +  // Light purple border for elegance
//             "-fx-border-width: 2; " +
//             "-fx-border-radius: 15; " +
//             "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);"
//         );


//         VBox.setMargin(card, new Insets(20, 200, 20, 200)); // Add spacing around the card

//         root.getChildren().addAll(title, card);
//         scrollPane.setContent(root);

//         Scene scene = new Scene(scrollPane, 1290, 650);
//         primaryStage.setTitle("Delivery Person Profile");
//         primaryStage.setScene(scene);
//         primaryStage.show();
//         return primaryStage;
//     }

//     private void showAlert(Alert.AlertType type, String msg) {
//         Alert alert = new Alert(type, msg, ButtonType.OK);
//         alert.setHeaderText(null);
//         alert.showAndWait();
//     }
//     public List<QueryDocumentSnapshot> getAllDocuments(String collectionName) throws Exception {
//         return FirebaseIntialization.db
//                 .collection(collectionName)
//                 .get()
//                 .get()
//                 .getDocuments();
//     }

// }
