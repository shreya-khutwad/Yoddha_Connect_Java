// package navigation.View;

// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.FileChooser;
// import javafx.stage.Stage;
// import java.io.File;

// public class user_profile {

//   Stage userStage;
//   Scene userScene;

//   public void setUserStage(Stage userStage) {
//     this.userStage = userStage;
//   }

//   public void setUserScene(Scene userScene) {
//     this.userScene = userScene;
//   }

//   private TextField prnField, nameField, genderField, mobileField, emailField, dobField, roleField, stationField;
//   private Button editBtn, saveBtn;
//   private boolean isEditMode = false;
//   private ImageView profileImageView;

//   public Parent createprofile(Runnable thread) {
//     // --- Background Image ---
//     ImageView background = new ImageView(new Image("Assets/image/bomb.jpg"));
//     background.setPreserveRatio(false);
//     background.setFitWidth(1024);
//     background.setFitHeight(768);

//     // --- Back Button ---
//     Button backButton = createStyledButton("← Back", "#ffffff88", "#000000", "#000000");
//     backButton.setOnAction(e -> System.out.println("Back clicked!"));

//     // --- Profile Picture ---
//     profileImageView = new ImageView(new Image("Assets/image/bomb.jpg"));
//     profileImageView.setFitWidth(120);
//     profileImageView.setFitHeight(120);

//     Circle clip = new Circle(60, 60, 60);
//     profileImageView.setClip(clip);

//     Button uploadPhotoBtn = createStyledButton("Upload Photo", "#2196F3", "#FFFFFF", "#1976D2");
//     uploadPhotoBtn.setOnAction(e -> handleProfilePhotoUpload(userStage));

//     VBox profileBox = new VBox(10, profileImageView, uploadPhotoBtn);
//     profileBox.setAlignment(Pos.CENTER);
//     profileBox.setPadding(new Insets(20));

//     VBox leftPane = new VBox(20, backButton, profileBox);
//     leftPane.setAlignment(Pos.TOP_CENTER);
//     leftPane.setPadding(new Insets(20));
//     leftPane.setPrefWidth(200);

//     // --- Form Fields ---
//     prnField = createNonEditableField("P12345");
//     nameField = createNonEditableField("Rahul Sharma");
//     genderField = createNonEditableField("Male");
//     mobileField = createNonEditableField("9876543210");
//     emailField = createNonEditableField("rahul.sharma@yodha.com");
//     dobField = createNonEditableField("12/06/1990");
//     roleField = createNonEditableField("Inspector");
//     stationField = createNonEditableField("Pune HQ");

//     VBox formContainer = new VBox(20,
//         createLabelWithField("PRN ID:", prnField),
//         createLabelWithField("Name:", nameField),
//         createLabelWithField("Gender:", genderField),
//         createLabelWithField("Mobile:", mobileField),
//         createLabelWithField("Email:", emailField),
//         createLabelWithField("DOB:", dobField),
//         createLabelWithField("Role:", roleField),
//         createLabelWithField("Station:", stationField));
//     formContainer.setAlignment(Pos.TOP_LEFT);
//     formContainer.setPadding(new Insets(40, 20, 40, 20));

//     // --- Edit & Save Buttons ---
//     editBtn = createStyledButton("Edit", "#FFC107", "#000000", "#FFB300");
//     saveBtn = createStyledButton("Save", "#4CAF50", "#FFFFFF", "#388E3C");

//     editBtn.setOnAction(e -> toggleEditMode(true));
//     saveBtn.setOnAction(e -> saveProfile());

//     HBox buttonBox = new HBox(15, editBtn, saveBtn);
//     buttonBox.setAlignment(Pos.CENTER_LEFT);
//     formContainer.getChildren().add(buttonBox);

//     // --- ScrollPane for Form ---
//     ScrollPane formScrollPane = new ScrollPane(formContainer);
//     formScrollPane.setFitToWidth(true);
//     formScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//     formScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
//     formScrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent; -fx-padding: 20;");
//     // formScrollPane.lookup(".viewport").setStyle("-fx-background-color:
//     // transparent;");
//     formScrollPane.lookup(".scroll-bar:vertical").setStyle("visibility: hidden;");
//     formScrollPane.lookup(".scroll-bar:horizontal").setStyle("visibility:hidden;");

//     Button backButton1 = new Button("← Back ");
//     backButton.setFont(Font.font("Montserrat", FontWeight.MEDIUM, 14));
//     backButton.setStyle(
//         "-fx-background-color: transparent;" +
//             "-fx-border-color: #555555;" + // Muted border for light background
//             "-fx-border-width: 1px;" +
//             "-fx-border-radius: 8;" +
//             "-fx-background-radius: 8;" +
//             "-fx-padding: 8 15;" +
//             "-fx-text-fill: #ffffffff;" // Dark text for light background
//     );

//     // Back button hover animation
//     backButton.setOnMouseEntered(e -> {
//       backButton.setStyle(
//           "-fx-background-color: rgba(0, 0, 0, 0.05);" + // Light hover effect
//               "-fx-border-color: #1A3E6D;" + // Stronger border on hover
//               "-fx-border-width: 1px;" +
//               "-fx-border-radius: 8;" +
//               "-fx-background-radius: 8;" +
//               "-fx-padding: 8 15;" +
//               "-fx-text-fill: #ffffffff;" + // Darker text on hover
//               "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 3);");
//     });
//     backButton.setOnMouseExited(e -> {
//       backButton.setStyle(
//           "-fx-background-color: transparent;" +
//               "-fx-border-color: #555555;" +
//               "-fx-border-width: 1px;" +
//               "-fx-border-radius: 8;" +
//               "-fx-background-radius: 8;" +
//               "-fx-padding: 8 15;" +
//               "-fx-text-fill: #ffffffff;");
//     });
//     backButton.setOnAction(e -> thread.run());
//     HBox mainContent = new HBox(leftPane,formScrollPane);
//     mainContent.setAlignment(Pos.CENTER_LEFT);

//     StackPane root = new StackPane(backButton1, background, mainContent);
//     // Scene scene = new Scene(root, 1024, 768);

//     VBox vb = new VBox(root);
//     return vb;

//     // primaryStage.setScene(scene);
//     // primaryStage.setTitle("Police Officer Profile Form");
//     // primaryStage.getIcons().add(new Image("/Assets/image/policelogo.png"));
//     // primaryStage.show();
//   }

//   private void handleProfilePhotoUpload(Stage stage) {
//     FileChooser fileChooser = new FileChooser();
//     fileChooser.setTitle("Select Profile Photo from Gallery");
//     fileChooser.getExtensionFilters().addAll(
//         new FileChooser.ExtensionFilter("Image Files", ".png", ".jpg", "*.jpeg"));
//     File selectedFile = fileChooser.showOpenDialog(stage);
//     if (selectedFile != null) {
//       profileImageView.setImage(new Image(selectedFile.toURI().toString()));
//     }
//   }

//   private HBox createLabelWithField(String labelText, TextField field) {
//     Label label = new Label(labelText);
//     label.setFont(Font.font("Arial", FontWeight.BOLD, 14));
//     label.setTextFill(Color.WHITE);

//     HBox hbox = new HBox(10, label, field);
//     hbox.setAlignment(Pos.CENTER_LEFT);
//     return hbox;
//   }

//   private TextField createNonEditableField(String initialValue) {
//     TextField textField = new TextField(initialValue);
//     textField.setPrefWidth(300);
//     textField.setEditable(false);
//     textField.setStyle(
//         "-fx-background-color: #ffffffcc; " +
//             "-fx-border-color: transparent; " +
//             "-fx-border-radius: 5;" +
//             "-fx-background-radius: 5; " +
//             "-fx-font-size: 14px;");
//     return textField;
//   }

//   private Button createStyledButton(String text, String bgColor, String textColor, String hoverColor) {
//     Button button = new Button(text);
//     button.setStyle(
//         "-fx-background-color: " + bgColor + ";" +
//             "-fx-text-fill: " + textColor + ";" +
//             "-fx-font-weight: bold;" +
//             "-fx-font-size: 14px;" +
//             "-fx-padding: 8 16 8 16;" +
//             "-fx-background-radius: 6;" +
//             "-fx-border-radius: 6;");
//     button.setOnMouseEntered(e -> button.setStyle(button.getStyle() + "-fx-background-color: " + hoverColor + ";"));
//     button.setOnMouseExited(e -> button.setStyle(button.getStyle().replace("-fx-background-color: " + hoverColor + ";",
//         "-fx-background-color: " + bgColor + ";")));
//     return button;
//   }

//   private void toggleEditMode(boolean enable) {
//     isEditMode = enable;
//     prnField.setEditable(enable);
//     nameField.setEditable(enable);
//     genderField.setEditable(enable);
//     mobileField.setEditable(enable);
//     emailField.setEditable(enable);
//     dobField.setEditable(enable);
//     roleField.setEditable(enable);
//     stationField.setEditable(enable);

//     editBtn.setDisable(enable);
//     saveBtn.setDisable(!enable);
//   }

//   private void saveProfile() {
//     System.out.println("Profile Saved:");
//     System.out.println("Name: " + nameField.getText());
//     System.out.println("Mobile: " + mobileField.getText());
//     System.out.println("Email: " + emailField.getText());

//     toggleEditMode(false);
//     editBtn.setDisable(false);
//     saveBtn.setDisable(true);

//     Alert alert = new Alert(Alert.AlertType.INFORMATION);
//     alert.setTitle("Success");
//     alert.setHeaderText(null);
//     alert.setContentText("Profile Saved Successfully!");
//     alert.showAndWait();
//   }
// }
package navigation.View;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import navigation.Model.UserSession; // Ensure this import is correct

import java.io.File;

public class user_profile {

  Stage userStage;
  Scene userScene;

  public void setUserStage(Stage userStage) {
    this.userStage = userStage;
  }

  public void setUserScene(Scene userScene) {
    this.userScene = userScene;
  }

  private TextField prnField, nameField, genderField, mobileField, emailField, dobField, roleField, stationField;
  private Button editBtn, saveBtn;
  private boolean isEditMode = false;
  private ImageView profileImageView;

  public Parent createprofile(Runnable thread) {
    // --- Background Image ---
    ImageView background = new ImageView(new Image("Assets/image/loginbg7.webp"));
    background.setPreserveRatio(false);
    background.fitWidthProperty().bind(userStage.widthProperty());
    background.fitHeightProperty().bind(userStage.heightProperty());

    // --- Main Content Pane ---
    HBox mainContent = new HBox(30);
    mainContent.setAlignment(Pos.CENTER);
    mainContent.setPadding(new Insets(50));

    // --- Left Pane (Profile Picture, Upload Button, Back Button) ---
    VBox leftPane = new VBox(20);
    leftPane.setAlignment(Pos.CENTER);

    // --- Profile Picture and Upload Button ---
    profileImageView = new ImageView(new Image("Assets/image/policeprofileimage.jpeg"));
    profileImageView.setFitWidth(120);
    profileImageView.setFitHeight(120);

    Circle clip = new Circle(60, 60, 60);
    profileImageView.setClip(clip);

    // Profile image animation
    profileImageView.setOnMouseEntered(e -> {
      ScaleTransition st = new ScaleTransition(Duration.millis(200), profileImageView);
      st.setToX(1.1);
      st.setToY(1.1);
      st.play();
    });
    profileImageView.setOnMouseExited(e -> {
      ScaleTransition st = new ScaleTransition(Duration.millis(200), profileImageView);
      st.setToX(1.0);
      st.setToY(1.0);
      st.play();
    });

    Button uploadPhotoBtn = createStyledButton("Upload Photo", "#2196F3", "#FFFFFF", "#1976D2");
    uploadPhotoBtn.setOnAction(e -> handleProfilePhotoUpload(userStage));

    VBox profileBox = new VBox(10, profileImageView, uploadPhotoBtn);
    profileBox.setAlignment(Pos.CENTER);

    // --- Back Button ---
    Button backButton = createStyledButton("← Back", "#f0f0f0", "#1e2b38", "#e0e0e0");
    backButton.setOnAction(e -> thread.run());

    leftPane.getChildren().addAll(profileBox, backButton);

    // --- Form Fields Container (Right Pane) ---
    VBox formContainer = new VBox(20);
    formContainer.setAlignment(Pos.TOP_LEFT);
    formContainer.setPadding(new Insets(40));
    formContainer.setPrefWidth(450);
    formContainer.setStyle(
        "-fx-background-color: rgba(255, 255, 255, 0.85); -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");

    // --- Form Fields ---
    prnField = createNonEditableField("POLICE111");
    nameField = createNonEditableField("Raj Sandip Patil");
    genderField = createNonEditableField("Male");
    mobileField = createNonEditableField("9370396933");
    emailField = createNonEditableField("raj@gmail.com");
    dobField = createNonEditableField("12/06/2001");
    roleField = createNonEditableField("Head Constable");
    stationField = createNonEditableField("ShivajiNagar PS");

    formContainer.getChildren().addAll(
        createLabelWithField("PRN ID:", prnField),
        createLabelWithField("Name:", nameField),
        createLabelWithField("Gender:", genderField),
        createLabelWithField("Mobile:", mobileField),
        createLabelWithField("Email:", emailField),
        createLabelWithField("DOB:", dobField),
        createLabelWithField("Role:", roleField),
        createLabelWithField("Station:", stationField));

    // --- Edit & Save Buttons ---
    editBtn = createStyledButton("Edit", "#1e2b38", "#FFFFFF", "#2b4f81");
    saveBtn = createStyledButton("Save", "#4CAF50", "#FFFFFF", "#388E3C");
    saveBtn.setDisable(true); // Start with save button disabled

    editBtn.setOnAction(e -> toggleEditMode(true));
    saveBtn.setOnAction(e -> saveProfile());

    HBox buttonBox = new HBox(15, editBtn, saveBtn);
    buttonBox.setAlignment(Pos.CENTER_LEFT);
    formContainer.getChildren().add(buttonBox);

    mainContent.getChildren().addAll(leftPane, formContainer);

    StackPane root = new StackPane(background, mainContent);

    // Add a simple fade-in animation for the main content
    FadeTransition fadeIn = new FadeTransition(Duration.millis(500), mainContent);
    fadeIn.setFromValue(0);
    fadeIn.setToValue(1);
    fadeIn.play();

    return root;
  }

  // --- Only one handleProfilePhotoUpload method is needed
  // This one contains the UserSession logic.
  private void handleProfilePhotoUpload(Stage stage) {
    FileChooser fileChooser = new FileChooser();
    fileChooser.setTitle("Select Profile Photo from Gallery");
    fileChooser.getExtensionFilters().addAll(
        new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
    File selectedFile = fileChooser.showOpenDialog(stage);
    if (selectedFile != null) {
      Image newImage = new Image(selectedFile.toURI().toString());
      profileImageView.setImage(newImage);

      // Save the new image to the UserSession
      UserSession session = UserSession.getInstance();
      session.setProfileImage(newImage);
      // You can remove this line: session.setProfileImageFile(selectedFile);
      // unless your UserSession class has this method.

      // Add a scale animation to the image when it's updated
      ScaleTransition st = new ScaleTransition(Duration.millis(300), profileImageView);
      st.setFromX(0.8);
      st.setFromY(0.8);
      st.setToX(1.0);
      st.setToY(1.0);
      st.play();
    }
  }

  private HBox createLabelWithField(String labelText, TextField field) {
    Label label = new Label(labelText);
    label.setFont(Font.font("Arial", FontWeight.BOLD, 14));
    label.setTextFill(Color.web("#333333")); // Changed text color for better contrast
    label.setPrefWidth(100);

    HBox hbox = new HBox(10, label, field);
    hbox.setAlignment(Pos.CENTER_LEFT);
    return hbox;
  }

  private TextField createNonEditableField(String initialValue) {
    TextField textField = new TextField(initialValue);
    textField.setPrefWidth(300);
    textField.setEditable(false);
    textField.setStyle(
        "-fx-background-color: #f8f8f8; " +
            "-fx-border-color: #e0e0e0; " +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5; " +
            "-fx-font-size: 14px; " +
            "-fx-padding: 8px;");
    return textField;
  }

  private TextField createEditableField(String initialValue) {
    TextField textField = new TextField(initialValue);
    textField.setPrefWidth(300);
    textField.setEditable(true);
    textField.setStyle(
        "-fx-background-color: white; " +
            "-fx-border-color: #2196F3; " + // Highlight border for editing
            "-fx-border-width: 2px; " +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5; " +
            "-fx-font-size: 14px; " +
            "-fx-padding: 8px;");
    return textField;
  }

  private Button createStyledButton(String text, String bgColor, String textColor, String hoverColor) {
    Button button = new Button(text);
    button.setStyle(
        "-fx-background-color: " + bgColor + ";" +
            "-fx-text-fill: " + textColor + ";" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 8 16 8 16;" +
            "-fx-background-radius: 6;" +
            "-fx-border-radius: 6;");

    button.setOnMouseEntered(e -> {
      button.setStyle(button.getStyle() + "-fx-background-color: " + hoverColor + ";");
    });
    button.setOnMouseExited(e -> {
      button.setStyle(button.getStyle().replace("-fx-background-color: " + hoverColor + ";",
          "-fx-background-color: " + bgColor + ";"));
    });
    return button;
  }

  private void toggleEditMode(boolean enable) {
    isEditMode = enable;

    // Use a transition to smoothly move the Save button into view
    TranslateTransition tt = new TranslateTransition(Duration.millis(300), saveBtn);

    if (enable) {
      tt.setFromX(saveBtn.getTranslateX());
      tt.setToX(0); // Move it to its default position
    } else {
      tt.setFromX(saveBtn.getTranslateX());
      tt.setToX(10); // Hide it by translating it slightly
    }
    tt.play();

    prnField.setEditable(enable);
    nameField.setEditable(enable);
    genderField.setEditable(enable);
    mobileField.setEditable(enable);
    emailField.setEditable(enable);
    dobField.setEditable(enable);
    roleField.setEditable(enable);
    stationField.setEditable(enable);

    editBtn.setDisable(enable);
    saveBtn.setDisable(!enable);
  }

  private void saveProfile() {
    System.out.println("Profile Saved:");
    System.out.println("Name: " + nameField.getText());
    System.out.println("Mobile: " + mobileField.getText());
    System.out.println("Email: " + emailField.getText());

    toggleEditMode(false);
    editBtn.setDisable(false);
    saveBtn.setDisable(true);

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Success");
    alert.setHeaderText(null);
    alert.setContentText("Profile Saved Successfully!");
    alert.showAndWait();
  }
}