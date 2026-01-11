package navigation.View;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.List;
import navigation.Controller.FirebaseInitializer;
import navigation.Model.Duty;
import com.google.api.core.ApiFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.api.core.ApiFutureCallback;
import com.google.api.core.ApiFutures;
import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.util.Duration;

import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.FieldValue;

import javafx.scene.layout.Region;
import javafx.scene.layout.Priority;

// public class DutyPage {

//     private Button backBtn;
//     private TableView<Duty> dutyTable = new TableView<>();
//     private ObservableList<Duty> dutyData = FXCollections.observableArrayList();
//     private ObservableList<Duty> filteredDutyData = FXCollections.observableArrayList();

//     @SuppressWarnings("unchecked")
//     public Scene getScene() throws Exception {

//         Label appName = new Label("YoddhaConnect");
//         appName.setFont(Font.font("Arial", FontWeight.BOLD, 24));
//         appName.setTextFill(Color.WHITE);

//         Label slogan = new Label("Discipline. Duty. Dignity.");
//         slogan.setFont(Font.font("Arial", 18));
//         slogan.setTextFill(Color.WHITE);

//         VBox titleAndSloganBox = new VBox(5, appName, slogan);
//         titleAndSloganBox.setAlignment(Pos.CENTER);

//         backBtn = new Button("⬅ Back");
//         backBtn.setStyle(
//                 "-fx-background-color: transparent;" +
//                         "-fx-text-fill: white;" +
//                         "-fx-font-size: 14px;" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-cursor: hand;");
//         backBtn.setOnMouseEntered(e -> backBtn.setStyle(
//                 "-fx-background-color: rgba(255, 255, 255, 0.2);" +
//                         "-fx-text-fill: white;" +
//                         "-fx-font-size: 14px;" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-background-radius: 5;" +
//                         "-fx-cursor: hand;"));
//         backBtn.setOnMouseExited(e -> backBtn.setStyle(
//                 "-fx-background-color: transparent;" +
//                         "-fx-text-fill: white;" +
//                         "-fx-font-size: 14px;" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-cursor: hand;"));

//         HBox topContent = new HBox(20);
//         topContent.setAlignment(Pos.CENTER_LEFT);
//         topContent.setPadding(new Insets(20, 10, 20, 10));

//         topContent.getChildren().add(backBtn);

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);
//         topContent.getChildren().add(spacer);

//         topContent.getChildren().add(titleAndSloganBox);

//         Region spacer2 = new Region();
//         HBox.setHgrow(spacer2, Priority.ALWAYS);
//         topContent.getChildren().add(spacer2);

//         VBox topbarLayout = new VBox();
//         topbarLayout.getChildren().add(topContent);
//         topbarLayout.setAlignment(Pos.CENTER);
//         topbarLayout.setPadding(new Insets(0));
//         topbarLayout.setStyle(
//                 "-fx-background-color: #2b4f81;" +
//                         "-fx-border-color: #1d3557;" +
//                         "-fx-border-width: 0 0 3px 0;" +
//                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");

//         Label titleLabel = new Label("📅 Duty Management");
//         titleLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 26));
//         titleLabel.setTextFill(Color.web("#001f4d"));
//         titleLabel.setPadding(new Insets(20));

//         String inputFieldStyle = "-fx-background-color: white; -fx-background-radius: 8; -fx-border-color: #cccccc; -fx-border-width: 1; -fx-border-radius: 8; -fx-padding: 10;";
//         String inputFieldHoverStyle = "-fx-background-color: #e0f2f7; -fx-border-color: #007bff; -fx-border-width: 2;";

//         TextField officerField = new TextField();
//         officerField.setPromptText("Officer name");
//         officerField.setMaxWidth(300);
//         officerField.setStyle(inputFieldStyle);
//         officerField.setOnMouseEntered(e -> officerField.setStyle(inputFieldStyle + inputFieldHoverStyle));
//         officerField.setOnMouseExited(e -> officerField.setStyle(inputFieldStyle));

//         DatePicker datePicker = new DatePicker();
//         datePicker.setMaxWidth(300);
//         datePicker.setPromptText("Enter date");
//         datePicker.setStyle(inputFieldStyle);
//         datePicker.setOnMouseEntered(e -> datePicker.setStyle(inputFieldStyle + inputFieldHoverStyle));
//         datePicker.setOnMouseExited(e -> datePicker.setStyle(inputFieldStyle));

//         TextField timeField = new TextField();
//         timeField.setPromptText("Time (e.g., 09:00 AM)");
//         timeField.setMaxWidth(300);
//         timeField.setStyle(inputFieldStyle);
//         timeField.setOnMouseEntered(e -> timeField.setStyle(inputFieldStyle + inputFieldHoverStyle));
//         timeField.setOnMouseExited(e -> timeField.setStyle(inputFieldStyle));

//         ComboBox<String> dutyType = new ComboBox<>();
//         dutyType.getItems().addAll("Patrolling", "Investigation", "Traffic Control", "Emergency Response",
//                 "Administrative");
//         dutyType.setPromptText("Select Duty Type");
//         dutyType.setMaxWidth(300);
//         dutyType.setStyle(inputFieldStyle);
//         dutyType.setOnMouseEntered(e -> dutyType.setStyle(inputFieldStyle + inputFieldHoverStyle));
//         dutyType.setOnMouseExited(e -> dutyType.setStyle(inputFieldStyle));

//         CheckBox priorityCheck = new CheckBox("High Priority");
//         priorityCheck.setStyle("-fx-font-size: 14px; -fx-text-fill: #333333;");

//         ToggleGroup shiftGroup = new ToggleGroup();
//         RadioButton morning = new RadioButton("Morning");
//         RadioButton evening = new RadioButton("Evening");
//         RadioButton night = new RadioButton("Night");
//         morning.setToggleGroup(shiftGroup);
//         evening.setToggleGroup(shiftGroup);
//         night.setToggleGroup(shiftGroup);
//         String radioStyle = "-fx-font-size: 14px; -fx-text-fill: #333333;";
//         morning.setStyle(radioStyle);
//         evening.setStyle(radioStyle);
//         night.setStyle(radioStyle);

//         HBox shiftBox = new HBox(20, morning, evening, night);
//         shiftBox.setAlignment(Pos.CENTER);

//         Button assignBtn = new Button("✅ Assign Duty");
//         assignBtn.setStyle(
//                 "-fx-background-color: #007bff; -fx-text-fill: white; -fx-font-size: 16px; " +
//                         "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 10 25; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");
//         assignBtn.setOnMouseEntered(e -> assignBtn.setStyle(
//                 "-fx-background-color: #0056b3; -fx-text-fill: white; -fx-font-size: 16px; " +
//                         "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 10 25; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);"));
//         assignBtn.setOnMouseExited(e -> assignBtn.setStyle(
//                 "-fx-background-color: #007bff; -fx-text-fill: white; -fx-font-size: 16px; " +
//                         "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 10 25; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);"));

//         assignBtn.setOnAction(e -> {
//             String officer = officerField.getText();
//             String date = datePicker.getValue() != null ? datePicker.getValue().toString() : "";
//             String time = timeField.getText();
//             String dutyTypeVal = dutyType.getValue();
//             Toggle selectedToggle = shiftGroup.getSelectedToggle();
//             String shift = (selectedToggle != null) ? ((RadioButton) selectedToggle).getText() : "";
//             Boolean highPriority = priorityCheck.isSelected();

//             if (officer.isEmpty() || date.isEmpty() || time.isEmpty() || dutyTypeVal == null || dutyTypeVal.isEmpty()
//                     || shift.isEmpty()) {
//                 showAlert("Please fill all fields.");
//                 return;
//             }

//             Map<String, Object> data = new HashMap<>();
//             data.put("officerName", officer);
//             data.put("date", date);
//             data.put("time", time);
//             data.put("dutyType", dutyTypeVal);
//             data.put("shift", shift);
//             data.put("highPriority", highPriority);
//             data.put("timestamp", System.currentTimeMillis());

//             try {
//                 FirebaseInitializer.db.collection("duty").add(data).get();
//                 showToast(AdminFront.primaryStage, "Duty assigned successfully!");

//                 // Create and add notification data to the 'notifications' collection
//                 Map<String, Object> notificationData = new HashMap<>();
//                 notificationData.put("type", "Duty Assigned");
//                 notificationData.put("title", "New Duty Assignment: " + dutyTypeVal);
//                 notificationData.put("message", "You have been assigned to " + dutyTypeVal + " duty on " + date + " at "
//                         + time + " for " + shift + " shift.");
//                 notificationData.put("timestamp", FieldValue.serverTimestamp()); // Use server timestamp for accuracy
//                 notificationData.put("isRead", false); // Default to unread
//                 notificationData.put("targetOfficer", officer); // Target the specific officer

//                 ApiFuture<DocumentReference> notificationFuture = FirebaseInitializer.db.collection("notifications")
//                         .add(notificationData);

//                 ApiFutures.addCallback(notificationFuture, new ApiFutureCallback<DocumentReference>() {
//                     @Override
//                     public void onSuccess(DocumentReference result) {
//                         System.out.println("Notification added successfully for duty: " + result.getId());
//                     }

//                     @Override
//                     public void onFailure(Throwable t) {
//                         System.err.println("Error adding notification for duty: " + t.getMessage());

//                     }
//                 }, MoreExecutors.directExecutor());

//                 officerField.clear();
//                 datePicker.setValue(null);
//                 timeField.clear();
//                 dutyType.setValue(null);
//                 priorityCheck.setSelected(false);
//                 shiftGroup.selectToggle(null);

//                 fetchAndDisplayDuties();

//             } catch (InterruptedException | ExecutionException e1) {
//                 e1.printStackTrace();
//                 showAlert("Error assigning duty: " + e1.getMessage());
//             }
//         });

//         // हा भाग काढून टाकला आहे कारण तो अनावश्यक होता
//         // तुम्ही आधीपासूनच assignBtn च्या लॉजिकमध्ये notification add करत आहात.

//         backBtn.setOnAction(e -> {
//             AdminDashboard dashboard = new AdminDashboard();
//             AdminFront.primaryStage.setScene(dashboard.getScene());
//         });

//         VBox form = new VBox(20, titleLabel, officerField, datePicker, timeField, dutyType, shiftBox,
//                 assignBtn);
//         form.setPadding(new Insets(30));
//         form.setStyle(
//                 "-fx-background-color: #ffffff;" +
//                         "-fx-background-radius: 15;" +
//                         "-fx-border-color: #e0e0e0; -fx-border-width: 1;" +
//                         "-fx-border-radius: 15;" +
//                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");
//         form.setMaxWidth(400);
//         form.setAlignment(Pos.CENTER);

//         TextField searchDutyField = new TextField();
//         searchDutyField.setPromptText("Search Officer, Duty Type or Shift...");
//         searchDutyField.setMaxWidth(400);
//         searchDutyField.setStyle(inputFieldStyle);
//         searchDutyField.setOnMouseEntered(e -> searchDutyField.setStyle(inputFieldStyle + inputFieldHoverStyle));
//         searchDutyField.setOnMouseExited(e -> searchDutyField.setStyle(inputFieldStyle));

//         searchDutyField.textProperty().addListener((obs, oldVal, newVal) -> {
//             filteredDutyData.setAll(
//                     dutyData.filtered(d -> d.getOfficerName().toLowerCase().contains(newVal.toLowerCase())
//                             || d.getDutyType().toLowerCase().contains(newVal.toLowerCase())
//                             || d.getShift().toLowerCase().contains(newVal.toLowerCase())));
//         });

//         TableColumn<Duty, String> officerCol = new TableColumn<>("Officer Name");
//         officerCol.setCellValueFactory(new PropertyValueFactory<>("officerName"));
//         officerCol.setPrefWidth(120);

//         TableColumn<Duty, String> dateCol = new TableColumn<>("Date");
//         dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
//         dateCol.setPrefWidth(100);

//         TableColumn<Duty, String> timeCol = new TableColumn<>("Time");
//         timeCol.setCellValueFactory(new PropertyValueFactory<>("time"));
//         timeCol.setPrefWidth(80);

//         TableColumn<Duty, String> dutyTypeCol = new TableColumn<>("Duty Type");
//         dutyTypeCol.setCellValueFactory(new PropertyValueFactory<>("dutyType"));
//         dutyTypeCol.setPrefWidth(130);

//         TableColumn<Duty, String> shiftCol = new TableColumn<>("Shift");
//         shiftCol.setCellValueFactory(new PropertyValueFactory<>("shift"));
//         shiftCol.setPrefWidth(80);

//         dutyTable.getColumns().addAll(officerCol, dateCol, timeCol, dutyTypeCol, shiftCol);
//         dutyTable.setItems(filteredDutyData);

//         ScrollPane tableScrollPane = new ScrollPane(dutyTable);
//         tableScrollPane.setFitToWidth(true);
//         tableScrollPane.setPrefHeight(400);
//         tableScrollPane.setStyle("-fx-background: transparent; -fx-border-color: transparent;");

//         VBox dutyTableSection = new VBox(15, searchDutyField, tableScrollPane);
//         dutyTableSection.setPadding(new Insets(20));
//         dutyTableSection.setAlignment(Pos.TOP_CENTER);
//         dutyTableSection.setMaxWidth(800);

//         HBox mainContent = new HBox(30, form, dutyTableSection);
//         mainContent.setAlignment(Pos.TOP_CENTER);
//         mainContent.setPadding(new Insets(30));
//         mainContent.setStyle("-fx-background-color: #f4f9ff;");

//         BorderPane root = new BorderPane();
//         root.setTop(topbarLayout);
//         root.setCenter(mainContent);
//         root.setStyle("-fx-background-color: #f4f9ff;");

//         fetchAndDisplayDuties();

//         return new Scene(root, 1550, 800);
//     }

//     private void fetchAndDisplayDuties() {
//         dutyData.clear();
//         new Thread(() -> {
//             try {
//                 ApiFuture<QuerySnapshot> future = FirebaseInitializer.db
//                         .collection("duty")
//                         .orderBy("timestamp", Query.Direction.DESCENDING)
//                         .get();

//                 List<QueryDocumentSnapshot> dutyDocuments = future.get().getDocuments();

//                 Platform.runLater(() -> {
//                     if (dutyDocuments.isEmpty()) {
//                         System.out.println("No duties found in Firestore.");
//                         dutyTable.setPlaceholder(new Label("No duty records found."));
//                     } else {
//                         dutyTable.setPlaceholder(null);
//                         for (QueryDocumentSnapshot doc : dutyDocuments) {
//                             String officerName = doc.getString("officerName");
//                             String date = doc.getString("date");
//                             String time = doc.getString("time");
//                             String dutyType = doc.getString("dutyType");
//                             String shift = doc.getString("shift");

//                             Boolean highPriority = doc.getBoolean("highPriority");
//                             if (highPriority == null) {
//                                 highPriority = false;
//                             }
//                             dutyData.add(new Duty(officerName, date, time, dutyType, shift));
//                         }
//                         System.out.println("Duties fetched and displayed in TableView.");
//                     }
//                     filteredDutyData.setAll(dutyData);
//                 });

//             } catch (InterruptedException | ExecutionException e) {
//                 System.err.println("Error fetching duties: " + e.getMessage());
//                 e.printStackTrace();
//                 Platform.runLater(() -> {
//                     showAlert("Error fetching duties: " + e.getMessage());
//                     dutyTable.setPlaceholder(new Label("Error loading duties: " + e.getMessage()));
//                 });
//             }
//         }).start();
//     }

//     private void showAlert(String message) {
//         Alert alert = new Alert(Alert.AlertType.WARNING);
//         alert.setTitle("Alert");
//         alert.setHeaderText(null);
//         alert.setContentText(message);
//         alert.showAndWait();
//     }

//     public static void showToast(Stage ownerStage, String message) {
//         Popup popup = new Popup();

//         Label label = new Label(message);
//         label.setStyle(
//                 "-fx-background-color: #2b4f81; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-font-weight: bold; -fx-background-radius: 10;");
//         label.setOpacity(0);

//         popup.getContent().add(label);
//         popup.setAutoFix(true);
//         popup.setAutoHide(true);
//         popup.show(ownerStage);

//         FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.5), label);
//         fadeIn.setFromValue(0);
//         fadeIn.setToValue(1);
//         fadeIn.setOnFinished(event -> {
//             PauseTransition pause = new PauseTransition(Duration.seconds(2));
//             pause.setOnFinished(e -> {
//                 FadeTransition fadeOut = new FadeTransition(Duration.seconds(0.5), label);
//                 fadeOut.setFromValue(1);
//                 fadeOut.setToValue(0);
//                 fadeOut.setOnFinished(ev -> popup.hide());
//                 fadeOut.play();
//             });
//             pause.play();
//         });
//         fadeIn.play();
//     }
// }

// package com.example.View;

// import java.util.HashMap;
// import java.util.Map;
// import java.util.concurrent.ExecutionException;
// import java.util.List;

// import com.example.Controller.FirebaseInitializer;
// import com.example.Model.Duty;
// import com.google.api.core.ApiFuture;
// import com.google.common.util.concurrent.MoreExecutors;
// import com.google.api.core.ApiFutureCallback;
// import com.google.api.core.ApiFutures;
// import com.google.cloud.firestore.Query;
// import com.google.cloud.firestore.QueryDocumentSnapshot;
// import com.google.cloud.firestore.QuerySnapshot;

// import javafx.animation.FadeTransition;
// import javafx.animation.PauseTransition;
// import javafx.application.Platform;
// import javafx.collections.FXCollections;
// import javafx.collections.ObservableList;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;

// import javafx.scene.Scene;
// import javafx.scene.control.Alert;
// import javafx.scene.control.Button;
// import javafx.scene.control.CheckBox;
// import javafx.scene.control.ComboBox;
// import javafx.scene.control.DatePicker;
// import javafx.scene.control.Label;
// import javafx.scene.control.RadioButton;
// import javafx.scene.control.TableView;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.control.TableColumn;
// import javafx.scene.control.cell.PropertyValueFactory;

// import javafx.scene.control.TextField;
// import javafx.scene.control.Toggle;
// import javafx.scene.control.ToggleGroup;
// import javafx.scene.layout.BorderPane;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.Popup;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// import com.google.cloud.firestore.DocumentReference; 
// import com.google.cloud.firestore.FieldValue;

//  import javafx.scene.layout.Region;
// import javafx.scene.layout.Priority;

public class DutyPage {

    private Button backBtn;
    private TableView<Duty> dutyTable = new TableView<>();
    private ObservableList<Duty> dutyData = FXCollections.observableArrayList();
    private ObservableList<Duty> filteredDutyData = FXCollections.observableArrayList();

    @SuppressWarnings("unchecked")
    public Scene getScene() throws Exception {

        Label appName = new Label("YoddhaConnect");
        appName.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        appName.setTextFill(Color.WHITE);
        // Label slogan = new Label("Discipline. Duty. Dignity.");
        // slogan.setFont(Font.font("Arial", 18));
        // slogan.setTextFill(Color.WHITE);
        Label slogan = new Label("Smart Policing.Stronger Communities");
        slogan.setStyle("-fx-text-fill: white; -fx-font-style: italic;");

        VBox titleAndSloganBox = new VBox(5, appName, slogan);
        titleAndSloganBox.setAlignment(Pos.CENTER);

        backBtn = new Button("⬅ Back");
        backBtn.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;");
        backBtn.setOnMouseEntered(e -> backBtn.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.2);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 5;" +
                        "-fx-cursor: hand;"));
        backBtn.setOnMouseExited(e -> backBtn.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;"));
        HBox topContent = new HBox(20);
        topContent.setAlignment(Pos.CENTER_LEFT);
        topContent.setPadding(new Insets(20, 10, 20, 10));

        topContent.getChildren().add(backBtn);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        topContent.getChildren().add(spacer);

        topContent.getChildren().add(titleAndSloganBox);

        Region spacer2 = new Region();
        HBox.setHgrow(spacer2, Priority.ALWAYS);
        topContent.getChildren().add(spacer2);

        VBox topbarLayout = new VBox();
        topbarLayout.getChildren().add(topContent);
        topbarLayout.setAlignment(Pos.CENTER);
        topbarLayout.setPadding(new Insets(0));
        topbarLayout.setStyle(
                "-fx-background-color: #2b4f81;" +
                        "-fx-border-color: #1d3557;" +
                        "-fx-border-width: 0 0 3px 0;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");

        Label titleLabel = new Label("📅 Duty Management");
        titleLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 26));
        titleLabel.setTextFill(Color.web("#001f4d"));
        titleLabel.setPadding(new Insets(20));

        String inputFieldStyle = "-fx-background-color: white; -fx-background-radius: 8; -fx-border-color: #cccccc; -fx-border-width: 1; -fx-border-radius: 8; -fx-padding: 10;";
        String inputFieldHoverStyle = "-fx-background-color: #e0f2f7; -fx-border-color: #007bff; -fx-border-width: 2;";

        TextField officerField = new TextField();
        officerField.setPromptText("Officer name");
        officerField.setMaxWidth(300);
        officerField.setStyle(inputFieldStyle);
        officerField.setOnMouseEntered(e -> officerField.setStyle(inputFieldStyle + inputFieldHoverStyle));
        officerField.setOnMouseExited(e -> officerField.setStyle(inputFieldStyle));

        DatePicker datePicker = new DatePicker();
        datePicker.setMaxWidth(300);
        datePicker.setPromptText("Enter date");
        datePicker.setStyle(inputFieldStyle);
        datePicker.setOnMouseEntered(e -> datePicker.setStyle(inputFieldStyle + inputFieldHoverStyle));
        datePicker.setOnMouseExited(e -> datePicker.setStyle(inputFieldStyle));

        TextField timeField = new TextField();
        timeField.setPromptText("Time (e.g., 09:00 AM)");
        timeField.setMaxWidth(300);
        timeField.setStyle(inputFieldStyle);
        timeField.setOnMouseEntered(e -> timeField.setStyle(inputFieldStyle + inputFieldHoverStyle));
        timeField.setOnMouseExited(e -> timeField.setStyle(inputFieldStyle));

        ComboBox<String> dutyType = new ComboBox<>();
        dutyType.getItems().addAll("Patrolling", "Investigation", "Traffic Control", "Emergency Response",
                "Administrative");
        dutyType.setPromptText("Select Duty Type");
        dutyType.setMaxWidth(300);
        dutyType.setStyle(inputFieldStyle);
        dutyType.setOnMouseEntered(e -> dutyType.setStyle(inputFieldStyle + inputFieldHoverStyle));
        dutyType.setOnMouseExited(e -> dutyType.setStyle(inputFieldStyle));

        ToggleGroup shiftGroup = new ToggleGroup();
        RadioButton morning = new RadioButton("Morning");
        RadioButton evening = new RadioButton("Evening");
        RadioButton night = new RadioButton("Night");
        morning.setToggleGroup(shiftGroup);
        evening.setToggleGroup(shiftGroup);
        night.setToggleGroup(shiftGroup);
        String radioStyle = "-fx-font-size: 14px; -fx-text-fill: #333333;";
        morning.setStyle(radioStyle);
        evening.setStyle(radioStyle);
        night.setStyle(radioStyle);

        HBox shiftBox = new HBox(20, morning, evening, night);
        shiftBox.setAlignment(Pos.CENTER);

        Button assignBtn = new Button("✅ Assign Duty");
        assignBtn.setStyle(
                "-fx-background-color: #007bff; -fx-text-fill: white; -fx-font-size: 16px; " +
                        "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 10 25; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");
        assignBtn.setOnMouseEntered(e -> assignBtn.setStyle(
                "-fx-background-color: #0056b3; -fx-text-fill: white; -fx-font-size: 16px; " +
                        "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 10 25; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);"));
        assignBtn.setOnMouseExited(e -> assignBtn.setStyle(
                "-fx-background-color: #007bff; -fx-text-fill: white; -fx-font-size: 16px; " +
                        "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 10 25; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);"));

        assignBtn.setOnAction(e -> {
            String officer = officerField.getText();
            String date = datePicker.getValue() != null ? datePicker.getValue().toString() : "";
            String time = timeField.getText();
            String dutyTypeVal = dutyType.getValue();
            Toggle selectedToggle = shiftGroup.getSelectedToggle();
            String shift = (selectedToggle != null) ? ((RadioButton) selectedToggle).getText() : "";
            // Boolean highPriority = priorityCheck.isSelected();

            if (officer.isEmpty() || date.isEmpty() || time.isEmpty() || dutyTypeVal == null || dutyTypeVal.isEmpty()
                    || shift.isEmpty()) {
                showAlert("Please fill all fields.");
                return;
            }

            Map<String, Object> dutyData = new HashMap<>();
            dutyData.put("officerName", officer);
            dutyData.put("date", date);
            dutyData.put("time", time);
            dutyData.put("dutyType", dutyTypeVal);
            dutyData.put("shift", shift);
            // dutyData.put("highPriority", highPriority);

            // chk it properly
            dutyData.put("timestamp", System.currentTimeMillis());

            try {
                FirebaseInitializer.db.collection("Duty").add(dutyData).get();
                showToast(AdminFront.primaryStage, "Duty assigned successfully!");
                System.out.println("duty added");

                // Create notification data
                Map<String, Object> notificationData = new HashMap<>();
                notificationData.put("type", "Duty Assigned");
                notificationData.put("title", "New Duty Assignment: " + dutyTypeVal);
                notificationData.put("message", "You have been assigned to " + dutyTypeVal + " duty on " + date + " at "
                        + time + " for " + shift + " shift.");

                notificationData.put("timestamp", FieldValue.serverTimestamp()); // Use server timestamp for accuracy
                // notificationData.put("isRead", false); // Default to unread
                notificationData.put("targetOfficer", officer);

                FirebaseInitializer.db.collection("notifications").add(notificationData).get();
                System.out.println("notification for duty added");

                officerField.clear();
                datePicker.setValue(null);
                timeField.clear();
                dutyType.setValue(null);
                // priorityCheck.setSelected(false);
                shiftGroup.selectToggle(null);

                fetchAndDisplayDuties();

            } catch (InterruptedException | ExecutionException e1) {
                e1.printStackTrace();
                showAlert("Error assigning duty: " + e1.getMessage());
            }
        });

        backBtn.setOnAction(e -> {
            AdminDashboard dashboard = new AdminDashboard();
            AdminFront.primaryStage.setScene(dashboard.getScene());
        });

        VBox form = new VBox(20, titleLabel, officerField, datePicker, timeField, dutyType, shiftBox, assignBtn);
        form.setPadding(new Insets(30));
        form.setStyle(
                "-fx-background-color: #ffffff;" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-color: #e0e0e0; -fx-border-width: 1;" +
                        "-fx-border-radius: 15;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");
        form.setMaxWidth(400);
        form.setAlignment(Pos.CENTER);

        TextField searchDutyField = new TextField();
        searchDutyField.setPromptText("Search Officer, Duty Type or Shift...");
        searchDutyField.setMaxWidth(400);
        searchDutyField.setStyle(inputFieldStyle);
        searchDutyField.setOnMouseEntered(e -> searchDutyField.setStyle(inputFieldStyle + inputFieldHoverStyle));
        searchDutyField.setOnMouseExited(e -> searchDutyField.setStyle(inputFieldStyle));

        searchDutyField.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredDutyData.setAll(
                    dutyData.filtered(d -> d.getOfficerName().toLowerCase().contains(newVal.toLowerCase())
                            || d.getDutyType().toLowerCase().contains(newVal.toLowerCase())
                            || d.getShift().toLowerCase().contains(newVal.toLowerCase())));
        });

        TableColumn<Duty, String> officerCol = new TableColumn<>("Officer Name");
        officerCol.setCellValueFactory(new PropertyValueFactory<>("officerName"));
        officerCol.setPrefWidth(120);
        // officerCol.setStyle("-fx-background-radius: 5; -fx-border-radius: 5;
        // -fx-border-color: #ccc; -fx-padding: 8px;");

        TableColumn<Duty, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateCol.setPrefWidth(100);
        // dateCol.setStyle("-fx-background-radius: 5; -fx-border-radius: 5;
        // -fx-border-color: #ccc; -fx-padding: 8px;");

        TableColumn<Duty, String> timeCol = new TableColumn<>("Time");
        timeCol.setCellValueFactory(new PropertyValueFactory<>("time"));
        timeCol.setPrefWidth(80);
        // timeCol.setStyle("-fx-background-radius: 5; -fx-border-radius: 5;
        // -fx-border-color: #ccc; -fx-padding: 8px;");

        TableColumn<Duty, String> dutyTypeCol = new TableColumn<>("Duty Type");
        dutyTypeCol.setCellValueFactory(new PropertyValueFactory<>("dutyType"));
        dutyTypeCol.setPrefWidth(130);
        // dutyTypeCol.setStyle("-fx-background-radius: 5; -fx-border-radius: 5;
        // -fx-border-color: #ccc; -fx-padding: 8px;");

        TableColumn<Duty, String> shiftCol = new TableColumn<>("Shift");
        shiftCol.setCellValueFactory(new PropertyValueFactory<>("shift"));
        shiftCol.setPrefWidth(80);
        // shiftCol.setStyle("-fx-background-radius: 5; -fx-border-radius: 5;
        // -fx-border-color: #ccc; -fx-padding: 8px;");

        dutyTable.getColumns().addAll(officerCol, dateCol, timeCol, dutyTypeCol, shiftCol);
        dutyTable.setItems(filteredDutyData);

        ScrollPane tableScrollPane = new ScrollPane(dutyTable);
        tableScrollPane.setFitToWidth(true);
        tableScrollPane.setPrefHeight(400);
        tableScrollPane.setStyle("-fx-background: transparent; -fx-border-color: transparent;");

        VBox dutyTableSection = new VBox(15, searchDutyField, tableScrollPane);
        dutyTableSection.setPadding(new Insets(20));
        dutyTableSection.setAlignment(Pos.TOP_CENTER);
        dutyTableSection.setMaxWidth(800);

        HBox mainContent = new HBox(30, form, dutyTableSection);
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setPadding(new Insets(30));
        mainContent.setStyle("-fx-background-color: #f4f9ff;");

        BorderPane root = new BorderPane();
        root.setTop(topbarLayout);
        root.setCenter(mainContent);
        root.setStyle("-fx-background-color: #f4f9ff;");

        // fetchAndDisplayDuties();

        return new Scene(root, 1550, 800);
    }

    private void fetchAndDisplayDuties() {
        dutyData.clear();
        new Thread(() -> {
            try {
                ApiFuture<QuerySnapshot> future = FirebaseInitializer.db
                        .collection("Duty")
                        .orderBy("timestamp", Query.Direction.DESCENDING)
                        .get();

                List<QueryDocumentSnapshot> dutyDocuments = future.get().getDocuments();

                Platform.runLater(() -> {
                    if (dutyDocuments.isEmpty()) {
                        System.out.println("No duties found in Firestore.");
                        dutyTable.setPlaceholder(new Label("No duty records found."));
                    } else {
                        dutyTable.setPlaceholder(null);
                        for (QueryDocumentSnapshot doc : dutyDocuments) {
                            String officerName = doc.getString("officerName");
                            String date = doc.getString("date");
                            String time = doc.getString("time");
                            String dutyType = doc.getString("dutyType");
                            String shift = doc.getString("shift");

                            Boolean highPriority = doc.getBoolean("highPriority");
                            if (highPriority == null) {
                                highPriority = false;
                            }
                            dutyData.add(new Duty(officerName, date, time, dutyType, shift));
                        }
                        System.out.println("Duties fetched and displayed in TableView.");
                    }
                    filteredDutyData.setAll(dutyData);
                });

            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Error fetching duties: " + e.getMessage());
                e.printStackTrace();
                Platform.runLater(() -> {
                    showAlert("Error fetching duties: " + e.getMessage());
                    dutyTable.setPlaceholder(new Label("Error loading duties: " + e.getMessage()));
                });
            }
        }).start();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Alert");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void showToast(Stage ownerStage, String message) {
        Popup popup = new Popup();

        Label label = new Label(message);
        label.setStyle(
                "-fx-background-color: #2b4f81; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-font-weight: bold; -fx-background-radius: 10;");
        label.setOpacity(0);

        popup.getContent().add(label);
        popup.setAutoFix(true);
        popup.setAutoHide(true);
        popup.show(ownerStage);

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.5), label);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.setOnFinished(event -> {
            PauseTransition pause = new PauseTransition(Duration.seconds(2));
            pause.setOnFinished(e -> {
                FadeTransition fadeOut = new FadeTransition(Duration.seconds(0.5), label);
                fadeOut.setFromValue(1);
                fadeOut.setToValue(0);
                fadeOut.setOnFinished(ev -> popup.hide());
                fadeOut.play();
            });
            pause.play();
        });
        fadeIn.play();
    }
}