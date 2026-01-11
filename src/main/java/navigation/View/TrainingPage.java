
package navigation.View;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.FieldValue;
import com.google.cloud.firestore.Query; // For orderBy
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;

import javafx.application.Platform;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.util.Duration;
import navigation.Controller.FirebaseInitializer;
import navigation.Model.Training;

// public class TrainingPage {
//     private TableView<Training> table = new TableView<>();
//     private ObservableList<Training> trainingData = FXCollections.observableArrayList();
//     private ObservableList<Training> filteredData = FXCollections.observableArrayList();

//     @SuppressWarnings("unchecked")
//     public Scene getScene() {
//         Label appName = new Label("YoddhaConnect");
//         appName.setFont(Font.font("Arial", 24));
//         appName.setTextFill(Color.BLACK);

//         Label slogan = new Label("Discipline. Duty. Dignity.");
//         slogan.setFont(Font.font("Arial", 20));
//         slogan.setTextFill(Color.web("#2b4f81"));
//         // slogan.setAlignment(Pos.CENTER);
//         slogan.setTextFill(Color.BLACK);

//         VBox topbar = new VBox(appName, slogan);
//         topbar.setAlignment(Pos.CENTER);
//         topbar.setPadding(new Insets(40));
//         topbar.setStyle("-fx-background-color: #2b4f81; -fx-border-color: #1d3557; -fx-border-width: 0 0 3px 0;");
//         topbar.setMaxHeight(40);

//         Label title = new Label("🎓 Assign Training");
//         title.setFont(Font.font("Arial", 22));
//         title.setTextFill(Color.web("#2b4f81"));

//         TextField officerName = new TextField();
//         officerName.setPromptText("Officer Name");
//         officerName.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
//         officerName.setMaxWidth(300);

//         TextField trainingTopic = new TextField();
//         trainingTopic.setPromptText("Training Topic");
//         trainingTopic.setMaxWidth(300);

//         DatePicker trainingDate = new DatePicker();
//         trainingDate.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
//         trainingDate.setMaxWidth(300);

//         TextField trainerName = new TextField();
//         trainerName.setPromptText("Trainer Name");
//         trainerName.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
//         trainerName.setMaxWidth(300);

//         TextField locationField = new TextField();
//         locationField.setPromptText("Location");
//         locationField.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
//         locationField.setMaxWidth(300);
//         ;
//         TextField searchField = new TextField();
//         searchField.setPromptText("Search Officer or Topic...");
//         searchField.setMaxWidth(300);

//         searchField.textProperty().addListener((obs, oldVal, newVal) -> {
//             filteredData.setAll(
//                     trainingData.filtered(t -> t.getOfficerName().toLowerCase().contains(newVal.toLowerCase())
//                             || t.getTrainingTopic().toLowerCase().contains(newVal.toLowerCase())));
//         });

//         Button assignBtn = new Button("Assign Training");

//         Button backBtn = new Button("⬅ Back");

//         backBtn.setOnAction(e -> {
//             AdminDashboard dashboard = new AdminDashboard();
//             AdminFront.primaryStage.setScene(dashboard.getScene());
//         });

//         VBox form = new VBox(15, title, officerName, trainingTopic, trainingDate, trainerName, locationField, assignBtn,
//                 backBtn);

//         form.setPadding(new Insets(30));
//         form.setStyle(
//                 "-fx-background-color: #ffffff;" +
//                         "-fx-background-radius: 15;" +
//                         "-fx-border-color: #e0e0e0; -fx-border-width: 1;" +
//                         "-fx-border-radius: 15;" +
//                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");
//         form.setMaxWidth(550);
//         form.setAlignment(Pos.TOP_CENTER);

//         // jo data enter krnar to table madhe disnar
//         TableColumn<Training, String> officerCol = new TableColumn<>("Officer Name");
//         officerCol.setCellValueFactory(new PropertyValueFactory<>("officerName"));
//         officerCol.setPrefWidth(120);

//         TableColumn<Training, String> topicCol = new TableColumn<>("Training Topic");
//         topicCol.setCellValueFactory(new PropertyValueFactory<>("trainingTopic"));
//         topicCol.setPrefWidth(150);

//         TableColumn<Training, String> dateCol = new TableColumn<>("Date");
//         dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
//         dateCol.setPrefWidth(100);

//         TableColumn<Training, String> trainerCol = new TableColumn<>("Trainer");
//         trainerCol.setCellValueFactory(new PropertyValueFactory<>("trainerName"));
//         trainerCol.setPrefWidth(120);

//         TableColumn<Training, String> locationCol = new TableColumn<>("Location");
//         locationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
//         locationCol.setPrefWidth(100);

//         table.getColumns().addAll(officerCol, topicCol, dateCol, trainerCol, locationCol);
//         // table.setItems(trainingData);
//         // table.setVisible(false);
//         table.setItems(filteredData);

//         assignBtn.setOnAction(e -> {
//             String name = officerName.getText();
//             String topic = trainingTopic.getText();
//             String date = trainingDate.getValue() != null ? trainingDate.getValue().toString() : "";
//             String trainer = trainerName.getText();
//             String location = locationField.getText();

//             if (name.isEmpty() || topic.isEmpty() || date.isEmpty() || trainer.isEmpty() || location.isEmpty()) {
//                 showToast(AdminFront.primaryStage, "Please fill all fields.");
//                 return;
//             }

//             Map<String, Object> trainingDataMap = new HashMap<>();
//             trainingDataMap.put("officerName", name);
//             trainingDataMap.put("trainingTopic", topic);
//             trainingDataMap.put("date", date);
//             trainingDataMap.put("trainerName", trainer);
//             trainingDataMap.put("location", location);
//             trainingDataMap.put("timestamp", System.currentTimeMillis());
//             try {
//                 FirebaseInitializer.db.collection("training").add(trainingDataMap).get();
//                 showToast(AdminFront.primaryStage, "Training assigned successfully!");
//                 System.out.println("Training data added successfully to Firestore.");

//                 officerName.clear();
//                 trainingTopic.clear();
//                 trainingDate.setValue(null);
//                 trainerName.clear();
//                 locationField.clear();
//                 fetchAndDisplayTrainings();

//             } catch (InterruptedException | ExecutionException e1) {
//                 System.err.println("Error adding training data: " + e1.getMessage());
//                 e1.printStackTrace();
//             }

//         });
//         ScrollPane tableScrollPane = new ScrollPane(new VBox(10, searchField, table));
//         tableScrollPane.setFitToWidth(true);
//         tableScrollPane.setPrefHeight(300); // or any height you want
//         tableScrollPane.setStyle(
//                 "-fx-background: #ffffff; -fx-border-color: #ccc; -fx-border-radius: 10; -fx-background-radius: 10;");
//         // tableScrollPane.setStyle("-fx-background: transparent; -fx-border-color:
//         // transparent;");

//         HBox mainContent = new HBox(30, form, tableScrollPane);
//         mainContent.setAlignment(Pos.TOP_CENTER);
//         mainContent.setPadding(new Insets(30));
//         mainContent.setStyle("-fx-background-color: #eaedf1ff;"); // हलका निळा/राखाडी रंग

//         BorderPane root = new BorderPane();
//         root.setTop(topbar);
//         root.setCenter(mainContent);
//         return new Scene(root, 700, 800);
//     }

//     private void fetchAndDisplayTrainings() {
//         trainingData.clear();
//         table.setVisible(true);

//         new Thread(() -> {
//             try {

//                 ApiFuture<QuerySnapshot> future = FirebaseInitializer.db
//                         .collection("training")
//                         .orderBy("timestamp", Query.Direction.DESCENDING)
//                         .get();

//                 List<QueryDocumentSnapshot> trainingDocuments = future.get().getDocuments();

//                 System.out.println("number of documents fetched");
//                 Platform.runLater(() -> {
//                     if (trainingDocuments.isEmpty()) {
//                         System.out.println("No trainings found in Firestore.");

//                     } else {
//                         for (QueryDocumentSnapshot doc : trainingDocuments) {

//                             String officerName = doc.getString("officerName");
//                             String trainingTopic = doc.getString("trainingTopic");
//                             String date = doc.getString("date");
//                             String trainerName = doc.getString("trainerName");
//                             String location = doc.getString("location");

//                             System.out.println("  Adding training: Officer=" + officerName + ", Topic=" + trainingTopic
//                                     + ", Location=" + location);
//                             trainingData.add(new Training(officerName, trainingTopic, date, trainerName));
//                         }
//                         System.out.println("Trainings fetched and displayed in TableView.");
//                     }

//                     filteredData.setAll(trainingData);
//                 });

//             } catch (InterruptedException | ExecutionException e) {
//                 System.err.println("Error fetching trainings: " + e.getMessage());
//                 e.printStackTrace();
//                 Platform.runLater(() -> {

//                 });
//             }
//         }).start();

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

//         // Animation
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

// import com.example.Model.Training;
// import java.util.HashMap;
// import java.util.Map;
// import java.util.List;
// import java.util.concurrent.ExecutionException; 

// import com.example.Controller.FirebaseInitializer; 
// import com.google.api.core.ApiFuture;
// import com.google.cloud.firestore.FieldValue;
// import com.google.cloud.firestore.Query; // For orderBy
// import com.google.cloud.firestore.QueryDocumentSnapshot;
// import com.google.cloud.firestore.QuerySnapshot;

// import javafx.application.Platform; 

// import javafx.animation.FadeTransition;
// import javafx.animation.PauseTransition;
// import javafx.collections.FXCollections;
// import javafx.collections.ObservableList;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.DatePicker;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.control.TableColumn;
// import javafx.scene.control.TableView;
// import javafx.scene.control.TextField;
// import javafx.scene.control.cell.PropertyValueFactory;
// import javafx.scene.layout.BorderPane;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.Priority; // Import for HBox.setHgrow/VBox.setVgrow
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.stage.Popup;
// import javafx.stage.Stage;
// import javafx.util.Duration;

public class TrainingPage {
    private TableView<Training> table = new TableView<>();
    private ObservableList<Training> trainingData = FXCollections.observableArrayList();
    private ObservableList<Training> filteredData = FXCollections.observableArrayList();

    @SuppressWarnings("unchecked")
    public Scene getScene() {
        // --- Top Bar ---
        Label appName = new Label("YoddhaConnect");
        appName.setFont(Font.font("Arial", 24));
        appName.setTextFill(Color.WHITE); // Changed to white for better contrast on blue background

        Label slogan = new Label("Smart Policing.Stronger Communities");

        // =======add to shreya's code=====
        slogan.setStyle("-fx-text-fill: white; -fx-font-style: italic;");
        // slogan.setTextFill(Color.BLACK); // This was conflicting, removed for
        // consistent white

        VBox appTitleBox = new VBox(5, appName, slogan); // Added small spacing
        appTitleBox.setAlignment(Pos.CENTER_LEFT); // Align to left within its section
        appTitleBox.setPadding(new Insets(0, 0, 0, 20)); // Padding for text from left edge

        // --- Search Field for Top Right ---
        TextField searchField = new TextField();
        searchField.setPromptText("Search Officer or Topic...");
        searchField.setPrefWidth(280); // Adjusted preferred width for search bar
        searchField.setMaxWidth(350); // Added max width to prevent excessive stretching
        searchField.setStyle(
                "-fx-background-radius: 20; " +
                        "-fx-border-radius: 20; " +
                        "-fx-border-color: #ccc; " +
                        "-fx-padding: 8px 15px; " +
                        "-fx-font-size: 14px;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);" // Subtle shadow for search
        );
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredData.setAll(
                    trainingData.filtered(t -> t.getOfficerName().toLowerCase().contains(newVal.toLowerCase())
                            || t.getTrainingTopic().toLowerCase().contains(newVal.toLowerCase())));
        });

        HBox searchBarContainer = new HBox(searchField);
        searchBarContainer.setAlignment(Pos.CENTER_RIGHT); // Align search field to the right
        searchBarContainer.setPadding(new Insets(0, 20, 0, 0)); // Padding from right edge
        HBox.setHgrow(searchBarContainer, Priority.ALWAYS); // Allow it to push to the right
        BorderPane topHeader = new BorderPane();
        topHeader.setLeft(appTitleBox);
        topHeader.setRight(searchBarContainer);
        topHeader.setPadding(new Insets(10));
        topHeader.setStyle("-fx-background-color: #1e2b38;"); // Consistent dark blue background

        // --- Training Form ---
        Label title = new Label("🎓 Training");
        title.setFont(Font.font("Arial", 22));
        title.setTextFill(Color.web("#2b4f81")); // Dark blue for section title

        TextField officerName = new TextField();
        officerName.setPromptText("Officer Name");
        officerName
                .setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-border-color: #ccc; -fx-padding: 8px;");
        officerName.setMaxWidth(300);
        TextField trainingTopic = new TextField();
        trainingTopic.setPromptText("Training Topic");
        trainingTopic
                .setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-border-color: #ccc; -fx-padding: 8px;");
        trainingTopic.setMaxWidth(300);

        DatePicker trainingDate = new DatePicker();
        trainingDate.setPromptText("Date"); // Added prompt text
        trainingDate
                .setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-border-color: #ccc; -fx-padding: 8px;");
        trainingDate.setMaxWidth(300);

        TextField trainerName = new TextField();
        trainerName.setPromptText("Trainer Name");
        trainerName
                .setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-border-color: #ccc; -fx-padding: 8px;");
        trainerName.setMaxWidth(300);

        TextField locationField = new TextField();
        locationField.setPromptText("Location");
        locationField
                .setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-border-color: #ccc; -fx-padding: 8px;");
        locationField.setMaxWidth(300);

        Button assignBtn = new Button("Assign Training");

        assignBtn.setOnAction(e -> {

            String name = officerName.getText();

            String topic = trainingTopic.getText();

            String date = trainingDate.getValue() != null ? trainingDate.getValue().toString() : "";

            String trainer = trainerName.getText();

            String location = locationField.getText();

            if (name.isEmpty() || topic.isEmpty() || date.isEmpty() || trainer.isEmpty() || location.isEmpty()) {
                showToast(AdminFront.primaryStage, "Please fill all fields.");
                return;

            }

            Map<String, Object> trainingDataMap = new HashMap<>();

            trainingDataMap.put("officerName", name);

            trainingDataMap.put("trainingTopic", topic);

            trainingDataMap.put("date", date);

            trainingDataMap.put("trainerName", trainer);

            trainingDataMap.put("location", location);

            // =======add to shreya's code=====
            trainingDataMap.put("timestamp", System.currentTimeMillis());// chk timestamp

            try {

                FirebaseInitializer.db.collection("Training").add(trainingDataMap).get();

                showToast(AdminFront.primaryStage, "Training assigned successfully!");

                System.out.println("Training data added successfully to Firestore.");

                // Data for the unified 'notifications' collection (for user's view)
                Map<String, Object> TrainingNotification = new HashMap<>();
                TrainingNotification.put("type", "Training"); // Consistent type for Notification model
                TrainingNotification.put("title", "New Training Assigned: " + topic); // Title for the notification card
                TrainingNotification.put("message", "You have been assigned to training on '" + topic + "' on " + date
                        + " with Trainer: " + trainer + " at " + location + "."); // Detailed message

                // =======add to shreya's code=====
                TrainingNotification.put("timestamp", FieldValue.serverTimestamp()); // Use System.currentTimeMillis()
                                                                                     // for consistency
                TrainingNotification.put("isRead", false); // Default to unread for new notifications
                TrainingNotification.put("targetOfficer", name); // Target the specific officer

                // notification
                // FirebaseInitializer.db.collection("TrainingNotification").add(TrainingNotification).get();
                FirebaseInitializer.db.collection("notifications").add(TrainingNotification).get();
                // showToast(AdminFront.primaryStage, " notification forTraining assigned
                // successfully!");

                System.out.println("Notification Training data added successfully to Firestore.");

                officerName.clear();

                trainingTopic.clear();

                trainingDate.setValue(null);

                trainerName.clear();

                locationField.clear();

                fetchAndDisplayTrainings();

            } catch (InterruptedException | ExecutionException e1) {

                System.err.println("Error adding training data: " + e1.getMessage());

                e1.printStackTrace();

            }

        });
        assignBtn.setStyle(
                "-fx-background-color: #1e2b38; " + // Primary action blue
                        "-fx-text-fill: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-background-radius:5;" +
                        "-fx-padding: 10px 20px;");
        assignBtn.setPrefWidth(180); // Fixed width for consistency

        Button backBtn = new Button("⬅ Back");
        backBtn.setOnAction(e -> {
            AdminDashboard dashboard = new AdminDashboard();
            AdminFront.primaryStage.setScene(dashboard.getScene());
        });
        backBtn.setStyle(
                "-fx-background-color: #6c757d; " + // Neutral grey for back button
                        "-fx-text-fill: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-background-radius: 5; " +
                        "-fx-padding: 10px 20px;");
        backBtn.setPrefWidth(180); // Fixed width for consistency

        HBox buttonBox = new HBox(15, assignBtn, backBtn); // Spacing between buttons
        buttonBox.setAlignment(Pos.CENTER);
        VBox form = new VBox(15, title, officerName, trainingTopic, trainingDate, trainerName, locationField,
                buttonBox);
        form.setPadding(new Insets(30));
        form.setStyle(
                "-fx-background-color: #ffffff;" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-color: #e0e0e0; -fx-border-width: 1;" +
                        "-fx-border-radius: 15;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");
        form.setPrefWidth(450); // Set preferred width for the form
        form.setMaxWidth(450); // Set max width to prevent stretching
        form.setAlignment(Pos.TOP_CENTER);

        // --- Table View ---
        TableColumn<Training, String> officerCol = new TableColumn<>("Officer Name");
        officerCol.setCellValueFactory(new PropertyValueFactory<>("officerName"));
        officerCol.setPrefWidth(140); // Adjusted for better fit

        TableColumn<Training, String> topicCol = new TableColumn<>("Training Topic");
        topicCol.setCellValueFactory(new PropertyValueFactory<>("trainingTopic"));
        topicCol.setPrefWidth(180); // Adjusted for better fit

        TableColumn<Training, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateCol.setPrefWidth(100);

        TableColumn<Training, String> trainerCol = new TableColumn<>("Trainer");
        trainerCol.setCellValueFactory(new PropertyValueFactory<>("trainerName"));
        trainerCol.setPrefWidth(140);

        TableColumn<Training, String> locationCol = new TableColumn<>("Location");
        locationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        locationCol.setPrefWidth(120);

        table.getColumns().addAll(officerCol, topicCol, dateCol, trainerCol, locationCol);
        table.setItems(filteredData);
        table.setPrefHeight(400); // Set a preferred height for the table itself
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); // Automatically size columns
        table.setPlaceholder(new Label("No training records found.")); // Message for empty table
        table.setStyle(
                "-fx-background-color: white; " +
                        "-fx-background-radius: 15; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        VBox tableContent = new VBox(10, searchField, table); // Place search field directly above the table
        tableContent.setPadding(new Insets(20)); // Padding around the table and its search
        tableContent.setStyle(
                "-fx-background-color: #ffffff; " + // Table background as a card
                        "-fx-background-radius: 15; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");
        VBox.setVgrow(table, Priority.ALWAYS); // Allow table to grow vertically within its VBox

        // --- Main Content Layout ---
        HBox mainContent = new HBox(30, form, tableContent); // Spacing between form and table card
        mainContent.setAlignment(Pos.TOP_CENTER); // Align form and table to top, center horizontally
        mainContent.setPadding(new Insets(30)); // Padding for the whole content area
        mainContent.setStyle("-fx-background-color: #f4f9ff;"); // Light background for the overall page
        HBox.setHgrow(tableContent, Priority.ALWAYS); // Allow the table container to grow horizontally

        // --- Root Layout ---
        BorderPane root = new BorderPane();
        root.setTop(topHeader); // Set the combined header
        root.setCenter(mainContent);
        // root.setStyle("-fx-background-color: #f4f9ff;"); // Main content already sets
        // background

        // Initial fetch of data
        fetchAndDisplayTrainings();

        return new Scene(root, 1100, 750); // Adjusted overall scene size
    }

    private void fetchAndDisplayTrainings() {
        trainingData.clear();
        // table.setVisible(true); // No longer needed here as table is always part of
        // scene

        new Thread(() -> {
            try {
                ApiFuture<QuerySnapshot> future = FirebaseInitializer.db
                        .collection("Training")
                        .orderBy("timestamp", Query.Direction.DESCENDING)
                        .get();

                List<QueryDocumentSnapshot> trainingDocuments = future.get().getDocuments();

                System.out.println("number of documents fetched" + trainingDocuments.size());
                Platform.runLater(() -> {
                    if (trainingDocuments.isEmpty()) {
                        System.out.println("No trainings found in Firestore.");
                    } else {
                        for (QueryDocumentSnapshot doc : trainingDocuments) {
                            String officerName = doc.getString("officerName");
                            String trainingTopic = doc.getString("trainingTopic");
                            String date = doc.getString("date");
                            String trainerName = doc.getString("trainerName");
                            String location = doc.getString("location");

                            System.out.println(" Adding training: Officer=" + officerName + ", Topic=" + trainingTopic
                                    + ", Location=" + location);
                            trainingData.add(new Training(officerName, trainingTopic, date, trainerName, location));
                        }
                        System.out.println("Trainings fetched and displayed in TableView.");
                    }

                    filteredData.setAll(trainingData); // Update filteredData after fetching
                });

            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Error fetching trainings: " + e.getMessage());
                e.printStackTrace();
                Platform.runLater(() -> {
                    showToast(AdminFront.primaryStage, "Error fetching trainings: " + e.getMessage());
                });
            }
        }).start();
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

        popup.setOnShowing(e -> {
            double x = ownerStage.getX() + (ownerStage.getWidth() / 2) - (label.getWidth() / 2);
            double y = ownerStage.getY() + ownerStage.getHeight() - label.getHeight() - 20;
            popup.setX(x);
            popup.setY(y);
        });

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