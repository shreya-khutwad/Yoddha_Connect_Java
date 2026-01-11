
// package navigation.View;

// import javafx.collections.FXCollections;
// import javafx.collections.ObservableList;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Cursor;
// import javafx.scene.Scene;
// import javafx.scene.chart.PieChart;
// import javafx.scene.control.Alert;
// import javafx.scene.control.Alert.AlertType;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.TextField;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.BorderPane;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.Priority;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontPosture;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class AdminDashboard {
//     private VBox centerPane;
//     private PieChart staffAvailabilityChart;
//     private TextField availableCountField;
//     private TextField onDutyCountField;
//     private TextField onLeaveCountField;
//     private Button updateChartButton;
//     Stage admindashboard;
//     Scene chatsystemsScene;
//     Scene adminScene;
//     private ObservableList<Officer> officersData;

//     public AdminDashboard() {
//         // Initialize officersData with some sample data

//         // he pn change
//         officersData = FXCollections.observableArrayList(
//                 new Officer("Assets/image/policeprofileimage.jpeg", "Amit Deshmukh", "Sub Inspector"),
//                 new Officer("Assets/image/policeprofileimage.jpeg", "Suresh Jadhav", "Head Constable"),
//                 new Officer("Assets/image/policeprofileimage.jpeg", "Nitin Pawar",
//                         "Constable"),
//                 new Officer("Assets/image/policeprofileimage.jpeg", "Manoj Patil",
//                         "Constable"));
//     }

//     public Scene getScene() {

//         Button btnProfileTop = new Button("👤 Profile");
//         btnProfileTop.setOnAction(e -> {
//             System.out.println("Profile clicked");
//             AdminProfile adminProfile = new AdminProfile();
//             AdminFront.primaryStage.setScene(adminProfile.getScene());
//         });
//         btnProfileTop.setStyle(
//                 "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-weight: bold;");
//         btnProfileTop.setOnMouseEntered(e -> btnProfileTop.setStyle(
//                 "-fx-background-color: #3d516a; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-weight: bold;"));
//         btnProfileTop.setOnMouseExited(e -> btnProfileTop.setStyle(
//                 "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-weight: bold;"));
//         Label title = new Label("Welcome ");

//         title.setFont(Font.font("Arial", 20));
//         title.setTextFill(Color.WHITE);

//         HBox topBar = new HBox(20);
//         topBar.setPadding(new Insets(30));
//         topBar.setStyle("-fx-background-color: #1e2b38;");
//         topBar.setAlignment(Pos.CENTER_LEFT);
//         topBar.setPrefHeight(60);
//         Label appName = new Label("YoddhaConnect");
//         appName.setFont(Font.font("Arial", 24));
//         appName.setTextFill(Color.WHITE);

//         Label slogan = new Label("Smart Policing.Stronger Communities");
//         slogan.setStyle("-fx-text-fill: white; -fx-font-style: italic;");
//         slogan.setTextFill(Color.web("#dfe4ebff"));

//          Button notificationButton = new Button("🔔 Notifications");
//         notificationButton.setStyle("-fx-background-color: #f7f9fa; -fx-text-fill: #1e2b38; -fx-font-weight: bold; -fx-background-radius: 5;");
//         notificationButton.setCursor(Cursor.HAND);
//         notificationButton.setOnAction(e -> fetchEmergencyNotifications());
//         HBox rightControls = new HBox(10, notificationButton);
//         rightControls.setAlignment(Pos.CENTER_RIGHT);
//         HBox.setHgrow(rightControls, Priority.ALWAYS);

//         slogan.setAlignment(Pos.CENTER);
//         // slogan.setTextFill(Color.BLACK);

//         VBox titleAndSloganBox = new VBox(5, appName, slogan);
//         titleAndSloganBox.setAlignment(Pos.CENTER);
//         topBar.getChildren().addAll(titleAndSloganBox, rightControls);
//         topBar.setSpacing(30);
//         HBox.setHgrow(titleAndSloganBox, Priority.ALWAYS);
//         VBox sidebar = new VBox(20);
//         sidebar.setPadding(new Insets(20, 10, 40, 10));
//         sidebar.setStyle("-fx-background-color: #1e2b38;");
//         sidebar.setPrefWidth(220);
//         sidebar.setAlignment(Pos.CENTER);

//         Label welcomeLabel = new Label("Welcome Admin");
//         welcomeLabel.setTextFill(Color.WHITE);
//         welcomeLabel.setFont(Font.font(18));

//         // add image
//         // Image profileImage = new
//         // Image(getClass().getResourceAsStream("/images/profile_icon.png"));
//         ImageView profileImageView = new ImageView();
//         profileImageView.setImage(new Image("https://cdn-icons-png.flaticon.com/512/17003/17003310.png"));
//         profileImageView.setFitWidth(80);
//         profileImageView.setFitHeight(80);
//         profileImageView.setPreserveRatio(true);
//         profileImageView.setSmooth(true);
//         profileImageView.setCache(true);

//         Button btnDuty = new Button("📋 Duty Management");

//         Button btnFIR = new Button("📁  FIR ");
//         Button btnTraining = new Button("🎯 Training ");
//         Button btnLogout = new Button("🚪 Logout");
//         Button btnOfficerList = new Button("👮‍♂ Officer List");
//         Button msgButton = new Button("💬 Communication Center");

//         centerPane = new VBox();
//         centerPane.setPadding(new Insets(20));
//         centerPane.setStyle("-fx-background-color: #f7f9fa;");
//         // centerPane.getChildren().add(getStaffStatsChart());

//         btnOfficerList.setOnAction(e -> {
//             centerPane.getChildren().clear();
//             centerPane.getChildren().add(getOfficerListView());
//             // centerPane.getChildren().add(chartAndInputBox);
//         });

//         for (Button btn : new Button[] { btnProfileTop, btnDuty, msgButton, btnFIR, btnOfficerList, btnTraining,
//                 btnLogout }) {
//             btn.setPrefWidth(160);
//             btn.setPrefHeight(35);

//             VBox.setMargin(btn, new Insets(5));
//             btn.setStyle(
//                     "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-pref-width: 180; -fx-font-weight: bold;");
//             btn.setOnMouseEntered(e -> btn.setStyle(
//                     "-fx-background-color: #3d516a; -fx-text-fill: white; -fx-background-radius: 10; -fx-pref-width: 180; -fx-font-weight: bold;"));
//             btn.setOnMouseExited(e -> btn.setStyle(
//                     "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-pref-width: 180; -fx-font-weight: bold;"));

//         }
//         btnLogout.setOnAction(e -> {
//             LogoutAdmin logoutPage = new LogoutAdmin();

//             AdminFront.primaryStage.setScene(logoutPage.getScene(AdminFront.primaryStage));
//         });

//         btnDuty.setOnAction(e -> {
//             DutyPage dutyPage = new DutyPage();
//             System.out.println("duty clicked");
//             try {
//                 AdminFront.primaryStage.setScene(dutyPage.getScene());
//             } catch (Exception e1) {

//                 e1.printStackTrace();
//             }
//         });

//         btnFIR.setOnAction(e -> {
//             FIRPage firPage = new FIRPage();
//             AdminFront.primaryStage.setScene(firPage.getScene());
//         });

//         msgButton.setOnAction(e -> {
//             chatsystem_admin chatsystem = new chatsystem_admin();
//             AdminFront.primaryStage.setScene(chatsystem.getScene(admindashboard));
//         });

//         btnTraining.setOnAction(e -> {
//             TrainingPage trainingPage = new TrainingPage();
//             AdminFront.primaryStage.setScene(trainingPage.getScene());
//         });
//         sidebar.getChildren().addAll(title, profileImageView, btnProfileTop, msgButton, btnDuty, btnFIR, btnTraining,
//                 btnOfficerList, btnLogout);

//         // piechart
//         // 1. Initialize your PieChart
//         staffAvailabilityChart = new PieChart();
//         staffAvailabilityChart.setTitle("Staff OverView"); // You can set a title here if you want
//         staffAvailabilityChart.setLegendVisible(true);
//         staffAvailabilityChart.setLabelsVisible(true);
//         staffAvailabilityChart.setMaxWidth(1000);
//         staffAvailabilityChart.setMaxHeight(1000);
//         // ... other styling for your chart (like colors, etc.) ...

//         // 2. Initialize your TextFields with default values
//         availableCountField = new TextField("10"); // Default value
//         availableCountField.setPromptText(" available count");
//         availableCountField.setStyle(
//                 "-fx-pref-width: 80px; " +
//                         "-fx-pref-height: 30px; " +
//                         "-fx-padding: 5px 8px; " +
//                         "-fx-font-size: 14px; " +
//                         "-fx-border-color: #cccccc; " +
//                         "-fx-border-width: 1px; " +
//                         "-fx-border-radius: 4px; " +
//                         "-fx-background-radius: 4px; ");

//         onDutyCountField = new TextField("20");
//         onDutyCountField.setPromptText(" on duty count");
//         onDutyCountField.setStyle(
//                 "-fx-pref-width: 80px; " +
//                         "-fx-pref-height: 30px; " +
//                         "-fx-padding: 5px 8px; " +
//                         "-fx-font-size: 14px; " +
//                         "-fx-border-color: #cccccc; " +
//                         "-fx-border-width: 1px; " +
//                         "-fx-border-radius: 4px; " +
//                         "-fx-background-radius: 4px; ");

//         onLeaveCountField = new TextField("33");
//         onLeaveCountField.setPromptText("On Leave Count");
//         onLeaveCountField.setStyle(
//                 "-fx-pref-width: 80px; " +
//                         "-fx-pref-height: 30px; " +
//                         "-fx-padding: 5px 8px; " +
//                         "-fx-font-size: 14px; " +
//                         "-fx-border-color: #cccccc; " +
//                         "-fx-border-width: 1px; " +
//                         "-fx-border-radius: 4px; " +
//                         "-fx-background-radius: 4px; ");

//         HBox inputFieldsHBox = new HBox(30, availableCountField, onDutyCountField, onLeaveCountField);
//         inputFieldsHBox.setAlignment(Pos.CENTER);
//         inputFieldsHBox.setPadding(new Insets(20, 0, 0, 0));
//         updateChartButton = new Button("Update Chart");
//         updateChartButton.setStyle(
//                 "-fx-background-color: #1f3144ff; " +
//                         "-fx-text-fill: white; " +
//                         "-fx-padding: 7px 15px; " +
//                         "-fx-border-radius: 5px; " +
//                         "-fx-font-size: 14px; " +
//                         "-fx-font-weight: bold;");

//         updateChartButton.setOnMouseEntered(e -> updateChartButton.setStyle(
//                 "-fx-background-color: #0056b3; " +
//                         "-fx-text-fill: white; " +
//                         "-fx-padding: 7px 15px; " +
//                         "-fx-border-radius: 5px; " +
//                         "-fx-background-radius: 5px; " +
//                         "-fx-font-size: 14px; " +
//                         "-fx-font-weight: bold;"));
//         updateChartButton.setOnMouseExited(e -> updateChartButton.setStyle(
//                 "-fx-background-color: #1f3144ff; " +
//                         "-fx-text-fill: white; " +
//                         "-fx-padding: 7px 15px; " +
//                         "-fx-border-radius: 5px; " +
//                         "-fx-background-radius: 5px; " +
//                         "-fx-font-size: 14px; " +
//                         "-fx-font-weight: bold;"));
//         updateChartButton.setOnAction(e -> updateStaffAvailabilityChart());

//         VBox chartAndInputBox = new VBox(20, staffAvailabilityChart, inputFieldsHBox, updateChartButton);
//         chartAndInputBox.setAlignment(Pos.CENTER);
//         chartAndInputBox.setPadding(new Insets(20));
//         VBox.setVgrow(chartAndInputBox, Priority.ALWAYS);
//         centerPane.getChildren().add(chartAndInputBox);
//         updateStaffAvailabilityChart();

//         BorderPane layout = new BorderPane();
//         layout.setTop(topBar);
//         layout.setLeft(sidebar);
//         layout.setCenter(centerPane);
//         return new Scene(layout, 1000, 700); // Increased scene size for better layout

//     }

//     private void updateStaffAvailabilityChart() {
//         try {
//             // 1. Get values from TextFields and parse them to integers
//             int available = Integer.parseInt(availableCountField.getText());
//             int onDuty = Integer.parseInt(onDutyCountField.getText());
//             int onLeave = Integer.parseInt(onLeaveCountField.getText());

//             // 2. Basic validation: Ensure numbers are not negative
//             if (available < 0 || onDuty < 0 || onLeave < 0) {
//                 showAlert("Counts cannot be negative. Please enter non-negative numbers.");
//                 return; // Stop the method if input is invalid
//             }

//             // 3. Create PieChart.Data objects from the input values
//             ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
//                     new PieChart.Data("Available", available),
//                     new PieChart.Data("On Duty", onDuty),
//                     new PieChart.Data("On Leave", onLeave));

//             // 4. Set the new data to the PieChart, which will redraw it
//             staffAvailabilityChart.setData(pieChartData);

//         } catch (NumberFormatException e) {
//             // 5. Error handling: If user enters non-numeric text
//             showAlert("Invalid input. Please enter valid numbers for counts.");
//         }
//     }

//     // --- Helper method for showing alerts (also outside getScene()) ---
//     private void showAlert(String message) {
//         Alert alert = new Alert(AlertType.WARNING);
//         alert.setTitle("Input Error");
//         alert.setHeaderText(null);
//         alert.setContentText(message);
//         alert.showAndWait();
//     }

//     private static class Officer {
//         String imagePath;
//         String name;
//         String role;

//         public Officer(String imagePath, String name, String role) {
//             this.imagePath = imagePath;
//             this.name = name;
//             this.role = role;
//         }

//         public String getImagePath() {
//             return imagePath;
//         }

//         public String getName() {
//             return name;
//         }

//         public void setName(String name) {
//             this.name = name;
//         }

//         public String getRole() {
//             return role;
//         }

//         public void setRole(String role) {
//             this.role = role;
//         }
//     }

//     private VBox getOfficerListView() {
//         VBox listContainer = new VBox(15);
//         listContainer.setPadding(new Insets(20));
//         listContainer.setStyle("-fx-background-color: #f4f8fc;");

//         Label heading = new Label("👮 Officer List");
//         heading.setFont(Font.font("Arial", FontWeight.BOLD, 20));
//         heading.setTextFill(Color.web("#0B3D91"));
//         heading.setPadding(new Insets(0, 0, 10, 10));

//         // Add Officer button
//         Button addOfficerButton = new Button(" Add New Officer");
//         addOfficerButton.setStyle(
//                 "-fx-background-color: #28a745; " + // Green color
//                         "-fx-text-fill: white; " +
//                         "-fx-padding: 10px 20px; " +
//                         "-fx-border-radius: 5px; " +
//                         "-fx-font-size: 14px; " +
//                         "-fx-font-weight: bold;");
//         addOfficerButton.setOnMouseEntered(e -> addOfficerButton.setStyle(
//                 "-fx-background-color: #218838; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px; -fx-font-size: 14px; -fx-font-weight: bold;"));
//         addOfficerButton.setOnMouseExited(e -> addOfficerButton.setStyle(
//                 "-fx-background-color: #28a745; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px; -fx-font-size: 14px; -fx-font-weight: bold;"));

//         addOfficerButton.setOnAction(e -> showAddOfficerDialog());

//         listContainer.getChildren().addAll(heading, addOfficerButton);

//         VBox officerCardsContainer = new VBox(10); // Container for individual officer cards
//         officerCardsContainer.setPadding(new Insets(10, 0, 0, 0));

//         // Populate officer cards
//         updateOfficerCards(officerCardsContainer);

//         listContainer.getChildren().add(officerCardsContainer);
//         return listContainer;
//     }

//     private void updateOfficerCards(VBox officerCardsContainer) {
//         officerCardsContainer.getChildren().clear(); // Clear existing cards

//         for (Officer officer : officersData) {
//             ImageView image = new ImageView(new Image(officer.getImagePath()));
//             image.setFitWidth(60);
//             image.setFitHeight(60);
//             Circle clip = new Circle(30, 30, 30); // Center at (30,30), radius 30
//             image.setClip(clip); // Make image circular

//             Label name = new Label(officer.getName());
//             name.setFont(Font.font("Arial", FontWeight.BOLD, 16));
//             name.setTextFill(Color.web("#1B1F3B"));

//             Label role = new Label(officer.getRole());
//             role.setFont(Font.font("Arial", FontPosture.ITALIC, 14));
//             role.setTextFill(Color.web("#555"));

//             VBox textInfo = new VBox(5, name, role);
//             textInfo.setAlignment(Pos.CENTER_LEFT);
//             HBox.setHgrow(textInfo, javafx.scene.layout.Priority.ALWAYS); // Allow text info to grow

//             Button editButton = new Button(" Edit");
//             editButton.setStyle("-fx-background-color: #ffc107; -fx-text-fill: black; -fx-background-radius: 5;");
//             editButton.setOnMouseEntered(
//                     e -> editButton.setStyle(
//                             "-fx-background-color: #e0a800; -fx-text-fill: black; -fx-background-radius: 5;"));
//             editButton.setOnMouseExited(
//                     e -> editButton.setStyle(
//                             "-fx-background-color: #ffc107; -fx-text-fill: black; -fx-background-radius: 5;"));
//             editButton.setOnAction(e -> showEditOfficerDialog(officer));

//             Button deleteButton = new Button("Delete");
//             deleteButton.setStyle("-fx-background-color: #dc3545; -fx-text-fill: white; -fx-background-radius: 5;");
//             deleteButton.setOnMouseEntered(
//                     e -> deleteButton.setStyle(
//                             "-fx-background-color: #c82333; -fx-text-fill: white; -fx-background-radius: 5;"));
//             deleteButton.setOnMouseExited(
//                     e -> deleteButton.setStyle(
//                             "-fx-background-color: #dc3545; -fx-text-fill: white; -fx-background-radius: 5;"));
//             deleteButton.setOnAction(e -> deleteOfficer(officer));

//             HBox buttons = new HBox(10, editButton, deleteButton);
//             buttons.setAlignment(Pos.CENTER_RIGHT);

//             HBox card = new HBox(15, image, textInfo, buttons);
//             card.setPadding(new Insets(10));
//             card.setAlignment(Pos.CENTER_LEFT);
//             card.setStyle(
//                     "-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 5, 0, 2, 2);");
//             card.setCursor(Cursor.HAND);

//             card.setOnMouseEntered(e -> card.setStyle(
//                     "-fx-background-color: #e0f0ff; -fx-background-radius: 12; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.15), 5, 0, 3, 3);"));
//             card.setOnMouseExited(e -> card.setStyle(
//                     "-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 5, 0, 2, 2);"));

//             officerCardsContainer.getChildren().add(card);
//         }
//     }

//     private void showAddOfficerDialog() {
//         Alert dialog = new Alert(AlertType.CONFIRMATION);
//         dialog.setTitle("Add New Officer");
//         dialog.setHeaderText("Enter officer details:");

//         VBox content = new VBox(10);
//         TextField nameField = new TextField();
//         nameField.setPromptText("Officer Name");
//         TextField roleField = new TextField();
//         roleField.setPromptText("Officer Role");
//         TextField imagePathField = new TextField();
//         imagePathField.setPromptText("Image Path (e.g., Assets/image/policeprofileimage.jpeg)");

//         content.getChildren().addAll(
//                 new Label("Name:"), nameField,
//                 new Label("Role:"), roleField,
//                 new Label("Image Path:"), imagePathField);
//         dialog.getDialogPane().setContent(content);

//         dialog.showAndWait().ifPresent(response -> {
//             if (response == javafx.scene.control.ButtonType.OK) {
//                 String name = nameField.getText();
//                 String role = roleField.getText();
//                 String imagePath = imagePathField.getText();

//                 if (!name.isEmpty() && !role.isEmpty() && !imagePath.isEmpty()) {
//                     officersData.add(new Officer(imagePath, name, role));
//                     // Refresh the officer list view
//                     centerPane.getChildren().clear();
//                     centerPane.getChildren().add(getOfficerListView());
//                 } else {
//                     showAlert("Please fill in all fields to add a new officer.");
//                 }
//             }
//         });
//     }

//     private void showEditOfficerDialog(Officer officer) {
//         Alert dialog = new Alert(AlertType.CONFIRMATION);
//         dialog.setTitle("Edit Officer");
//         dialog.setHeaderText("Edit officer details:");

//         VBox content = new VBox(10);
//         TextField nameField = new TextField(officer.getName());
//         nameField.setPromptText("Officer Name");
//         TextField roleField = new TextField(officer.getRole());
//         roleField.setPromptText("Officer Role");
//         TextField imagePathField = new TextField(officer.getImagePath());
//         imagePathField.setPromptText("Image Path (e.g., Assets/image/policeprofileimage.jpegg)");

//         content.getChildren().addAll(
//                 new Label("Name:"), nameField,
//                 new Label("Role:"), roleField,
//                 new Label("Image Path:"), imagePathField);
//         dialog.getDialogPane().setContent(content);

//         dialog.showAndWait().ifPresent(response -> {
//             if (response == javafx.scene.control.ButtonType.OK) {
//                 String newName = nameField.getText();
//                 String newRole = roleField.getText();
//                 String newImagePath = imagePathField.getText();

//                 if (!newName.isEmpty() && !newRole.isEmpty() && !newImagePath.isEmpty()) {
//                     officer.setName(newName);
//                     officer.setRole(newRole);
//                     officer.imagePath = newImagePath; // Update image path directly

//                     // Refresh the officer list view
//                     centerPane.getChildren().clear();
//                     centerPane.getChildren().add(getOfficerListView());
//                 } else {
//                     showAlert("Please fill in all fields to update officer details.");
//                 }
//             }
//         });
//     }

//     private void deleteOfficer(Officer officer) {
//         Alert alert = new Alert(AlertType.CONFIRMATION);
//         alert.setTitle("Delete Officer");
//         alert.setHeaderText("Delete " + officer.getName() + "?");
//         alert.setContentText("Are you sure you want to delete this officer?");

//         alert.showAndWait().ifPresent(response -> {
//             if (response == javafx.scene.control.ButtonType.OK) {
//                 officersData.remove(officer);
//                 // Refresh the officer list view
//                 centerPane.getChildren().clear();
//                 centerPane.getChildren().add(getOfficerListView());
//             }
//         });
//     }

//     private void handleBackButton() {
//         admindashboard.setScene(adminScene);
//     }

// }

/*package navigation.View;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;

import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import javafx.scene.control.ScrollPane;
import javafx.scene.shape.Rectangle;

import java.util.List;
import java.util.concurrent.ExecutionException;
import navigation.Controller.FirebaseInitializer;

public class AdminDashboard {
    private VBox centerPane;
    private PieChart staffAvailabilityChart;
    private TextField availableCountField;
    private TextField onDutyCountField;
    private TextField onLeaveCountField;
    private Button updateChartButton;
    Stage admindashboard;
    Scene chatsystemsScene;
    Scene adminScene;
    private ObservableList<Officer> officersData;

    public AdminDashboard() {
        // Initialize officersData with some sample data

        // he pn change
        officersData = FXCollections.observableArrayList(
                new Officer("Assets/image/policeprofileimage.jpeg", "Amit Deshmukh", "Sub Inspector"),
                new Officer("Assets/image/policeprofileimage.jpeg", "Suresh Jadhav", "Head Constable"),
                new Officer("Assets/image/policeprofileimage.jpeg", "Nitin Pawar",
                        "Constable"),
                new Officer("Assets/image/policeprofileimage.jpeg", "Manoj Patil",
                        "Constable"));
    }

    public Scene getScene() {

        Button btnProfileTop = new Button("👤 Profile");
        btnProfileTop.setOnAction(e -> {
            System.out.println("Profile clicked");
            AdminProfile adminProfile = new AdminProfile();
            AdminFront.primaryStage.setScene(adminProfile.getScene());
        });
        btnProfileTop.setStyle(
                "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-weight: bold;");
        btnProfileTop.setOnMouseEntered(e -> btnProfileTop.setStyle(
                "-fx-background-color: #3d516a; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-weight: bold;"));
        btnProfileTop.setOnMouseExited(e -> btnProfileTop.setStyle(
                "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-weight: bold;"));
        Label title = new Label("Welcome ");

        title.setFont(Font.font("Arial", 20));
        title.setTextFill(Color.WHITE);

        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(10, 20, 10, 20));
        topBar.setStyle("-fx-background-color: #1e2b38;");
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPrefHeight(60);

        Label appName = new Label("YoddhaConnect");
        appName.setFont(Font.font("Arial", 24));
        appName.setTextFill(Color.WHITE);

        Label slogan = new Label("Smart Policing.Stronger Communities");
        slogan.setStyle("-fx-text-fill: white; -fx-font-style: italic;");
        slogan.setTextFill(Color.web("#dfe4ebff"));

        slogan.setAlignment(Pos.CENTER);
        // slogan.setTextFill(Color.BLACK);

        VBox titleAndSloganBox = new VBox(5, appName, slogan);
        titleAndSloganBox.setAlignment(Pos.CENTER_LEFT);

        Button notificationButton = new Button("🔔 Notifications");
        notificationButton.setStyle(
                "-fx-background-color: #f7f9fa; -fx-text-fill: #1e2b38; -fx-font-weight: bold; -fx-background-radius: 5;");
        notificationButton.setCursor(Cursor.HAND);
        notificationButton.setOnAction(e -> fetchEmergencyNotifications());

        HBox rightControls = new HBox(10, notificationButton);
        rightControls.setAlignment(Pos.CENTER_RIGHT);
        HBox.setHgrow(rightControls, Priority.ALWAYS);

        topBar.getChildren().addAll(titleAndSloganBox, rightControls);
        topBar.setSpacing(30);
        HBox.setHgrow(titleAndSloganBox, Priority.ALWAYS);
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(20, 10, 40, 10));
        sidebar.setStyle("-fx-background-color: #1e2b38;");
        sidebar.setPrefWidth(220);
        sidebar.setAlignment(Pos.CENTER);

        Label welcomeLabel = new Label("Welcome Admin");
        welcomeLabel.setTextFill(Color.WHITE);
        welcomeLabel.setFont(Font.font(18));

        // add image
        // Image profileImage = new
        // Image(getClass().getResourceAsStream("/images/profile_icon.png"));
        ImageView profileImageView = new ImageView();
        profileImageView.setImage(new Image("https://cdn-icons-png.flaticon.com/512/17003/17003310.png"));
        profileImageView.setFitWidth(80);
        profileImageView.setFitHeight(80);
        profileImageView.setPreserveRatio(true);
        profileImageView.setSmooth(true);
        profileImageView.setCache(true);

        Button btnDuty = new Button("📋 Duty Management");

        Button btnFIR = new Button("📁  FIR ");
        Button btnTraining = new Button("🎯 Training ");
        Button btnLogout = new Button("🚪 Logout");
        Button btnOfficerList = new Button("👮‍♂ Officer List");
        Button msgButton = new Button("💬 Communication Center");

        centerPane = new VBox();
        centerPane.setPadding(new Insets(20));
        centerPane.setStyle("-fx-background-color: #f7f9fa;");
        // centerPane.getChildren().add(getStaffStatsChart());

        btnOfficerList.setOnAction(e -> {
            centerPane.getChildren().clear();
            centerPane.getChildren().add(getOfficerListView());
            // centerPane.getChildren().add(chartAndInputBox);
        });

        for (Button btn : new Button[] { btnProfileTop, btnDuty, msgButton, btnFIR, btnOfficerList, btnTraining,
                btnLogout }) {
            btn.setPrefWidth(160);
            btn.setPrefHeight(35);

            VBox.setMargin(btn, new Insets(5));
            btn.setStyle(
                    "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-pref-width: 180; -fx-font-weight: bold;");
            btn.setOnMouseEntered(e -> btn.setStyle(
                    "-fx-background-color: #3d516a; -fx-text-fill: white; -fx-background-radius: 10; -fx-pref-width: 180; -fx-font-weight: bold;"));
            btn.setOnMouseExited(e -> btn.setStyle(
                    "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-pref-width: 180; -fx-font-weight: bold;"));

        }
        btnLogout.setOnAction(e -> {
            LogoutAdmin logoutPage = new LogoutAdmin();

            AdminFront.primaryStage.setScene(logoutPage.getScene(AdminFront.primaryStage));
        });

        btnDuty.setOnAction(e -> {
            DutyPage dutyPage = new DutyPage();
            System.out.println("duty clicked");
            try {
                AdminFront.primaryStage.setScene(dutyPage.getScene());
            } catch (Exception e1) {

                e1.printStackTrace();
            }
        });

        btnFIR.setOnAction(e -> {
            FIRPage firPage = new FIRPage();
            AdminFront.primaryStage.setScene(firPage.getScene());
        });

        msgButton.setOnAction(e -> {
            chatsystem_admin chatsystem = new chatsystem_admin();
            AdminFront.primaryStage.setScene(chatsystem.getScene(admindashboard));
        });

        btnTraining.setOnAction(e -> {
            TrainingPage trainingPage = new TrainingPage();
            AdminFront.primaryStage.setScene(trainingPage.getScene());
        });
        sidebar.getChildren().addAll(title, profileImageView, btnProfileTop, msgButton, btnDuty, btnFIR, btnTraining,
                btnOfficerList, btnLogout);

        // piechart
        // 1. Initialize your PieChart
        staffAvailabilityChart = new PieChart();
        staffAvailabilityChart.setTitle("Staff OverView"); // You can set a title here if you want
        staffAvailabilityChart.setLegendVisible(true);
        staffAvailabilityChart.setLabelsVisible(true);
        staffAvailabilityChart.setMaxWidth(1000);
        staffAvailabilityChart.setMaxHeight(1000);
        // ... other styling for your chart (like colors, etc.) ...

        // 2. Initialize your TextFields with default values
        availableCountField = new TextField("10"); // Default value
        availableCountField.setPromptText(" available count");
        availableCountField.setStyle(
                "-fx-pref-width: 80px; " +
                        "-fx-pref-height: 30px; " +
                        "-fx-padding: 5px 8px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-border-color: #cccccc; " +
                        "-fx-border-width: 1px; " +
                        "-fx-border-radius: 4px; " +
                        "-fx-background-radius: 4px; ");

        onDutyCountField = new TextField("20");
        onDutyCountField.setPromptText(" on duty count");
        onDutyCountField.setStyle(
                "-fx-pref-width: 80px; " +
                        "-fx-pref-height: 30px; " +
                        "-fx-padding: 5px 8px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-border-color: #cccccc; " +
                        "-fx-border-width: 1px; " +
                        "-fx-border-radius: 4px; " +
                        "-fx-background-radius: 4px; ");

        onLeaveCountField = new TextField("33");
        onLeaveCountField.setPromptText("On Leave Count");
        onLeaveCountField.setStyle(
                "-fx-pref-width: 80px; " +
                        "-fx-pref-height: 30px; " +
                        "-fx-padding: 5px 8px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-border-color: #cccccc; " +
                        "-fx-border-width: 1px; " +
                        "-fx-border-radius: 4px; " +
                        "-fx-background-radius: 4px; ");

        HBox inputFieldsHBox = new HBox(30, availableCountField, onDutyCountField, onLeaveCountField);
        inputFieldsHBox.setAlignment(Pos.CENTER);
        inputFieldsHBox.setPadding(new Insets(20, 0, 0, 0));
        updateChartButton = new Button("Update Chart");
        updateChartButton.setStyle(
                "-fx-background-color: #1f3144ff; " +
                        "-fx-text-fill: white; " +
                        "-fx-padding: 7px 15px; " +
                        "-fx-border-radius: 5px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold;");

        updateChartButton.setOnMouseEntered(e -> updateChartButton.setStyle(
                "-fx-background-color: #0056b3; " +
                        "-fx-text-fill: white; " +
                        "-fx-padding: 7px 15px; " +
                        "-fx-border-radius: 5px; " +
                        "-fx-background-radius: 5px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold;"));
        updateChartButton.setOnMouseExited(e -> updateChartButton.setStyle(
                "-fx-background-color: #1f3144ff; " +
                        "-fx-text-fill: white; " +
                        "-fx-padding: 7px 15px; " +
                        "-fx-border-radius: 5px; " +
                        "-fx-background-radius: 5px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold;"));
        updateChartButton.setOnAction(e -> updateStaffAvailabilityChart());

        VBox chartAndInputBox = new VBox(20, staffAvailabilityChart, inputFieldsHBox, updateChartButton);
        chartAndInputBox.setAlignment(Pos.CENTER);
        chartAndInputBox.setPadding(new Insets(20));
        VBox.setVgrow(chartAndInputBox, Priority.ALWAYS);
        centerPane.getChildren().add(chartAndInputBox);
        updateStaffAvailabilityChart();

        BorderPane layout = new BorderPane();
        layout.setTop(topBar);
        layout.setLeft(sidebar);
        layout.setCenter(centerPane);
        return new Scene(layout, 1000, 700); // Increased scene size for better layout

    }

    // ====================he user side kdun janar
    private void fetchEmergencyNotifications() {
        new Thread(() -> {
            try {
                // Firestore च्या "notifications" कलेक्शनमधून "type" "emergency" असलेल्या
                // नोटिफिकेशन्स मिळवा.
                ApiFuture<QuerySnapshot> future = FirebaseInitializer.db.collection("notifications")
                        .whereEqualTo("type", "emergency")
                        .orderBy("timestamp", Query.Direction.DESCENDING) // नवीनतम नोटिफिकेशन सर्वात आधी दाखवण्यासाठी
                        .get();

                List<QueryDocumentSnapshot> documents = future.get().getDocuments();

                Platform.runLater(() -> {
                    if (documents.isEmpty()) {
                        showAlert("No emergency notifications found.");
                    } else {
                        displayNotifications(documents); // नोटिफिकेशन्स दाखवणारी नवीन मेथड कॉल करा
                    }
                });

            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Error fetching emergency notifications: " + e.getMessage());
                Platform.runLater(() -> {
                    showAlert("Error fetching emergency notifications: " + e.getMessage());
                });
            }
        }).start();
    }

    private void displayNotifications(List<QueryDocumentSnapshot> documents) {
        Stage popupStage = new Stage();
        VBox notificationList = new VBox(10);
        notificationList.setPadding(new Insets(15));
        notificationList.setStyle("-fx-background-color: #f4f9ff;");

        // प्रत्येक नोटिफिकेशनसाठी एक कार्ड तयार करा
        for (QueryDocumentSnapshot doc : documents) {
            String emergencyType = doc.getString("emergencyType");
            String description = doc.getString("description");
            String location = doc.getString("location");

            VBox notificationCard = new VBox(8);
            notificationCard.setPadding(new Insets(15));
            notificationCard.setStyle(
                    "-fx-background-color: #ffffff;" +
                            "-fx-background-radius: 12;" +
                            "-fx-border-color: #d0dbe8;" +
                            "-fx-border-width: 1;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 4, 0.1, 1, 1);");
            notificationCard.setOnMouseEntered(e -> notificationCard.setStyle(
                    "-fx-background-color: #eaf3ff;" +
                            "-fx-background-radius: 12;" +
                            "-fx-border-color: #b6c4d6;" +
                            "-fx-border-width: 1;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 6, 0.15, 2, 2);"));
            notificationCard.setOnMouseExited(e -> notificationCard.setStyle(
                    "-fx-background-color: #ffffff;" +
                            "-fx-background-radius: 12;" +
                            "-fx-border-color: #d0dbe8;" +
                            "-fx-border-width: 1;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 4, 0.1, 1, 1);"));
            Label titleLabel = new Label("🚨 " + emergencyType + " Alert");
            titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

            Label locationLabel = new Label("Location: " + location);
            Label descriptionLabel = new Label("Description: " + description);
            descriptionLabel.setWrapText(true);

            notificationCard.getChildren().addAll(titleLabel, locationLabel, descriptionLabel);
            notificationList.getChildren().add(notificationCard);
        }

        ScrollPane scrollPane = new ScrollPane(notificationList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        Scene scene = new Scene(scrollPane, 400, 500);
        popupStage.setTitle("Emergency Notifications");
        popupStage.setScene(scene);
        popupStage.show();
    }

    private void updateStaffAvailabilityChart() {
        try {
            // 1. Get values from TextFields and parse them to integers
            int available = Integer.parseInt(availableCountField.getText());
            int onDuty = Integer.parseInt(onDutyCountField.getText());
            int onLeave = Integer.parseInt(onLeaveCountField.getText());

            // 2. Basic validation: Ensure numbers are not negative
            if (available < 0 || onDuty < 0 || onLeave < 0) {
                showAlert("Counts cannot be negative. Please enter non-negative numbers.");
                return; // Stop the method if input is invalid
            }

            // 3. Create PieChart.Data objects from the input values
            ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                    new PieChart.Data("Available", available),
                    new PieChart.Data("On Duty", onDuty),
                    new PieChart.Data("On Leave", onLeave));

            // 4. Set the new data to the PieChart, which will redraw it
            staffAvailabilityChart.setData(pieChartData);

        } catch (NumberFormatException e) {
            // 5. Error handling: If user enters non-numeric text
            showAlert("Invalid input. Please enter valid numbers for counts.");
        }
    }

    // --- Helper method for showing alerts (also outside getScene()) ---
    private void showAlert(String message) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private static class Officer {
        String imagePath;
        String name;
        String role;

        public Officer(String imagePath, String name, String role) {
            this.imagePath = imagePath;
            this.name = name;
            this.role = role;
        }

        public String getImagePath() {
            return imagePath;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }
    }

    private VBox getOfficerListView() {
        VBox listContainer = new VBox(15);
        listContainer.setPadding(new Insets(20));
        listContainer.setStyle("-fx-background-color: #f4f8fc;");

        Label heading = new Label("👮 Officer List");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        heading.setTextFill(Color.web("#0B3D91"));
        heading.setPadding(new Insets(0, 0, 10, 10));

        // Add Officer button
        Button addOfficerButton = new Button(" Add New Officer");
        addOfficerButton.setStyle(
                "-fx-background-color: #28a745; " + // Green color
                        "-fx-text-fill: white; " +
                        "-fx-padding: 10px 20px; " +
                        "-fx-border-radius: 5px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold;");
        addOfficerButton.setOnMouseEntered(e -> addOfficerButton.setStyle(
                "-fx-background-color: #218838; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px; -fx-font-size: 14px; -fx-font-weight: bold;"));
        addOfficerButton.setOnMouseExited(e -> addOfficerButton.setStyle(
                "-fx-background-color: #28a745; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px; -fx-font-size: 14px; -fx-font-weight: bold;"));

        addOfficerButton.setOnAction(e -> showAddOfficerDialog());

        listContainer.getChildren().addAll(heading, addOfficerButton);

        VBox officerCardsContainer = new VBox(10); // Container for individual officer cards
        officerCardsContainer.setPadding(new Insets(10, 0, 0, 0));

        // Populate officer cards
        updateOfficerCards(officerCardsContainer);

        listContainer.getChildren().add(officerCardsContainer);
        return listContainer;
    }

    private void updateOfficerCards(VBox officerCardsContainer) {
        officerCardsContainer.getChildren().clear(); // Clear existing cards

        for (Officer officer : officersData) {
            ImageView image = new ImageView(new Image(officer.getImagePath()));
            image.setFitWidth(60);
            image.setFitHeight(60);
            Circle clip = new Circle(30, 30, 30); // Center at (30,30), radius 30
            image.setClip(clip); // Make image circular

            Label name = new Label(officer.getName());
            name.setFont(Font.font("Arial", FontWeight.BOLD, 16));
            name.setTextFill(Color.web("#1B1F3B"));

            Label role = new Label(officer.getRole());
            role.setFont(Font.font("Arial", FontPosture.ITALIC, 14));
            role.setTextFill(Color.web("#555"));

            VBox textInfo = new VBox(5, name, role);
            textInfo.setAlignment(Pos.CENTER_LEFT);
            HBox.setHgrow(textInfo, javafx.scene.layout.Priority.ALWAYS); // Allow text info to grow

            Button editButton = new Button(" Edit");
            editButton.setStyle("-fx-background-color: #ffc107; -fx-text-fill: black; -fx-background-radius: 5;");
            editButton.setOnMouseEntered(
                    e -> editButton.setStyle(
                            "-fx-background-color: #e0a800; -fx-text-fill: black; -fx-background-radius: 5;"));
            editButton.setOnMouseExited(
                    e -> editButton.setStyle(
                            "-fx-background-color: #ffc107; -fx-text-fill: black; -fx-background-radius: 5;"));
            editButton.setOnAction(e -> showEditOfficerDialog(officer));

            Button deleteButton = new Button("Delete");
            deleteButton.setStyle("-fx-background-color: #dc3545; -fx-text-fill: white; -fx-background-radius: 5;");
            deleteButton.setOnMouseEntered(
                    e -> deleteButton.setStyle(
                            "-fx-background-color: #c82333; -fx-text-fill: white; -fx-background-radius: 5;"));
            deleteButton.setOnMouseExited(
                    e -> deleteButton.setStyle(
                            "-fx-background-color: #dc3545; -fx-text-fill: white; -fx-background-radius: 5;"));
            deleteButton.setOnAction(e -> deleteOfficer(officer));

            HBox buttons = new HBox(10, editButton, deleteButton);
            buttons.setAlignment(Pos.CENTER_RIGHT);

            HBox card = new HBox(15, image, textInfo, buttons);
            card.setPadding(new Insets(10));
            card.setAlignment(Pos.CENTER_LEFT);
            card.setStyle(
                    "-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 5, 0, 2, 2);");
            card.setCursor(Cursor.HAND);

            card.setOnMouseEntered(e -> card.setStyle(
                    "-fx-background-color: #e0f0ff; -fx-background-radius: 12; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.15), 5, 0, 3, 3);"));
            card.setOnMouseExited(e -> card.setStyle(
                    "-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 5, 0, 2, 2);"));

            officerCardsContainer.getChildren().add(card);
        }
    }

    private void showAddOfficerDialog() {
        Alert dialog = new Alert(AlertType.CONFIRMATION);
        dialog.setTitle("Add New Officer");
        dialog.setHeaderText("Enter officer details:");

        VBox content = new VBox(10);
        TextField nameField = new TextField();
        nameField.setPromptText("Officer Name");
        TextField roleField = new TextField();
        roleField.setPromptText("Officer Role");
        TextField imagePathField = new TextField();
        imagePathField.setPromptText("Image Path (e.g., Assets/image/policeprofileimage.jpeg)");

        content.getChildren().addAll(
                new Label("Name:"), nameField,
                new Label("Role:"), roleField,
                new Label("Image Path:"), imagePathField);
        dialog.getDialogPane().setContent(content);

        dialog.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                String name = nameField.getText();
                String role = roleField.getText();
                String imagePath = imagePathField.getText();

                if (!name.isEmpty() && !role.isEmpty() && !imagePath.isEmpty()) {
                    officersData.add(new Officer(imagePath, name, role));
                    // Refresh the officer list view
                    centerPane.getChildren().clear();
                    centerPane.getChildren().add(getOfficerListView());
                } else {
                    showAlert("Please fill in all fields to add a new officer.");
                }
            }
        });
    }

    private void showEditOfficerDialog(Officer officer) {
        Alert dialog = new Alert(AlertType.CONFIRMATION);
        dialog.setTitle("Edit Officer");
        dialog.setHeaderText("Edit officer details:");

        VBox content = new VBox(10);
        TextField nameField = new TextField(officer.getName());
        nameField.setPromptText("Officer Name");
        TextField roleField = new TextField(officer.getRole());
        roleField.setPromptText("Officer Role");
        TextField imagePathField = new TextField(officer.getImagePath());
        imagePathField.setPromptText("Image Path (e.g., Assets/image/policeprofileimage.jpegg)");

        content.getChildren().addAll(
                new Label("Name:"), nameField,
                new Label("Role:"), roleField,
                new Label("Image Path:"), imagePathField);
        dialog.getDialogPane().setContent(content);

        dialog.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                String newName = nameField.getText();
                String newRole = roleField.getText();
                String newImagePath = imagePathField.getText();

                if (!newName.isEmpty() && !newRole.isEmpty() && !newImagePath.isEmpty()) {
                    officer.setName(newName);
                    officer.setRole(newRole);
                    officer.imagePath = newImagePath; // Update image path directly

                    // Refresh the officer list view
                    centerPane.getChildren().clear();
                    centerPane.getChildren().add(getOfficerListView());
                } else {
                    showAlert("Please fill in all fields to update officer details.");
                }
            }
        });
    }

    private void deleteOfficer(Officer officer) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Delete Officer");
        alert.setHeaderText("Delete " + officer.getName() + "?");
        alert.setContentText("Are you sure you want to delete this officer?");

        alert.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                officersData.remove(officer);
                // Refresh the officer list view
                centerPane.getChildren().clear();
                centerPane.getChildren().add(getOfficerListView());
            }
        });
    }

    private void handleBackButton() {
        admindashboard.setScene(adminScene);
    }

}*/

package navigation.View;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;

import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import javafx.scene.control.ScrollPane;
import javafx.scene.shape.Rectangle;

import java.util.List;
import java.util.concurrent.ExecutionException;
import navigation.Controller.FirebaseInitializer;

public class AdminDashboard {
    private VBox centerPane;
    private PieChart staffAvailabilityChart;
    private TextField availableCountField;
    private TextField onDutyCountField;
    private TextField onLeaveCountField;
    private Button updateChartButton;
    Stage admindashboard;
    Scene chatsystemsScene;
    Scene adminScene;
    private ObservableList<Officer> officersData;

    public AdminDashboard() {
        // Initialize officersData with some sample data

        // he pn change
        officersData = FXCollections.observableArrayList(
                new Officer("Assets/image/policeprofileimage.jpeg", "Amit Deshmukh", "Sub Inspector"),
                new Officer("Assets/image/policeprofileimage.jpeg", "Suresh Jadhav", "Head Constable"),
                new Officer("Assets/image/policeprofileimage.jpeg", "Nitin Pawar",
                        "Constable"),
                new Officer("Assets/image/policeprofileimage.jpeg", "Manoj Patil",
                        "Constable"));
    }

    public Scene getScene() {

        Button btnProfileTop = new Button("👤 Profile");
        btnProfileTop.setOnAction(e -> {
            System.out.println("Profile clicked");
            AdminProfile adminProfile = new AdminProfile();
            AdminFront.primaryStage.setScene(adminProfile.getScene());
        });
        btnProfileTop.setStyle(
                "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-weight: bold;");
        btnProfileTop.setOnMouseEntered(e -> btnProfileTop.setStyle(
                "-fx-background-color: #3d516a; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-weight: bold;"));
        btnProfileTop.setOnMouseExited(e -> btnProfileTop.setStyle(
                "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-weight: bold;"));
        Label title = new Label("Welcome ");

        title.setFont(Font.font("Arial", 20));
        title.setTextFill(Color.WHITE);

        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(10, 20, 10, 20));
        topBar.setStyle("-fx-background-color: #1e2b38;");
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPrefHeight(60);

        Label appName = new Label("YoddhaConnect");
        appName.setFont(Font.font("Arial", 24));
        appName.setTextFill(Color.WHITE);

        Label slogan = new Label("Smart Policing.Stronger Communities");
        slogan.setStyle("-fx-text-fill: white; -fx-font-style: italic;");
        slogan.setTextFill(Color.web("#dfe4ebff"));

        slogan.setAlignment(Pos.CENTER);
        // slogan.setTextFill(Color.BLACK);

        VBox titleAndSloganBox = new VBox(5, appName, slogan);
        titleAndSloganBox.setAlignment(Pos.CENTER_LEFT);

        Button notificationButton = new Button("🔔 Notifications");
        notificationButton.setStyle(
                "-fx-background-color: #f7f9fa; -fx-text-fill: #1e2b38; -fx-font-weight: bold; -fx-background-radius: 5;");
        notificationButton.setCursor(Cursor.HAND);
        notificationButton.setOnAction(e -> fetchEmergencyNotifications());

        HBox rightControls = new HBox(10, notificationButton);
        rightControls.setAlignment(Pos.CENTER_RIGHT);
        HBox.setHgrow(rightControls, Priority.ALWAYS);

        topBar.getChildren().addAll(titleAndSloganBox, rightControls);
        topBar.setSpacing(30);
        HBox.setHgrow(titleAndSloganBox, Priority.ALWAYS);
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(20, 10, 40, 10));
        sidebar.setStyle("-fx-background-color: #1e2b38;");
        sidebar.setPrefWidth(220);
        sidebar.setAlignment(Pos.CENTER);

        Label welcomeLabel = new Label("Welcome Admin");
        welcomeLabel.setTextFill(Color.WHITE);
        welcomeLabel.setFont(Font.font(18));

        // add image
        // Image profileImage = new
        // Image(getClass().getResourceAsStream("/images/profile_icon.png"));
        ImageView profileImageView = new ImageView();
        profileImageView.setImage(new Image("https://cdn-icons-png.flaticon.com/512/17003/17003310.png"));
        profileImageView.setFitWidth(80);
        profileImageView.setFitHeight(80);
        profileImageView.setPreserveRatio(true);
        profileImageView.setSmooth(true);
        profileImageView.setCache(true);

        Button btnDuty = new Button("📋 Duty Management");

        Button btnFIR = new Button("📁  FIR ");
        Button btnTraining = new Button("🎯 Training ");
        Button btnLogout = new Button("🚪 Logout");
        Button btnOfficerList = new Button("👮‍♂ Officer List");
        Button msgButton = new Button("💬 Communication Center");

        centerPane = new VBox();
        centerPane.setPadding(new Insets(20));
        centerPane.setStyle("-fx-background-color: #f7f9fa;");
        // centerPane.getChildren().add(getStaffStatsChart());

        btnOfficerList.setOnAction(e -> {
            centerPane.getChildren().clear();
            centerPane.getChildren().add(getOfficerListView());
            // centerPane.getChildren().add(chartAndInputBox);
        });

        for (Button btn : new Button[] { btnProfileTop, btnDuty, msgButton, btnFIR, btnOfficerList, btnTraining,
                btnLogout }) {
            btn.setPrefWidth(160);
            btn.setPrefHeight(35);

            VBox.setMargin(btn, new Insets(5));
            btn.setStyle(
                    "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-pref-width: 180; -fx-font-weight: bold;");
            btn.setOnMouseEntered(e -> btn.setStyle(
                    "-fx-background-color: #3d516a; -fx-text-fill: white; -fx-background-radius: 10; -fx-pref-width: 180; -fx-font-weight: bold;"));
            btn.setOnMouseExited(e -> btn.setStyle(
                    "-fx-background-color: #2f4054; -fx-text-fill: white; -fx-background-radius: 10; -fx-pref-width: 180; -fx-font-weight: bold;"));

        }
        btnLogout.setOnAction(e -> {
            LogoutAdmin logoutPage = new LogoutAdmin();

            AdminFront.primaryStage.setScene(logoutPage.getScene(AdminFront.primaryStage));
        });

        btnDuty.setOnAction(e -> {
            DutyPage dutyPage = new DutyPage();
            System.out.println("duty clicked");
            try {
                AdminFront.primaryStage.setScene(dutyPage.getScene());
            } catch (Exception e1) {

                e1.printStackTrace();
            }
        });

        btnFIR.setOnAction(e -> {
            FIRPage firPage = new FIRPage();
            AdminFront.primaryStage.setScene(firPage.getScene());
        });

        msgButton.setOnAction(e -> {
            chatsystem_admin chatsystem = new chatsystem_admin();
            AdminFront.primaryStage.setScene(chatsystem.getScene(admindashboard));
        });

        btnTraining.setOnAction(e -> {
            TrainingPage trainingPage = new TrainingPage();
            AdminFront.primaryStage.setScene(trainingPage.getScene());
        });
        sidebar.getChildren().addAll(title, profileImageView, btnProfileTop, btnDuty, btnFIR, btnTraining,
                btnOfficerList, msgButton, btnLogout);

        // piechart
        // 1. Initialize your PieChart
        staffAvailabilityChart = new PieChart();
        staffAvailabilityChart.setTitle("Staff OverView");
        // staffAvailabilityChart.setStyle("-fx-font-size:30px"); // You can set a title
        // here if you want
        staffAvailabilityChart.setLegendVisible(true);
        staffAvailabilityChart.setLabelsVisible(true);
        staffAvailabilityChart.setMaxWidth(1000);
        staffAvailabilityChart.setMaxHeight(1000);
        // ... other styling for your chart (like colors, etc.) ...

        // 2. Initialize your TextFields with default values
        availableCountField = new TextField("10"); // Default value
        availableCountField.setPromptText(" available count");
        availableCountField.setStyle(
                "-fx-pref-width: 80px; " +
                        "-fx-pref-height: 30px; " +
                        "-fx-padding: 5px 8px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-border-color: #cccccc; " +
                        "-fx-border-width: 1px; " +
                        "-fx-border-radius: 4px; " +
                        "-fx-background-radius: 4px; ");

        onDutyCountField = new TextField("20");
        onDutyCountField.setPromptText(" on duty count");
        onDutyCountField.setStyle(
                "-fx-pref-width: 80px; " +
                        "-fx-pref-height: 30px; " +
                        "-fx-padding: 5px 8px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-border-color: #cccccc; " +
                        "-fx-border-width: 1px; " +
                        "-fx-border-radius: 4px; " +
                        "-fx-background-radius: 4px; ");

        onLeaveCountField = new TextField("33");
        onLeaveCountField.setPromptText("On Leave Count");
        onLeaveCountField.setStyle(
                "-fx-pref-width: 80px; " +
                        "-fx-pref-height: 30px; " +
                        "-fx-padding: 5px 8px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-border-color: #cccccc; " +
                        "-fx-border-width: 1px; " +
                        "-fx-border-radius: 4px; " +
                        "-fx-background-radius: 4px; ");

        HBox inputFieldsHBox = new HBox(30, availableCountField, onDutyCountField, onLeaveCountField);
        inputFieldsHBox.setAlignment(Pos.CENTER);
        inputFieldsHBox.setPadding(new Insets(20, 0, 0, 0));
        updateChartButton = new Button("Update Chart");
        updateChartButton.setStyle(
                "-fx-background-color: #1f3144ff; " +
                        "-fx-text-fill: white; " +
                        "-fx-padding: 7px 15px; " +
                        "-fx-border-radius: 5px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold;");

        updateChartButton.setOnMouseEntered(e -> updateChartButton.setStyle(
                "-fx-background-color: #0056b3; " +
                        "-fx-text-fill: white; " +
                        "-fx-padding: 7px 15px; " +
                        "-fx-border-radius: 5px; " +
                        "-fx-background-radius: 5px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold;"));
        updateChartButton.setOnMouseExited(e -> updateChartButton.setStyle(
                "-fx-background-color: #1f3144ff; " +
                        "-fx-text-fill: white; " +
                        "-fx-padding: 7px 15px; " +
                        "-fx-border-radius: 5px; " +
                        "-fx-background-radius: 5px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold;"));
        updateChartButton.setOnAction(e -> updateStaffAvailabilityChart());

        VBox chartAndInputBox = new VBox(20, staffAvailabilityChart, inputFieldsHBox, updateChartButton);
        chartAndInputBox.setAlignment(Pos.CENTER);
        chartAndInputBox.setPadding(new Insets(20));
        VBox.setVgrow(chartAndInputBox, Priority.ALWAYS);
        centerPane.getChildren().add(chartAndInputBox);
        updateStaffAvailabilityChart();

        BorderPane layout = new BorderPane();
        layout.setTop(topBar);
        layout.setLeft(sidebar);
        layout.setCenter(centerPane);
        return new Scene(layout, 1000, 700); // Increased scene size for better layout

    }

    // ====================he user side kdun janar
    private void fetchEmergencyNotifications() {
        new Thread(() -> {
            try {
                // Firestore च्या "notifications" कलेक्शनमधून "type" "emergency" असलेल्या
                // नोटिफिकेशन्स मिळवा.
                ApiFuture<QuerySnapshot> future = FirebaseInitializer.db.collection("notifications")
                        .whereEqualTo("type", "emergency")
                        .orderBy("timestamp", Query.Direction.DESCENDING) // नवीनतम नोटिफिकेशन सर्वात आधी दाखवण्यासाठी
                        .get();

                List<QueryDocumentSnapshot> documents = future.get().getDocuments();

                Platform.runLater(() -> {
                    if (documents.isEmpty()) {
                        showAlert("No emergency notifications found.");
                    } else {
                        displayNotifications(documents); // नोटिफिकेशन्स दाखवणारी नवीन मेथड कॉल करा
                    }
                });

            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Error fetching emergency notifications: " + e.getMessage());
                Platform.runLater(() -> {
                    showAlert("Error fetching emergency notifications: " + e.getMessage());
                });
            }
        }).start();
    }

    private void displayNotifications(List<QueryDocumentSnapshot> documents) {
        Stage popupStage = new Stage();
        VBox notificationList = new VBox(10);
        notificationList.setPadding(new Insets(15));
        notificationList.setStyle("-fx-background-color: #f4f9ff;");

        // प्रत्येक नोटिफिकेशनसाठी एक कार्ड तयार करा
        for (QueryDocumentSnapshot doc : documents) {
            String emergencyType = doc.getString("emergencyType");
            String description = doc.getString("description");
            String location = doc.getString("location");

            VBox notificationCard = new VBox(8);
            notificationCard.setPadding(new Insets(15));
            notificationCard.setStyle(
                    "-fx-background-color: #ffffff;" +
                            "-fx-background-radius: 12;" +
                            "-fx-border-color: #d0dbe8;" +
                            "-fx-border-width: 1;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 4, 0.1, 1, 1);");
            notificationCard.setOnMouseEntered(e -> notificationCard.setStyle(
                    "-fx-background-color: #eaf3ff;" +
                            "-fx-background-radius: 12;" +
                            "-fx-border-color: #b6c4d6;" +
                            "-fx-border-width: 1;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 6, 0.15, 2, 2);"));
            notificationCard.setOnMouseExited(e -> notificationCard.setStyle(
                    "-fx-background-color: #ffffff;" +
                            "-fx-background-radius: 12;" +
                            "-fx-border-color: #d0dbe8;" +
                            "-fx-border-width: 1;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 4, 0.1, 1, 1);"));

            Label titleLabel = new Label("🚨 " + emergencyType + " Alert");
            titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

            Label locationLabel = new Label("Location: " + location);
            Label descriptionLabel = new Label("Description: " + description);
            descriptionLabel.setWrapText(true);

            // Inside the displayNotifications method, within the for loop:

            // ... existing code for titleLabel, locationLabel, descriptionLabel ...

            Button quickResponseButton = new Button("Quick Response");
            quickResponseButton.setStyle(
                    "-fx-background-color: #007bff; " + // Blue color
                            "-fx-text-fill: white; " +
                            "-fx-padding: 8px 15px; " +
                            "-fx-font-weight: bold; " +
                            "-fx-background-radius: 5;");
            quickResponseButton.setCursor(Cursor.HAND);

            quickResponseButton.setOnAction(e -> {
                // Call a new method to handle the quick response action
                handleQuickResponse(doc, popupStage);
                popupStage.close(); // Optionally close the notification popup after action
            });

            HBox buttonBox = new HBox(10, quickResponseButton);
            buttonBox.setAlignment(Pos.CENTER_RIGHT);

            notificationCard.getChildren().addAll(titleLabel, locationLabel, descriptionLabel, buttonBox);

            // ... rest of the loop and method ...
            // notificationCard.getChildren().addAll(titleLabel,locationLabel,
            // descriptionLabel);
            notificationList.getChildren().add(notificationCard);
        }

        ScrollPane scrollPane = new ScrollPane(notificationList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        Scene scene = new Scene(scrollPane, 400, 500);
        popupStage.setTitle("Emergency Notifications");
        popupStage.setScene(scene);
        popupStage.show();
    }

    // Add this new method to your AdminDashboard class

    // Corrected handleQuickResponse method in AdminDashboard.java
    private void handleQuickResponse(QueryDocumentSnapshot emergencyDoc, Stage popupStage) {
        String emergencyType = emergencyDoc.getString("emergencyType");
        String location = emergencyDoc.getString("location");
        String description = emergencyDoc.getString("description");

        // Optional: Add a debug print to see the exact string value
        System.out.println("Emergency type received: '" + emergencyType + "'");

        popupStage.close();

        // Use a switch statement with the correct labels from Emergency.java
        switch (emergencyType.toUpperCase().trim()) {
            case "MEDICAL":
                dispatchAmbulance(location, description);
                break;
            case "FIRE":
                dispatchDisasterManagementTeam(location, description);
                break;
            case "COPS":
                dispatchDisasterManagementTeam(location, description);
                break;
            case "BOMB":
                // Create a new method for Bomb emergencies
                dispatchBombSquad(location, description);
                break;
            case "WOMEN HELPLINE":
                // Create a new method for Women's Helpline
                assignNirbhayaPathak(location, description);
                break;
            case "DISASTER":
                // Create a new method for Disaster management
                dispatchDisasterManagementTeam(location, description);
                break;
            default:
                showAlert("Quick Response", "No specific action defined for this emergency type: " + emergencyType);
                break;
        }
    }

    private void dispatchDisasterManagementTeam(String location, String description) {
        // Show a confirmation dialog to the admin
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Crowd Control Emergency");
        alert.setHeaderText("Extra force required for crowd control");
        alert.setContentText("Emergency at: " + location + "\nDescription: " + description
                + "\n\nDo you want to dispatch an extra force?");

        alert.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                // Logic to update a Firestore collection or send a message
                // E.g., create a new document in a "dispatches" collection
                // or send a message to the relevant officers via your chat system.
                System.out.println("Extra force dispatched to " + location);
                showAlert("Action Taken", "Extra force has been dispatched for crowd control.");
            }
        });
    }

    // Add this method to your AdminDashboard class
    private void dispatchBombSquad(String location, String description) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("BOMB Threat Action");
        alert.setHeaderText("Dispatch Bomb Squad");
        alert.setContentText("Emergency at: " + location + "\nDescription: " + description
                + "\n\nDo you want to dispatch the bomb squad?");

        alert.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                // Log the action to the console
                System.out.println("Bomb squad dispatched to " + location);

                // Here you would add code to update the Firestore document status
                // For example: updateEmergencyStatus(docId, "Bomb Squad Dispatched");

                showAlert("Action Taken", "Bomb squad has been dispatched.");
            }
        });
    }

    private void assignNirbhayaPathak(String location, String description) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Women's Helpline Emergency");
        alert.setHeaderText("Assign Nirbhaya Pathak");
        alert.setContentText(
                "Emergency at: " + location + "\nDescription: " + description + "\n\nAssign the Nirbhaya Pathak unit?");

        alert.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                // Logic to assign Nirbhaya Pathak
                System.out.println("Nirbhaya Pathak assigned to " + location);
                showAlert("Action Taken", "Nirbhaya Pathak has been assigned to the location.");
            }
        });
    }

    private void dispatchAmbulance(String location, String description) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Medical Emergency");
        alert.setHeaderText("Dispatch Ambulance");
        alert.setContentText("Emergency at: " + location + "\nDescription: " + description
                + "\n\nDo you want to dispatch an ambulance?");

        alert.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                // Logic to dispatch an ambulance
                System.out.println("Ambulance dispatched to " + location);
                showAlert("Action Taken", "An ambulance has been dispatched.");
            }
        });
    }

    private void allocateFestivalForce(String location, String description) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Festival Duty Emergency");
        alert.setHeaderText("Allocate Extra Force for Festival");
        alert.setContentText("Emergency at: " + location + "\nDescription: " + description
                + "\n\nAllocate additional police force for the festival?");

        alert.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                // Logic to allocate force for festival duty
                System.out.println("Additional force allocated for festival at " + location);
                showAlert("Action Taken", "Additional police force has been allocated for festival duty.");
            }
        });
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void updateStaffAvailabilityChart() {
        try {
            // 1. Get values from TextFields and parse them to integers
            int available = Integer.parseInt(availableCountField.getText());
            int onDuty = Integer.parseInt(onDutyCountField.getText());
            int onLeave = Integer.parseInt(onLeaveCountField.getText());

            // 2. Basic validation: Ensure numbers are not negative
            if (available < 0 || onDuty < 0 || onLeave < 0) {
                showAlert("Counts cannot be negative. Please enter non-negative numbers.");
                return; // Stop the method if input is invalid
            }

            // 3. Create PieChart.Data objects from the input values
            ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                    new PieChart.Data("Available", available),
                    new PieChart.Data("On Duty", onDuty),
                    new PieChart.Data("On Leave", onLeave));

            // 4. Set the new data to the PieChart, which will redraw it
            staffAvailabilityChart.setData(pieChartData);

        } catch (NumberFormatException e) {
            // 5. Error handling: If user enters non-numeric text
            showAlert("Invalid input. Please enter valid numbers for counts.");
        }
    }

    // --- Helper method for showing alerts (also outside getScene()) ---
    private void showAlert(String message) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private static class Officer {
        String imagePath;
        String name;
        String role;

        public Officer(String imagePath, String name, String role) {
            this.imagePath = imagePath;
            this.name = name;
            this.role = role;
        }

        public String getImagePath() {
            return imagePath;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }
    }

    private VBox getOfficerListView() {
        VBox listContainer = new VBox(15);
        listContainer.setPadding(new Insets(20));
        listContainer.setStyle("-fx-background-color: #f4f8fc;");

        Label heading = new Label("👮 Officer List");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        heading.setTextFill(Color.web("#0B3D91"));
        heading.setPadding(new Insets(0, 0, 10, 10));

        // Add Officer button
        Button addOfficerButton = new Button(" Add New Officer");
        addOfficerButton.setStyle(
                "-fx-background-color: #28a745; " + // Green color
                        "-fx-text-fill: white; " +
                        "-fx-padding: 10px 20px; " +
                        "-fx-border-radius: 5px; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold;");
        addOfficerButton.setOnMouseEntered(e -> addOfficerButton.setStyle(
                "-fx-background-color: #218838; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px; -fx-font-size: 14px; -fx-font-weight: bold;"));
        addOfficerButton.setOnMouseExited(e -> addOfficerButton.setStyle(
                "-fx-background-color: #28a745; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-border-radius: 5px; -fx-font-size: 14px; -fx-font-weight: bold;"));

        addOfficerButton.setOnAction(e -> showAddOfficerDialog());

        listContainer.getChildren().addAll(heading, addOfficerButton);

        VBox officerCardsContainer = new VBox(10); // Container for individual officer cards
        officerCardsContainer.setPadding(new Insets(10, 0, 0, 0));

        // Populate officer cards
        updateOfficerCards(officerCardsContainer);

        listContainer.getChildren().add(officerCardsContainer);
        return listContainer;
    }

    private void updateOfficerCards(VBox officerCardsContainer) {
        officerCardsContainer.getChildren().clear(); // Clear existing cards

        for (Officer officer : officersData) {
            ImageView image = new ImageView(new Image(officer.getImagePath()));
            image.setFitWidth(60);
            image.setFitHeight(60);
            Circle clip = new Circle(30, 30, 30); // Center at (30,30), radius 30
            image.setClip(clip); // Make image circular

            Label name = new Label(officer.getName());
            name.setFont(Font.font("Arial", FontWeight.BOLD, 16));
            name.setTextFill(Color.web("#1B1F3B"));

            Label role = new Label(officer.getRole());
            role.setFont(Font.font("Arial", FontPosture.ITALIC, 14));
            role.setTextFill(Color.web("#555"));

            VBox textInfo = new VBox(5, name, role);
            textInfo.setAlignment(Pos.CENTER_LEFT);
            HBox.setHgrow(textInfo, javafx.scene.layout.Priority.ALWAYS); // Allow text info to grow

            Button editButton = new Button(" Edit");
            editButton.setStyle("-fx-background-color: #ffc107; -fx-text-fill: black; -fx-background-radius: 5;");
            editButton.setOnMouseEntered(
                    e -> editButton.setStyle(
                            "-fx-background-color: #e0a800; -fx-text-fill: black; -fx-background-radius: 5;"));
            editButton.setOnMouseExited(
                    e -> editButton.setStyle(
                            "-fx-background-color: #ffc107; -fx-text-fill: black; -fx-background-radius: 5;"));
            editButton.setOnAction(e -> showEditOfficerDialog(officer));

            Button deleteButton = new Button("Delete");
            deleteButton.setStyle("-fx-background-color: #dc3545; -fx-text-fill: white; -fx-background-radius: 5;");
            deleteButton.setOnMouseEntered(
                    e -> deleteButton.setStyle(
                            "-fx-background-color: #c82333; -fx-text-fill: white; -fx-background-radius: 5;"));
            deleteButton.setOnMouseExited(
                    e -> deleteButton.setStyle(
                            "-fx-background-color: #dc3545; -fx-text-fill: white; -fx-background-radius: 5;"));
            deleteButton.setOnAction(e -> deleteOfficer(officer));

            HBox buttons = new HBox(10, editButton, deleteButton);
            buttons.setAlignment(Pos.CENTER_RIGHT);

            HBox card = new HBox(15, image, textInfo, buttons);
            card.setPadding(new Insets(10));
            card.setAlignment(Pos.CENTER_LEFT);
            card.setStyle(
                    "-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 5, 0, 2, 2);");
            card.setCursor(Cursor.HAND);

            card.setOnMouseEntered(e -> card.setStyle(
                    "-fx-background-color: #e0f0ff; -fx-background-radius: 12; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.15), 5, 0, 3, 3);"));
            card.setOnMouseExited(e -> card.setStyle(
                    "-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 5, 0, 2, 2);"));

            officerCardsContainer.getChildren().add(card);
        }
    }

    private void showAddOfficerDialog() {
        Alert dialog = new Alert(AlertType.CONFIRMATION);
        dialog.setTitle("Add New Officer");
        dialog.setHeaderText("Enter officer details:");

        VBox content = new VBox(10);
        TextField nameField = new TextField();
        nameField.setPromptText("Officer Name");
        TextField roleField = new TextField();
        roleField.setPromptText("Officer Role");
        TextField imagePathField = new TextField();
        imagePathField.setPromptText("Image Path (e.g., Assets/image/policeprofileimage.jpeg)");

        content.getChildren().addAll(
                new Label("Name:"), nameField,
                new Label("Role:"), roleField,
                new Label("Image Path:"), imagePathField);
        dialog.getDialogPane().setContent(content);

        dialog.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                String name = nameField.getText();
                String role = roleField.getText();
                String imagePath = imagePathField.getText();

                if (!name.isEmpty() && !role.isEmpty() && !imagePath.isEmpty()) {
                    officersData.add(new Officer(imagePath, name, role));
                    // Refresh the officer list view
                    centerPane.getChildren().clear();
                    centerPane.getChildren().add(getOfficerListView());
                } else {
                    showAlert("Please fill in all fields to add a new officer.");
                }
            }
        });
    }

    private void showEditOfficerDialog(Officer officer) {
        Alert dialog = new Alert(AlertType.CONFIRMATION);
        dialog.setTitle("Edit Officer");
        dialog.setHeaderText("Edit officer details:");

        VBox content = new VBox(10);
        TextField nameField = new TextField(officer.getName());
        nameField.setPromptText("Officer Name");
        TextField roleField = new TextField(officer.getRole());
        roleField.setPromptText("Officer Role");
        TextField imagePathField = new TextField(officer.getImagePath());
        imagePathField.setPromptText("Image Path (e.g., Assets/image/policeprofileimage.jpegg)");

        content.getChildren().addAll(
                new Label("Name:"), nameField,
                new Label("Role:"), roleField,
                new Label("Image Path:"), imagePathField);
        dialog.getDialogPane().setContent(content);

        dialog.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                String newName = nameField.getText();
                String newRole = roleField.getText();
                String newImagePath = imagePathField.getText();

                if (!newName.isEmpty() && !newRole.isEmpty() && !newImagePath.isEmpty()) {
                    officer.setName(newName);
                    officer.setRole(newRole);
                    officer.imagePath = newImagePath; // Update image path directly

                    // Refresh the officer list view
                    centerPane.getChildren().clear();
                    centerPane.getChildren().add(getOfficerListView());
                } else {
                    showAlert("Please fill in all fields to update officer details.");
                }
            }
        });
    }

    private void deleteOfficer(Officer officer) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Delete Officer");
        alert.setHeaderText("Delete " + officer.getName() + "?");
        alert.setContentText("Are you sure you want to delete this officer?");

        alert.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                officersData.remove(officer);
                // Refresh the officer list view
                centerPane.getChildren().clear();
                centerPane.getChildren().add(getOfficerListView());
            }
        });
    }

    private void handleBackButton() {
        admindashboard.setScene(adminScene);
    }

}