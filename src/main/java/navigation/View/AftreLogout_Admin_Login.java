package navigation.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class AftreLogout_Admin_Login {

  public Scene getScene(Stage primaryStage) {
    Label titleLabel = new Label("👮 YoddhaConnect Login");
    titleLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 28));
    titleLabel.setTextFill(Color.web("#0D47A1"));

    // Email Field
    TextField emailField = new TextField();
    emailField.setPromptText("Enter Email");
    emailField.setMaxWidth(300);
    emailField.setStyle("-fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #90CAF9;");

    // Password Field
    PasswordField passwordField = new PasswordField();
    passwordField.setPromptText("Enter Password");
    passwordField.setMaxWidth(300);
    passwordField.setStyle("-fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #90CAF9;");

    // Show Password Option
    CheckBox showPassword = new CheckBox("Show Password");
    TextField plainPassword = new TextField();
    plainPassword.managedProperty().bind(showPassword.selectedProperty());
    plainPassword.visibleProperty().bind(showPassword.selectedProperty());
    plainPassword.textProperty().bindBidirectional(passwordField.textProperty());
    plainPassword.setPromptText("Enter Password");
    plainPassword.setMaxWidth(300);
    plainPassword.setStyle("-fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #90CAF9;");

    // Login Button
    Button loginBtn = new Button("🔐 Login");
    loginBtn.setStyle(
        "-fx-background-color: #1976D2; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 20; -fx-background-radius: 20;");
    loginBtn.setOnAction(e -> {
      // Add login logic
      System.out.println("Login clicked");
    });

    // // Sign Up Button
    Button signUpBtn = new Button("📝 Sign Up");
    signUpBtn.setStyle(
        "-fx-background-color: #43A047; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 20; -fx-background-radius: 20;");
    signUpBtn.setOnAction(e -> {
      // Add sign up logic
      System.out.println("Sign up clicked");
    });

    // Status Label
    Label statusLabel = new Label();
    statusLabel.setTextFill(Color.RED);
    statusLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));

    // Layout
    VBox layout = new VBox(15);
    layout.setAlignment(Pos.CENTER);
    layout.setPadding(new Insets(50));
    layout.setStyle("-fx-background-color: linear-gradient(to bottom right, #E3F2FD, #BBDEFB);");

    layout.getChildren().addAll(
        titleLabel,
        emailField,
        passwordField,
        plainPassword,
        showPassword,
        loginBtn,
        signUpBtn,
        statusLabel);

    return new Scene(layout, 1530, 800);
  }
}