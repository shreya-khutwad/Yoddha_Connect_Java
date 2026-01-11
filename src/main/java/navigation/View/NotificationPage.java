
package navigation.View;

import navigation.Controller.FirebaseInitializer;
import navigation.Model.Notification;

import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutionException;

// public class NotificationPage {

//     // Officer's name is needed to filter notifications
//     private String currentOfficerName;
//     private VBox notificationCardContainer;
//     private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

//     // Constructor to receive the name of the logged-in officer
//     public NotificationPage(String officerName) {
//         this.currentOfficerName = officerName;
//     }

//     public VBox createNotificationPage(Runnable backAction) {
//         // --- Top bar UI components ---
//         Label appName = new Label("YoddhaConnect");
//         appName.setFont(Font.font("Arial", FontWeight.BOLD, 24));
//         appName.setTextFill(Color.WHITE);

//         // Label slogan = new Label("Notifications for " + currentOfficerName);
//         // slogan.setFont(Font.font("Arial", 18));
//         // slogan.setTextFill(Color.WHITE);

//         VBox titleAndSloganBox = new VBox(5, appName);
//         titleAndSloganBox.setAlignment(Pos.CENTER);

//         Button backBtn = new Button("⬅ Back");
//         backBtn.setStyle(
//                 "-fx-background-color: transparent;" +
//                         "-fx-text-fill: white;" +
//                         "-fx-font-size: 14px;" +
//                         "-fx-font-weight: bold;" +
//                         "-fx-cursor: hand;");
//         backBtn.setOnAction(e -> backAction.run());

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

//         VBox topbarLayout = new VBox(topContent);
//         topbarLayout.setAlignment(Pos.CENTER);
//         topbarLayout.setPadding(new Insets(0));
//         topbarLayout.setStyle(
//                 "-fx-background-color: #2b4f81;" +
//                         "-fx-border-color: #1d3557; -fx-border-width: 0 0 3px 0; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");

//         // --- Notification card container using VBox within a ScrollPane ---
//         notificationCardContainer = new VBox(15);
//         notificationCardContainer.setAlignment(Pos.TOP_CENTER);
//         notificationCardContainer.setPadding(new Insets(20));
//         notificationCardContainer.setStyle("-fx-background-color: #f4f9ff;");

//         ScrollPane scrollPane = new ScrollPane(notificationCardContainer);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background: transparent; -fx-border-color: transparent;");

//         // --- Main Layout ---
//         BorderPane root = new BorderPane();
//         root.setTop(topbarLayout);
//         root.setCenter(scrollPane);
//         root.setStyle("-fx-background-color: #f4f9ff;");

//         // Fetch notifications when the page is created
//         fetchAndDisplayNotifications();

//         return new VBox(root);
//     }

//     private void fetchAndDisplayNotifications() {
//         notificationCardContainer.getChildren().clear();
//         Label loadingLabel = new Label("Loading notifications...");
//         loadingLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
//         notificationCardContainer.getChildren().add(loadingLabel);

//         // Fetch notifications from Firestore on a background thread
//         new Thread(() -> {
//             try {
//                 // Filter notifications for the current officer and sort by timestamp
//                 Query query = FirebaseInitializer.db
//                         .collection("notifications")
//                         // whereEqualTo("targetOfficer", currentOfficerName)
//                         .orderBy("timestamp", Query.Direction.DESCENDING);

//                 QuerySnapshot querySnapshot = query.get().get();
//                 List<QueryDocumentSnapshot> notificationDocuments = querySnapshot.getDocuments();

//                 Platform.runLater(() -> {
//                     notificationCardContainer.getChildren().clear(); // Clear loading label
//                     if (notificationDocuments.isEmpty()) {
//                         Label noNotificationsLabel = new Label("No new notifications for you.");
//                         noNotificationsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
//                         notificationCardContainer.getChildren().add(noNotificationsLabel);
//                     } else {
//                         for (QueryDocumentSnapshot doc : notificationDocuments) {
//                             String title = doc.getString("title");
//                             String message = doc.getString("message");
//                             Date timestamp = doc.getTimestamp("timestamp") != null
//                                     ? doc.getTimestamp("timestamp").toDate()
//                                     : new Date();

//                             // Create a notification card VBox
//                             VBox notificationCard = createNotificationCard(title, message, timestamp);
//                             notificationCardContainer.getChildren().add(notificationCard);
//                         }
//                     }
//                 });
//             } catch (InterruptedException | ExecutionException e) {
//                 System.err.println("Error fetching notifications: " + e.getMessage());
//                 Platform.runLater(() -> {
//                     notificationCardContainer.getChildren().clear();
//                     Label errorLabel = new Label("Error loading notifications: " + e.getMessage());
//                     errorLabel.setStyle("-fx-text-fill:black");
//                     errorLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
//                     errorLabel.setTextFill(Color.RED);
//                     notificationCardContainer.getChildren().add(errorLabel);
//                 });
//             }
//         }).start();
//     }

//     private VBox createNotificationCard(String title, String message, Date timestamp) {
//         VBox card = new VBox(10);
//         card.setPadding(new Insets(15));
//         card.setMaxWidth(600);
//         card.setStyle(
//                 "-fx-background-color: #ffffff;" +
//                         "-fx-background-radius: 10;" +
//                         "-fx-border-color: #e0e0e0; -fx-border-width: 1;" +
//                         "-fx-border-radius: 10;" +
//                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");

//         Label titleLabel = new Label(title);
//         titleLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 16));
//         titleLabel.setTextFill(Color.web("#001f4d"));

//         Text messageText = new Text(message);
//         messageText.setWrappingWidth(570);
//         messageText.setFont(Font.font("Arial", 14));
//         messageText.setFill(Color.web("#333333"));

//         Label timestampLabel = new Label("Timestamp: " + dateFormat.format(timestamp));
//         timestampLabel.setFont(Font.font("Arial", 12));
//         timestampLabel.setTextFill(Color.web("#666666"));

//         card.getChildren().addAll(titleLabel, messageText, timestampLabel);
//         return card;
//     }
// }

// // package com.example.View;

// // //package navigation.View;

// // import javafx.geometry.Insets;
// // import javafx.geometry.Pos;
// // import javafx.scene.Scene;
// // import javafx.scene.control.Button;
// // import javafx.scene.control.ScrollPane;
// // import javafx.scene.layout.*;
// // import javafx.scene.paint.Color;
// // import javafx.scene.text.Text;
// // import javafx.stage.Stage;

// // import com.google.cloud.firestore.QueryDocumentSnapshot;
// // //import navigation.Controller.FirebaseInitializer;

// // import java.util.List;
// // import java.util.stream.Collectors;

// // public class NotificationPage {

// //     Stage notificationStage;
// //     Scene notificatioScene;
// //     // notificationStage.setFullScreen(true);

// //     // public VBox createScene(Runnable backtohome) {
// //     //     Button btn = new Button("🔙");
// //     //     btn.setStyle("-fx-font-size: 14px; -fx-background-color: #003366; -fx-text-fill: white;");
// //     //     btn.setOnAction(e -> backtohome.run());

// //     //     Text headerText = new Text("Police Notifications");
// //     //     headerText.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-fill: white;");
// //     //     HBox header = new HBox(20, btn, headerText);
// //     //     header.setAlignment(Pos.CENTER_LEFT);
// //     //     header.setPadding(new Insets(15));
// //     //     header.setStyle("-fx-background-color: #003366;");

// //     //     // Notification container
// //     //     VBox notificationList = new VBox(15);
// //     //     notificationList.setPadding(new Insets(15));
// //     //     notificationList.setPrefWidth(1080);
// //     //     notificationList.setPrefHeight(1190);

// //     //     for (int i = 1; i <= 10; i++) {
// //     //         notificationList.getChildren().add(createNotificationCard(
// //     //                 "Alert " + i,
// //     //                 "Suspicious activity reported near Zone " + i,
// //     //                 "10:" + (10 + i) + " AM"));
// //     //     }

// //     //     ScrollPane scrollPane = new ScrollPane(notificationList);
// //     //     scrollPane.setFitToWidth(true);
// //     //     scrollPane.setStyle("-fx-background: #f0f8ff;");

// //     //     VBox vb = new VBox(header, scrollPane);
// //     //     VBox.setVgrow(scrollPane, Priority.ALWAYS);
// //     //     vb.setMaxHeight(1080);
// //     //     vb.setMaxWidth(1190);
// //     //     return vb;
// //     // }

// //     //updated code
// // public VBox createScene(Runnable backtohome, String officerName) {
// //     Button btn = new Button("🔙");
// //     btn.setStyle("-fx-font-size: 14px; -fx-background-color: #003366; -fx-text-fill: white;");
// //     btn.setOnAction(e -> backtohome.run());

// //     Text headerText = new Text("Police Notifications");
// //     headerText.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-fill: white;");
// //     HBox header = new HBox(20, btn, headerText);
// //     header.setAlignment(Pos.CENTER_LEFT);
// //     header.setPadding(new Insets(15));
// //     header.setStyle("-fx-background-color: #003366;");

// //     VBox notificationList = new VBox(15);
// //     notificationList.setPadding(new Insets(15));
// //     // notificationList.setPrefWidth(1080);
// //     // notificationList.setPrefHeight(1190);

// //     try {
// //         FirebaseInitializer initializer = new FirebaseInitializer();
// //         List<QueryDocumentSnapshot> allDuties = initializer.db.collection("duty").get().get().getDocuments();

// //         List<QueryDocumentSnapshot> officerDuties = allDuties.stream()
// //             .filter(doc -> officerName.equalsIgnoreCase((String) doc.get("name")))
// //             .collect(Collectors.toList());

// //         if (officerDuties.isEmpty()) {
// //             notificationList.getChildren().add(createNotificationCard(
// //                 "No Duties", "You have no assigned duties.", ""));
// //         } else {
// //             for (QueryDocumentSnapshot doc : officerDuties) {
// //                 String type = (String) doc.get("dutyType");
// //                 String date = (String) doc.get("date");
// //                 String time = (String) doc.get("time");
// //                 String shift = (String) doc.get("shift");

// //                 notificationList.getChildren().add(createNotificationCard(
// //                         "Duty Assigned: " + type,
// //                         "📅 " + date + " ⏰ " + time + " 🕒 " + shift,
// //                         time
// //                 ));
// //             }
// //         }

// //     } catch (Exception e) {
// //         e.printStackTrace();
// //         notificationList.getChildren().add(createNotificationCard("Error", "Failed to load notifications.", ""));
// //     }

// //     ScrollPane scrollPane = new ScrollPane(notificationList);
// //     scrollPane.setFitToWidth(true);
// //     scrollPane.setStyle("-fx-background: #f0f8ff;");

// //     VBox vb = new VBox(header, scrollPane);
// //     VBox.setVgrow(scrollPane, Priority.ALWAYS);
// //     vb.setMaxHeight(1080);
// //     vb.setMaxWidth(1190);
// //     return vb;
// // }

// //     // Notification card UI
// //     private HBox createNotificationCard(String title, String message, String time) {
// //         VBox content = new VBox(5);
// //         Text titleText = new Text(title);
// //         titleText.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
// //         Text messageText = new Text(message);
// //         Text timeText = new Text(time);
// //         timeText.setStyle("-fx-font-size: 12px; -fx-fill: #666;");

// //         content.getChildren().addAll(titleText, messageText, timeText);

// //         HBox card = new HBox(content);
// //         card.setPadding(new Insets(10));
// //         card.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), Insets.EMPTY)));
// //         card.setBorder(new Border(
// //                 new BorderStroke(Color.LIGHTGRAY, BorderStrokeStyle.SOLID, new CornerRadii(10), BorderWidths.DEFAULT)));
// //         card.setPrefWidth(450);
// //         return card;
// //     }

// //     public void setStage(Stage primaryStage) {
// //         this.notificationStage = primaryStage;
// //     }

// //     public void setScene(Scene notificationScene) {
// //         this.notificatioScene = notificationScene;
// //     }
// // }
// package com.example.View;

// import com.example.Controller.FirebaseInitializer;
// import com.example.Model.Notification;
// import com.google.cloud.firestore.Query;
// import com.google.cloud.firestore.QueryDocumentSnapshot;
// import javafx.application.Platform;
// import javafx.collections.FXCollections;
// import javafx.collections.ObservableList;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Alert;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.TableColumn;
// import javafx.scene.control.TableView;
// import javafx.scene.control.cell.PropertyValueFactory;
// import javafx.scene.layout.BorderPane;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.Priority;
// import javafx.scene.layout.Region;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.Stage;

// import java.text.SimpleDateFormat;
// import java.util.Date;
// import java.util.List;
// import java.util.concurrent.ExecutionException;

// public class NotificationPage {

//     private TableView<Notification> notificationTable = new TableView<>();
//     private ObservableList<Notification> notificationData = FXCollections.observableArrayList();
//     private String currentOfficerName; // To filter notifications

//     public NotificationPage(String officerName) {
//         this.currentOfficerName = officerName;
//     }

//     public Scene getScene() {
//         // --- Topbar UI components (similar to DutyPage for consistency) ---
//         Label appName = new Label("YoddhaConnect");
//         appName.setFont(Font.font("Arial", FontWeight.BOLD, 24));
//         appName.setTextFill(Color.WHITE);

//         Label slogan = new Label("Notifications for " + currentOfficerName);
//         slogan.setFont(Font.font("Arial", 18));
//         slogan.setTextFill(Color.WHITE);

//         VBox titleAndSloganBox = new VBox(5, appName, slogan);
//         titleAndSloganBox.setAlignment(Pos.CENTER);

//         Button backBtn = new Button("⬅ Back");
//         backBtn.setStyle(
//             "-fx-background-color: transparent;" +
//             "-fx-text-fill: white;" +
//             "-fx-font-size: 14px;" +
//             "-fx-font-weight: bold;" +
//             "-fx-cursor: hand;"
//         );
//         backBtn.setOnMouseEntered(e -> backBtn.setStyle(
//             "-fx-background-color: rgba(255, 255, 255, 0.2);" +
//             "-fx-text-fill: white;" +
//             "-fx-font-size: 14px;" +
//             "-fx-font-weight: bold;" +
//             "-fx-background-radius: 5;" +
//             "-fx-cursor: hand;"
//         ));
//         backBtn.setOnMouseExited(e -> backBtn.setStyle(
//             "-fx-background-color: transparent;" +
//             "-fx-text-fill: white;" +
//             "-fx-font-size: 14px;" +
//             "-fx-font-weight: bold;" +
//             "-fx-cursor: hand;"
//         ));
//         backBtn.setOnAction(e -> {

//             UserDashboard dashboard = new UserDashboard(currentOfficerName); 
//             Stage currentStage = (Stage) backBtn.getScene().getWindow();
//             currentStage.setScene(dashboard.getScene());
//         });

//         HBox topContent = new HBox(20);
//         topContent.setAlignment(Pos.CENTER_LEFT);
//         topContent.setPadding(new Insets(20,10,20,10));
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
//             "-fx-background-color: #2b4f81;" +
//             "-fx-border-color: #1d3557; -fx-border-width: 0 0 3px 0; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);"
//         );

//         // --- TableView for Notifications ---
//         TableColumn<Notification, String> typeCol = new TableColumn<>("Type");
//         typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
//         typeCol.setPrefWidth(100);

//         TableColumn<Notification, String> titleCol = new TableColumn<>("Title");
//         titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
//         titleCol.setPrefWidth(200);

//         TableColumn<Notification, String> messageCol = new TableColumn<>("Message");
//         messageCol.setCellValueFactory(new PropertyValueFactory<>("message"));
//         messageCol.setPrefWidth(400);

//         TableColumn<Notification, Date> timestampCol = new TableColumn<>("Timestamp");
//         timestampCol.setCellValueFactory(new PropertyValueFactory<>("timestamp"));
//         timestampCol.setPrefWidth(180);
//         timestampCol.setCellFactory(column -> {
//             return new javafx.scene.control.TableCell<Notification, Date>() {
//                 private SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

//                 @Override
//                 protected void updateItem(Date item, boolean empty) {
//                     super.updateItem(item, empty);
//                     if (empty || item == null) {
//                         setText(null);
//                     } else {
//                         setText(format.format(item));
//                     }
//                 }
//             };
//         });

//         TableColumn<Notification, Boolean> isReadCol = new TableColumn<>("Read");
//         isReadCol.setCellValueFactory(new PropertyValueFactory<>("isRead"));
//         isReadCol.setPrefWidth(80);

//         notificationTable.getColumns().addAll(typeCol, titleCol, messageCol, timestampCol, isReadCol);
//         notificationTable.setItems(notificationData);
//         notificationTable.setPlaceholder(new Label("No new notifications."));

//         VBox mainContent = new VBox(20, notificationTable);
//         mainContent.setPadding(new Insets(20));
//         mainContent.setAlignment(Pos.TOP_CENTER);
//         mainContent.setStyle("-fx-background-color: #f4f9ff;");

//         BorderPane root = new BorderPane();
//         root.setTop(topbarLayout);
//         root.setCenter(mainContent);
//         root.setStyle("-fx-background-color: #f4f9ff;");

//         fetchAndDisplayNotifications();

//         return new Scene(root, 1000, 700);
//     }

//     private void fetchAndDisplayNotifications() {
//         notificationData.clear();
//         new Thread(() -> {
//             try {

//                 List<QueryDocumentSnapshot> notificationDocuments = FirebaseInitializer.db
//                         .collection("notifications")
//                         .whereEqualTo("targetOfficer", currentOfficerName)
//                         //.orderBy("timestamp", Query.Direction.DESCENDING)
//                         .get()
//                         .get()
//                         .getDocuments();

//                 Platform.runLater(() -> {
//                     if (notificationDocuments.isEmpty()) {
//                         System.out.println("No notifications found for " + currentOfficerName);
//                         notificationTable.setPlaceholder(new Label("No new notifications for you."));
//                     } else {
//                         notificationTable.setPlaceholder(null);
//                         for (QueryDocumentSnapshot doc : notificationDocuments) {
//                             Notification notification = doc.toObject(Notification.class);
//                             notificationData.add(notification);
//                         }
//                         System.out.println("Notifications fetched and displayed for " + currentOfficerName);
//                     }
//                 });

//             } catch (InterruptedException | ExecutionException e) {
//                 System.err.println("Error fetching notifications: " + e.getMessage());
//                 e.printStackTrace();
//                 Platform.runLater(() -> {
//                     showAlert("Error fetching notifications: " + e.getMessage());
//                     notificationTable.setPlaceholder(new Label("Error loading notifications: " + e.getMessage()));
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
// }

// package com.example.View;

// import com.example.Controller.FirebaseInitializer;
// import com.example.Model.Notification; // Assuming you have a Notification model
// import com.google.cloud.firestore.Query;
// import com.google.cloud.firestore.QueryDocumentSnapshot;
// import javafx.application.Platform;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Alert;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// import java.text.SimpleDateFormat;
// import java.util.Date;
// import java.util.List;
// import java.util.concurrent.ExecutionException;
// import java.util.stream.Collectors;

public class NotificationPage {

    private String currentOfficerName; // To filter notifications
    private VBox notificationListContainer; // Container for the notification cards

    public NotificationPage(String officerName) {
        this.currentOfficerName = officerName;
    }

    public VBox createNotificationPage(Runnable thread) {
        // --- Topbar UI components ---
        Label appName = new Label("YoddhaConnect");
        appName.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        appName.setTextFill(Color.WHITE);

        // Label slogan = new Label("Notifications for " + currentOfficerName);
        // slogan.setFont(Font.font("Arial", 18));
        // slogan.setTextFill(Color.WHITE);

        VBox titleAndSloganBox = new VBox(5, appName);
        titleAndSloganBox.setAlignment(Pos.CENTER);

        Button backButton = new Button("← Back");
        // backButton.setAlignment(Pos.TOP_LEFT); // Alignment should be set on the
        // parent container if in HBox/VBox
        backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        backButton.setStyle(
                "-fx-background-color: transparent;" + // Make background transparent
                        "-fx-border-color: #1a3e72" + // Optional: Add a subtle white border for visibility
                        "-fx-border-width: 1px;" + // Border width
                        "-fx-border-radius: 6;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 4 10 4 10;" +
                        "-fx-text-fill: white;" + // Crucial: Make text white for visibility on dark backgrounds
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);" // Slightly adjusted
                                                                                               // shadow for
                                                                                               // transparency
        );

        // Optional: Add hover effects for a better user experience
        backButton.setOnMouseEntered(e -> {
            backButton.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.1);" + // Slight white background on hover
                            "-fx-border-color: white;" + // Solid white border on hover
                            "-fx-border-width: 1px;" +
                            "-fx-border-radius: 6;" +
                            "-fx-background-radius: 6;" +
                            "-fx-padding: 4 10 4 10;" +
                            "-fx-text-fill: white;" +
                            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 6, 0, 0, 2);" // More pronounced
                                                                                                   // shadow
            );
        });

        backButton.setOnMouseExited(e -> {
            backButton.setStyle(
                    "-fx-background-color: transparent;" + // Revert to transparent
                            "-fx-border-color: rgba(255, 255, 255, 0.5);" + // Revert border
                            "-fx-border-width: 1px;" +
                            "-fx-border-radius: 6;" +
                            "-fx-background-radius: 6;" +
                            "-fx-padding: 4 10 4 10;" +
                            "-fx-text-fill: white;" +
                            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);" // Revert shadow
            );
        });

        backButton.setOnAction(e -> {
            thread.run();
        });

        HBox topContent = new HBox(20);
        topContent.setAlignment(Pos.CENTER_LEFT);
        topContent.setPadding(new Insets(20, 10, 20, 10));
        topContent.getChildren().add(backButton);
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
                        "-fx-border-color: #1d3557; -fx-border-width: 0 0 3px 0; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");

        // --- Notification Cards Container ---
        notificationListContainer = new VBox(15); // Spacing between cards
        notificationListContainer.setPadding(new Insets(20));
        notificationListContainer.setAlignment(Pos.TOP_CENTER); // Align cards to the top
        notificationListContainer.setFillWidth(true); // Cards should fill the width of the container

        ScrollPane scrollPane = new ScrollPane(notificationListContainer);
        scrollPane.setFitToWidth(true); // Make scroll pane fit the width
        scrollPane.setStyle("-fx-background: #f4f9ff; -fx-background-color: transparent;"); // Transparent background
                                                                                            // for scrollpane itself
        scrollPane.setFitToHeight(true); // Allow scrollpane to grow

        BorderPane root = new BorderPane();
        root.setTop(topbarLayout);
        root.setCenter(scrollPane); // Set the scroll pane as the center
        root.setStyle("-fx-background-color: #f4f9ff;"); // Main background color

        fetchAndDisplayNotifications();

        VBox vb = new VBox(root);
        return vb;
    }
    // private void initializehomepage() {
    // HomePage homePage = new HomePage();
    // homePage.setPrimaryStage(notificationstage);
    // notificationScene = new
    // Scene(homePage.createNotificationPage(this::handleBackButton),1550,790);
    // homePage.setHomepagesScene(notificationScene);

    // }

    private void fetchAndDisplayNotifications() {
        notificationListContainer.getChildren().clear(); // Clear existing cards
        // Add a loading message
        Label loadingLabel = new Label("Loading notifications...");
        loadingLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #555;");
        notificationListContainer.getChildren().add(loadingLabel);

        new Thread(() -> {
            try {
                // Fetch notifications from ALL relevant collections
                // We'll combine and then filter by targetOfficer
                // This assumes your notification model has 'type', 'title', 'message',
                // 'timestamp', 'targetOfficer' (optional), and 'isRead' fields
                // It's more efficient to fetch from a single 'notifications' collection if all
                // types are there
                // If notifications are spread across 'DutyNotification',
                // 'TrainingNotification', 'FirNotification', you'd need to query each.

                // Let's assume a single 'notifications' collection that stores all types of
                // notifications.
                // Each notification document should contain 'type', 'title', 'message',
                // 'timestamp', 'targetOfficer'
                // and 'isRead' (optional, defaulting to false if not present).

                // If you don't have a single 'notifications' collection for all types,
                // you'd need to fetch from 'DutyNotification', 'TrainingNotification',
                // 'FirNotification'
                // and then manually construct Notification objects from each.
                // For simplicity, I'm assuming a unified 'notifications' collection for now.
                // If not, please provide the structure of your individual notification
                // collections (e.g., 'DutyNotification' fields).

                List<QueryDocumentSnapshot> notificationDocuments = FirebaseInitializer.db
                        .collection("notifications") // Assuming a unified collection
                        // .whereEqualTo("targetOfficer", currentOfficerName) // Filter for the specific
                        // officer
                        .orderBy("timestamp", Query.Direction.DESCENDING)
                        .get()
                        .get()
                        .getDocuments();

                // If you have separate collections (DutyNotification, TrainingNotification,
                // FirNotification),
                // you would do something like this for each and combine the results:
                /*
                 * List<QueryDocumentSnapshot> dutyNotifications =
                 * FirebaseInitializer.db.collection("DutyNotification")
                 * .whereEqualTo("targetOfficer", currentOfficerName)
                 * .get().get().getDocuments();
                 * // ... simliar for Training and FIR
                 * // Then merge all into a single list and sort by timestamp
                 */

                Platform.runLater(() -> {
                    notificationListContainer.getChildren().remove(loadingLabel); // Remove loading message
                    if (notificationDocuments.isEmpty()) {
                        Label noNotificationsLabel = new Label("No new notifications for you.");
                        noNotificationsLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #555;");
                        notificationListContainer.getChildren().add(noNotificationsLabel);
                        System.out.println("No notifications found for " + currentOfficerName);
                    } else {
                        System.out.println("Notifications fetched and displayed for " + currentOfficerName);
                        for (QueryDocumentSnapshot doc : notificationDocuments) {
                            // Using toObject directly is efficient if your Notification model matches
                            // Firestore doc
                            Notification notification = doc.toObject(Notification.class);
                            // Ensure timestamp is a Date object, if not, convert from Long/Timestamp
                            if (notification.getTimestamp() == null && doc.contains("timestamp")) {
                                Object timestampValue = doc.get("timestamp");
                                if (timestampValue instanceof com.google.cloud.Timestamp) {
                                    notification.setTimestamp(((com.google.cloud.Timestamp) timestampValue).toDate());
                                } else if (timestampValue instanceof Long) {
                                    notification.setTimestamp(new Date((Long) timestampValue));
                                }
                            }
                            // Add a default for isRead if not present in Firestore
                            // if (!doc.contains("isRead")) {
                            // notification.setIsRead(false);
                            // }
                            notificationListContainer.getChildren().add(createNotificationCard(notification));
                        }
                    }
                });

            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Error fetching notifications: " + e.getMessage());
                e.printStackTrace();
                Platform.runLater(() -> {
                    notificationListContainer.getChildren().clear(); // Clear loading message
                    showAlert("Error fetching notifications: " + e.getMessage());
                    Label errorLabel = new Label("Error loading notifications: " + e.getMessage());
                    errorLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: red;");
                    notificationListContainer.getChildren().add(errorLabel);
                });
            }
        }).start();
    }

    // New method to create a single notification card
    private VBox createNotificationCard(Notification notification) {
        // Determine color based on type
        Color cardColor;
        String typeIcon;
        String typeStyle = "-fx-font-weight: bold;"; // Default style for type
        switch (notification.getType() != null ? notification.getType().toLowerCase() : "") {
            case "duty":
                cardColor = Color.web("#e0f2f7"); // Light blue
                typeIcon = "🚨"; // Siren
                typeStyle += "-fx-text-fill: #2196f3;"; // Blue text
                break;
            case "training":
                cardColor = Color.web("#e8f5e9"); // Light green
                typeIcon = "🎓"; // Graduation cap
                typeStyle += "-fx-text-fill: #4CAF50;"; // Green text
                break;
            case "fir":
                cardColor = Color.web("#ffebee"); // Light red
                typeIcon = "📝"; // Pencil
                typeStyle += "-fx-text-fill: #f44336;"; // Red text
                break;
            case "alert": // General alert (if you have one)
                cardColor = Color.web("#fffde7"); // Light yellow
                typeIcon = "⚠"; // Warning sign
                typeStyle += "-fx-text-fill: #ffc107;"; // Yellow text
                break;
            default:
                cardColor = Color.WHITE; // Default white
                typeIcon = "🔔"; // Bell
                typeStyle += "-fx-text-fill: #607d8b;"; // Greyish blue
                break;
        }

        // Title and Type
        Label typeLabel = new Label(typeIcon + " " + notification.getType());
        typeLabel.setStyle(typeStyle + "-fx-font-size: 14px;");

        Label titleLabel = new Label(notification.getTitle());
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titleLabel.setWrapText(true);

        // Message
        Label messageLabel = new Label(notification.getMessage());
        messageLabel.setFont(Font.font("Arial", 14));
        messageLabel.setWrapText(true);
        messageLabel.setPadding(new Insets(0, 0, 5, 0)); // Padding below message

        // Timestamp
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String formattedTimestamp = (notification.getTimestamp() != null)
                ? dateFormat.format(notification.getTimestamp())
                : "N/A";
        Label timestampLabel = new Label(formattedTimestamp);
        timestampLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #777;");
        timestampLabel.setAlignment(Pos.BOTTOM_RIGHT);
        HBox.setHgrow(timestampLabel, Priority.ALWAYS); // Push to the right

        // // Mark as Read/Unread Status (optional, if you want a visual indicator)
        // Label readStatusLabel = new Label(notification.getIsRead() ? "✓ Read" : "●
        // Unread");
        // readStatusLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; " +
        // (notification.getIsRead() ? "-fx-text-fill: #4CAF50;" : "-fx-text-fill:
        // #f44336;"));

        // Layout for title and timestamp
        HBox header = new HBox(5, typeLabel, new Region(), titleLabel, timestampLabel);
        header.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(header.getChildren().get(1), Priority.ALWAYS); // Spacer

        VBox cardContent = new VBox(5, header, messageLabel); // Combined header and message
        cardContent.setPadding(new Insets(10));
        cardContent.setAlignment(Pos.TOP_LEFT);

        VBox card = new VBox(cardContent);
        card.setBackground(new Background(new BackgroundFill(cardColor, new CornerRadii(10), Insets.EMPTY)));
        card.setBorder(new Border(
                new BorderStroke(Color.LIGHTGRAY, BorderStrokeStyle.SOLID, new CornerRadii(10), BorderWidths.DEFAULT)));
        card.setEffect(new javafx.scene.effect.DropShadow(5, Color.rgb(0, 0, 0, 0.1))); // Subtle shadow
        card.setMaxWidth(800); // Limit card width
        card.setPrefWidth(Region.USE_COMPUTED_SIZE); // Allow card to size based on content, but max 800
        card.setManaged(true); // Ensure it's part of layout calculations

        // Add padding around the card itself for spacing within the VBox container
        VBox.setMargin(card, new Insets(0, 0, 10, 0)); // Bottom margin for spacing between cards

        return card;
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Alert");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}