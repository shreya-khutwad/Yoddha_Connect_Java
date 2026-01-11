
package navigation.View;

import java.util.HashMap;
import java.util.Map;
import java.util.List; // getAllDocuments साठी
import java.util.concurrent.ExecutionException;

// import com.emergency.yodhaconnect.navigation.Controller.FirebaseInitializer; 
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.FieldValue;
import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.util.Duration;
import navigation.Controller.FirebaseInitializer;
import navigation.Model.FIRModel;

public class FIRPage {
    private ObservableList<FIRModel> firList = FXCollections.observableArrayList();

    @SuppressWarnings("unchecked")
    public Scene getScene() {
        Label title = new Label("📝 FIR Registration");
        title.setStyle("-fx-font-size: 20px; -fx-text-fill: white; -fx-font-weight: bold;");

        Label slogan = new Label("Smart Policing.Stronger Communities");
        slogan.setStyle("-fx-text-fill: white; -fx-font-style: italic;");

        TextField search = new TextField();
        search.setPromptText("Search...");
        search.setMaxWidth(200);

        HBox topBar = new HBox(20, title, slogan, search);
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #1e2b38;");
        HBox.setHgrow(search, Priority.ALWAYS);

        TextField officerName = new TextField();
        officerName.setPromptText("Complainant Name");
        officerName
                .setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-border-color: #ccc; -fx-padding: 8px;");
        // TextField firNumber = new TextField();
        // firNumber.setPromptText("FIR Number");

        // =======add to shreya's code=====
        TextField firNumber = new TextField("FIR-" + System.currentTimeMillis());
        firNumber.setEditable(false);
        firNumber.setStyle(
                "-fx-background-radius:5;-fx-border-color: #ccc; -fx-font-weight: bold; -fx-padding: 8px; -fx-opacity: 0.8;");

        TextArea description = new TextArea();
        description.setPromptText("Enter FIR Description");
        description.setPrefRowCount(1);

        Button submitBtn = new Button("Add FIR");
        submitBtn.setStyle(
                "-fx-background-color: #1e2b38; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5; -fx-padding: 10px 20px;");
        submitBtn.setPrefWidth(120); // Slightly wider buttons

        Button backButton = new Button("← Back");
        backButton.setStyle(
                "-fx-background-color: transparent;" + // Make background transparent
                        "-fx-border-color: #1a3e72" + // Optional: Add a subtle white border for visibility
                        "-fx-border-width: 1px;" + // Border width
                        "-fx-border-radius: 6;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 4 10 4 10;" +
                        "-fx-text-fill: black;" + // Crucial: Make text white for visibility on dark backgrounds
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);");

        // Optional: Add hover effects for a better user experience
        backButton.setOnMouseClicked(e -> {
            backButton.setStyle(
                    "-fx-background-color:#1e2b38" + // Slight white
                            "-fx-border-color: white;" + // Solid white border on hover
                            "-fx-border-width: 1px;" +
                            "-fx-border-radius: 6;" +
                            "-fx-background-radius: 6;" +
                            "-fx-padding: 4 10 4 10;" +
                            "-fx-text-fill: black;" +
                            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 6, 0, 0, 2);");
            AdminDashboard dashboard = new AdminDashboard();
            AdminFront.primaryStage.setScene(dashboard.getScene());
        });

        backButton.setPrefWidth(120); // Slightly wider buttons
        HBox buttonBox = new HBox(15, submitBtn, backButton); // Increased spacing between buttons
        buttonBox.setAlignment(Pos.CENTER);
        submitBtn.setOnAction(e -> {
            String complainantName = officerName.getText();
            String firNo = firNumber.getText();
            String desc = description.getText();
            if (complainantName.isEmpty() || firNo.isEmpty() || desc.isEmpty()) {
                showToast(AdminFront.primaryStage, "Please fill all fields");
            }
            Map<String, Object> firData = new HashMap<>();
            firData.put("complainantName", complainantName);
            firData.put("firNumber", firNo);
            firData.put("description", desc);
            firData.put("timestamp", FieldValue.serverTimestamp());

            try {

                FirebaseInitializer.db.collection("FIR").add(firData).get();
                showToast(AdminFront.primaryStage, "FIR added successfully!");
                System.out.println("FIR data added successfully to Firestore.");

                Map<String, Object> notificationforfirData = new HashMap<>();
                notificationforfirData.put("type", "FIR");
                notificationforfirData.put("title", "New FIR Filed: " + firNo);

                // =======add to shreya's code=====
                notificationforfirData.put("timestamp", FieldValue.serverTimestamp()); // Consistent with Duty/Training
                // notificationforfirData.put("description", desc);
                // notificationforfirData.put("timestamp", System.currentTimeMillis());

                // FirebaseInitializer.db.collection("FirNotification").add(notificationforfirData).get();

                // =======add to shreya's code=====
                FirebaseInitializer.db.collection("notifications").add(notificationforfirData).get();
                System.out.println("FIR notification added successfully.");
                officerName.clear();
                firNumber.setText("FIR-" + System.currentTimeMillis());
                description.clear();

                fetchAndDisplayFIRs();

            } catch (InterruptedException | ExecutionException e1) {

                System.err.println("Error adding FIR data: " + e1.getMessage());
                e1.printStackTrace();
            }
        });

        backButton.setOnAction(e -> {
            AdminDashboard dashboard = new AdminDashboard();
            AdminFront.primaryStage.setScene(dashboard.getScene());
        });

        VBox firForm = new VBox(15, officerName, firNumber, description, submitBtn, backButton);
        firForm.setPadding(new Insets(30));
        firForm.setMaxWidth(450);
        firForm.setPrefWidth(450);
        firForm.setStyle(
                "-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");
        VBox.setVgrow(description, Priority.ALWAYS); // Allow description to grow vertically

        TableView<FIRModel> firTable = new TableView<>();
        firTable.setItems(firList);

        TableColumn<FIRModel, String> nameCol = new TableColumn<>("Complainant");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("officerName"));
        nameCol.setPrefWidth(150);

        TableColumn<FIRModel, String> numberCol = new TableColumn<>("FIR Number");
        numberCol.setCellValueFactory(new PropertyValueFactory<>("firNumber"));
        numberCol.setPrefWidth(120);

        TableColumn<FIRModel, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        descCol.setPrefWidth(400);
        descCol.setCellFactory(tc -> {
            TextArea textArea = new TextArea();
            textArea.setEditable(false);
            textArea.setWrapText(true);
            textArea.setMaxHeight(60);
            textArea.setMinHeight(Control.USE_PREF_SIZE); // Allows it to adjust to content up to max
            textArea.setStyle("-fx-background-color: transparent; -fx-border-width: 0;"); // Make it look like a label
            return new javafx.scene.control.TableCell<FIRModel, String>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setGraphic(null);
                    } else {
                        textArea.setText(item);
                        setGraphic(textArea);
                    }
                }
            };
        });

        firTable.getColumns().addAll(nameCol, numberCol, descCol);
        // firTable.setPrefHeight(300);
        firTable.setPrefHeight(250); // Adjusted preferred height for table
        firTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); // Distribute column width automatically
        firTable.setStyle(
                "-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");
        firTable.setPlaceholder(new Label("No FIRs registered yet."));

        HBox centrBox = new HBox(30, firForm, firTable);
        centrBox.setPadding(new Insets(20));
        centrBox.setAlignment(Pos.CENTER);
        HBox.setHgrow(firTable, Priority.ALWAYS);

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(centrBox); // Set the HBox as center
        root.setStyle("-fx-background-color: #f4f9ff;");

        // root.setCenter(centrBox);
        root.setStyle("-fx-background-color: #f4f9ff;");
        fetchAndDisplayFIRs();

        return new Scene(root, 800, 1550);

    }

    private void fetchAndDisplayFIRs() {
        firList.clear();

        new Thread(() -> {
            try {

                ApiFuture<QuerySnapshot> future = FirebaseInitializer.db
                        .collection("FIR")
                        .orderBy("timestamp", Query.Direction.DESCENDING)
                        .get();

                List<QueryDocumentSnapshot> firDocuments = future.get().getDocuments();

                Platform.runLater(() -> {
                    if (firDocuments.isEmpty()) {
                        System.out.println("No FIRs found in Firestore.");

                    } else {
                        for (QueryDocumentSnapshot doc : firDocuments) {

                            String complainantName = doc.getString("complainantName");
                            String firNumber = doc.getString("firNumber");
                            String description = doc.getString("description");

                            firList.add(new FIRModel(complainantName, firNumber, description));
                        }
                        System.out.println("FIRs fetched and displayed in TableView.");
                    }
                });

            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Error fetching FIRs: " + e.getMessage());
                e.printStackTrace();
                Platform.runLater(() -> {
                    // showAlert("Error fetching FIRs: " + e.getMessage());
                });
            }
        }).start();
    }

    // snackbar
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

        // Animation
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