
package navigation.View;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

public class AdminProfile {

  private String adminName = "Admin";
  private String adminEmail = "admin@yoddha.com";
  private String adminRole = "Station Incharge";
  private String adminContact = "9876543210";
  private String adminAddress = "Police HQ, Pune, Maharashtra";

  private Label nameLabel;
  private Label emailLabel;
  private Label roleLabel;
  private Label contactLabel;
  private Label addressLabel;

  private TextField nameField;
  private TextField emailField;
  private TextField roleField;
  private TextField contactField;
  private TextField addressField;

  private Button editButton;
  private Button saveButton;
  private Button cancelButton;
  private Button backToDashboardButton;

  private VBox profileDetailsBox;
  private VBox centerContent;
  private VBox profileCard;

  public Scene getScene() {
    BorderPane layout = new BorderPane();
    layout.setStyle("-fx-background-color: #e0f2f7;");

    // Top Bar
    HBox topBar = new HBox(20);
    topBar.setPadding(new Insets(20));
    topBar.setStyle("-fx-background-color: #1e2b38;");
    topBar.setAlignment(Pos.CENTER_LEFT);
    topBar.setPrefHeight(60);

    Label pageTitle = new Label("👮 Admin Profile");
    pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
    pageTitle.setTextFill(Color.WHITE);
    topBar.getChildren().add(pageTitle);
    BorderPane.setAlignment(topBar, Pos.CENTER);

    centerContent = new VBox(30);
    centerContent.setAlignment(Pos.CENTER);
    centerContent.setPadding(new Insets(50));

    ImageView profileIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/17003/17003310.png"));
    profileIcon.setFitWidth(100);
    profileIcon.setFitHeight(100);

    // Profile details labels
    nameLabel = new Label("Name: " + adminName);
    emailLabel = new Label("Email: " + adminEmail);
    roleLabel = new Label("Role: " + adminRole);
    contactLabel = new Label("Contact: " + adminContact);
    addressLabel = new Label("Address: " + adminAddress);

    // Apply styling to labels
    nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
    emailLabel.setFont(Font.font("Arial", 16));
    roleLabel.setFont(Font.font("Arial", 16));
    contactLabel.setFont(Font.font("Arial", 16));
    addressLabel.setFont(Font.font("Arial", 16));

    nameLabel.setTextFill(Color.web("#0B3D91"));
    emailLabel.setTextFill(Color.web("#333333"));
    roleLabel.setTextFill(Color.web("#333333"));
    contactLabel.setTextFill(Color.web("#333333"));
    addressLabel.setTextFill(Color.web("#333333"));

    profileDetailsBox = new VBox(15, nameLabel, emailLabel, roleLabel, contactLabel, addressLabel);
    profileDetailsBox.setAlignment(Pos.CENTER_LEFT);

    // Profile Card
    profileCard = new VBox(25);
    profileCard.setAlignment(Pos.CENTER);
    profileCard.setPadding(new Insets(40));
    profileCard.setSpacing(20);
    profileCard.setStyle(
        "-fx-background-color: white; " +
            "-fx-background-radius: 15; " +
            "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.1), 15, 0.5, 0, 0);");
    profileCard.getChildren().addAll(profileIcon, profileDetailsBox);

    // Text fields for editing
    nameField = new TextField(adminName);
    emailField = new TextField(adminEmail);
    roleField = new TextField(adminRole);
    contactField = new TextField(adminContact);
    addressField = new TextField(adminAddress);

    // Enhanced Text Field Styling
    String enhancedTextFieldStyle = "-fx-background-color: #f7f9fa; -fx-background-radius: 5; -fx-border-color: #cccccc; -fx-border-radius: 5; -fx-padding: 10px; -fx-font-size: 14px; -fx-prompt-text-fill: #999; -fx-border-width: 1px;";
    String focusedStyle = "-fx-border-color: #007bff; -fx-border-width: 2px;";

    nameField.setStyle(enhancedTextFieldStyle);
    emailField.setStyle(enhancedTextFieldStyle);
    roleField.setStyle(enhancedTextFieldStyle);
    contactField.setStyle(enhancedTextFieldStyle);
    addressField.setStyle(enhancedTextFieldStyle);

    nameField.focusedProperty().addListener((obs, oldVal, newVal) -> {
      nameField.setStyle(enhancedTextFieldStyle + (newVal ? focusedStyle : ""));
    });
    emailField.focusedProperty().addListener((obs, oldVal, newVal) -> {
      emailField.setStyle(enhancedTextFieldStyle + (newVal ? focusedStyle : ""));
    });
    roleField.focusedProperty().addListener((obs, oldVal, newVal) -> {
      roleField.setStyle(enhancedTextFieldStyle + (newVal ? focusedStyle : ""));
    });
    contactField.focusedProperty().addListener((obs, oldVal, newVal) -> {
      contactField.setStyle(enhancedTextFieldStyle + (newVal ? focusedStyle : ""));
    });
    addressField.focusedProperty().addListener((obs, oldVal, newVal) -> {
      addressField.setStyle(enhancedTextFieldStyle + (newVal ? focusedStyle : ""));
    });

    // Buttons
    editButton = new Button("✍Edit Profile");
    saveButton = new Button("✅Save Changes");
    cancelButton = new Button("❌Cancel");
    backToDashboardButton = new Button("⬅Back to Dashboard");

    // Enhanced Button Styling
    final String buttonBaseStyle = "-fx-background-radius: 5; -fx-font-size: 14px; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 10px 20px; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 2, 2);";
    final String editStyle = buttonBaseStyle + " -fx-background-color: #ffc107; -fx-text-fill: black;";
    final String saveStyle = buttonBaseStyle + " -fx-background-color: #28a745; -fx-text-fill: white;";
    final String cancelStyle = buttonBaseStyle + " -fx-background-color: #dc3545; -fx-text-fill: white;";
    final String backStyle = buttonBaseStyle + " -fx-background-color: #1e2b38; -fx-text-fill: white;";

    editButton.setStyle(editStyle);
    saveButton.setStyle(saveStyle);
    cancelButton.setStyle(cancelStyle);
    backToDashboardButton.setStyle(backStyle);

    // Hover effects for buttons
    editButton.setOnMouseEntered(e -> editButton.setStyle(editStyle + "-fx-background-color: #e0ac00;"));
    editButton.setOnMouseExited(e -> editButton.setStyle(editStyle));
    saveButton.setOnMouseEntered(e -> saveButton.setStyle(saveStyle + "-fx-background-color: #218838;"));
    saveButton.setOnMouseExited(e -> saveButton.setStyle(saveStyle));
    cancelButton.setOnMouseEntered(e -> cancelButton.setStyle(cancelStyle + "-fx-background-color: #c82333;"));
    cancelButton.setOnMouseExited(e -> cancelButton.setStyle(cancelStyle));
    backToDashboardButton
        .setOnMouseEntered(e -> backToDashboardButton.setStyle(backStyle + "-fx-background-color: #151e26;"));
    backToDashboardButton.setOnMouseExited(e -> backToDashboardButton.setStyle(backStyle));

    HBox buttonBox = new HBox(20);
    buttonBox.setAlignment(Pos.CENTER);
    buttonBox.getChildren().addAll(editButton, saveButton, cancelButton, backToDashboardButton);

    saveButton.setVisible(false);
    cancelButton.setVisible(false);

    centerContent.getChildren().addAll(profileCard, buttonBox);
    layout.setCenter(centerContent);
    layout.setTop(topBar);

    // Event Handlers
    editButton.setOnAction(e -> setEditMode(true));
    saveButton.setOnAction(e -> saveChanges());
    cancelButton.setOnAction(e -> setEditMode(false));
    backToDashboardButton.setOnAction(e -> {
      AdminDashboard dashboard = new AdminDashboard();
      AdminFront.primaryStage.setScene(dashboard.getScene());
    });

    // Fade-in animation for the main content
    FadeTransition fadeTransition = new FadeTransition(Duration.millis(500), layout);
    fadeTransition.setFromValue(0.0);
    fadeTransition.setToValue(1.0);
    fadeTransition.play();

    return new Scene(layout, 800, 600);
  }

  private void setEditMode(boolean enable) {
    FadeTransition fadeOut = new FadeTransition(Duration.millis(200), profileDetailsBox);
    fadeOut.setFromValue(1.0);
    fadeOut.setToValue(0.0);

    fadeOut.setOnFinished(e -> {
      profileDetailsBox.getChildren().clear();
      if (enable) {
        profileDetailsBox.getChildren().addAll(
            new HBox(5, new Label("Name:"), nameField),
            new HBox(5, new Label("Email:"), emailField),
            new HBox(5, new Label("Role:"), roleField),
            new HBox(5, new Label("Contact:"), contactField),
            new HBox(5, new Label("Address:"), addressField));
        animateButtonVisibility(editButton, false);
        animateButtonVisibility(backToDashboardButton, false);
        animateButtonVisibility(saveButton, true);
        animateButtonVisibility(cancelButton, true);
      } else {
        profileDetailsBox.getChildren().addAll(nameLabel, emailLabel, roleLabel, contactLabel, addressLabel);
        animateButtonVisibility(editButton, true);
        animateButtonVisibility(backToDashboardButton, true);
        animateButtonVisibility(saveButton, false);
        animateButtonVisibility(cancelButton, false);
      }

      FadeTransition fadeIn = new FadeTransition(Duration.millis(200), profileDetailsBox);
      fadeIn.setFromValue(0.0);
      fadeIn.setToValue(1.0);
      fadeIn.play();
    });

    fadeOut.play();
  }

  private void animateButtonVisibility(Button button, boolean visible) {
    if (visible) {
      button.setVisible(true);
      ScaleTransition scaleIn = new ScaleTransition(Duration.millis(300), button);
      scaleIn.setFromX(0);
      scaleIn.setFromY(0);
      scaleIn.setToX(1);
      scaleIn.setToY(1);
      scaleIn.play();
    } else {
      ScaleTransition scaleOut = new ScaleTransition(Duration.millis(300), button);
      scaleOut.setFromX(1);
      scaleOut.setFromY(1);
      scaleOut.setToX(0);
      scaleOut.setToY(0);
      scaleOut.setOnFinished(e -> button.setVisible(false));
      scaleOut.play();
    }
  }

  private void saveChanges() {
    String newName = nameField.getText().trim();
    String newEmail = emailField.getText().trim();
    String newRole = roleField.getText().trim();
    String newContact = contactField.getText().trim();
    String newAddress = addressField.getText().trim();

    if (newName.isEmpty() || newEmail.isEmpty() || newRole.isEmpty() || newContact.isEmpty() || newAddress.isEmpty()) {
      showAlert(Alert.AlertType.ERROR, "Input Error", "All fields must be filled out.");
      return;
    }
    if (!newEmail
        .matches("^[\\w!#$%&'*+/=?{|}~^-]+(?:\\.[\\w!#$%&'*+/=?{|}~^-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,6}$")) {
      showAlert(Alert.AlertType.ERROR, "Invalid Email", "Please enter a valid email address.");
      return;
    }

    adminName = newName;
    adminEmail = newEmail;
    adminRole = newRole;
    adminContact = newContact;
    adminAddress = newAddress;

    nameLabel.setText("Name: " + adminName);
    emailLabel.setText("Email: " + adminEmail);
    roleLabel.setText("Role: " + adminRole);
    contactLabel.setText("Contact: " + adminContact);
    addressLabel.setText("Address: " + adminAddress);

    setEditMode(false);
    showAlert(Alert.AlertType.INFORMATION, "Success", "Profile updated successfully!");
  }

  private void showAlert(Alert.AlertType type, String title, String message) {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }
}