// //aadhar pan driving licence voter ID 
// package navigation.View;

// import java.io.File;
// import java.time.LocalDate;
// import java.util.Arrays;
// import java.util.List;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Alert;
// import javafx.scene.control.Button;
// import javafx.scene.control.ComboBox;
// import javafx.scene.control.DatePicker;
// import javafx.scene.control.Label;
// import javafx.scene.control.PasswordField;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.control.TextField;
// import javafx.scene.control.ScrollPane.ScrollBarPolicy;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.StackPane;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.FileChooser;
// import javafx.stage.Stage;

// public class PersonalInfo {
//   Stage personalInfoStage;
//   Scene personlInfoScene, homepageScene;

//   public void setPersonalInfoStage(Stage personalInfoStage) {
//     this.personalInfoStage = personalInfoStage;
//   }

//   public void setPersonlInfoScene(Scene personlInfoScene) {
//     this.personlInfoScene = personlInfoScene;
//   }

//   public VBox createPersonalInfo(Runnable thread) {
//     // Main heading
//     Label heading = new Label("Personal Information");
//     heading.setTextFill(Color.rgb(15, 21, 101, 1));
//     heading.setFont(Font.font("Arial", FontWeight.BOLD, 28));
//     heading.setStyle("-fx-padding: 0 0 20 0;");

//     // Form fields
//     TextField nameTextField = createStyledTextField("Enter name");
//     TextField prnField = createStyledTextField("Enter your Unique ID");
//     TextField pField = createStyledTextField("Enter Address");
//     TextField eField = createStyledTextField("Enter email id");
//     PasswordField passField = createStyledPasswordField("Enter strong password");
//     TextField photoPathField = createStyledTextField("Upload passport size photo");
//     photoPathField.setEditable(false);

//     ComboBox<String> genderCombo = createStyledComboBox("Male/Female");
//     genderCombo.getItems().addAll("Male", "Female", "Other");

//     DatePicker dob = createStyledDatePicker("Enter DOB");

//     ComboBox<String> station = createStyledComboBox("Assigned station");
//     station.getItems().addAll("Shivajinagar PS", "Kothrud PS", "Hadasar PS");

//     ComboBox<String> role = createStyledComboBox("Select role");
//     role.getItems().addAll("Constable", "Head Constable", "Sub-Inspector", "Inspector");

//     // Upload button
//     Button uplButton = new Button("Upload");
//     uplButton.setStyle(
//         "-fx-background-color: #4CAF50;" +
//             "-fx-text-fill: white;" +
//             "-fx-border-radius: 5;" +
//             "-fx-background-radius: 5;" +
//             "-fx-padding: 8 16 8 16;" +
//             "-fx-font-weight: bold;");

//     uplButton.setOnAction(e -> {
//       try {
//         FileChooser fileChooser = new FileChooser();
//         fileChooser.setTitle("Choose Photo");
//         fileChooser.getExtensionFilters()
//             .addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
//         File file = fileChooser.showOpenDialog(personalInfoStage);
//         if (file != null) {
//           photoPathField.setText(file.getAbsolutePath());
//         } else {
//           photoPathField.setText("No file selected");
//         }
//       } catch (Exception ex) {
//         // Handle potential exceptions during file chooser dialog
//         showAlert(Alert.AlertType.ERROR, "File Upload Error", "An error occurred during file selection.");
//         ex.printStackTrace();
//       }
//     });

//     HBox upBox = new HBox(10, photoPathField, uplButton);
//     upBox.setAlignment(Pos.CENTER);

//     // Profile image
//     ImageView imageView = new ImageView();
//     imageView.setFitHeight(120);
//     imageView.setFitWidth(120);
//     imageView.setPreserveRatio(true);
//     imageView.setStyle(
//         "-fx-border-color: white; " +
//             "-fx-border-width: 2px; " +
//             "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 10, 0, 0, 0);");
//     Circle clip = new Circle(60, 60, 60);
//     imageView.setClip(clip);
//     try {
//       // Check if the image file exists before trying to load it
//       File imageFile = new File("/Assets/image/policedp1-removebg-preview.png");
//       if (imageFile.exists()) {
//         imageView.setImage(new Image(imageFile.toURI().toString()));
//       } else {
//         // Fallback or a default image if the file is not found
//         System.err.println("Default profile image not found.");
//       }
//     } catch (Exception e) {
//       System.err.println("Failed to load default profile image: " + e.getMessage());
//       e.printStackTrace();
//     }

//     // Submit button
//     Button submit = new Button("SUBMIT");
//     submit.setStyle(
//         "-fx-background-color: #2196F3; " +
//             "-fx-text-fill: white; " +
//             "-fx-font-weight: bold; " +
//             "-fx-font-size: 16px; " +
//             "-fx-padding: 12 24 12 24; " +
//             "-fx-background-radius: 8; " +
//             "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 15, 0, 0, 0);");
//     submit.setOnMouseEntered(e -> submit.setStyle(submit.getStyle() + "-fx-background-color: #1976D2;"));
//     submit.setOnMouseExited(e -> submit.setStyle(submit.getStyle() + "-fx-background-color: #2196F3;"));

//     submit.setOnAction(e -> {
//       String validationMessage = validateAllInputs(nameTextField, pField, eField, prnField, dob, role,
//           station, passField, genderCombo, photoPathField);

//       if (validationMessage.isEmpty()) {
//         try {
//           // All validations passed, proceed with form submission logic
//           // This is where you would call your backend/database methods
//           // For example: saveUserData(nameTextField.getText(), ...);

//           // Simulate a potential NumberFormatException
//           // if (!prnField.getText().matches("\\d+")) {
//           // throw new NumberFormatException("Unique ID must be a number.");
//           // }

//           showAlert(Alert.AlertType.INFORMATION, "Submission Successful", "Form submitted successfully!");
//           // Call the thread to transition back or to the next page
//           thread.run();
//         } catch (NumberFormatException ex) {
//           showAlert(Alert.AlertType.ERROR, "Invalid Input", "The Unique ID must be a valid number.");
//           prnField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//           ex.printStackTrace();
//         } catch (Exception ex) {
//           // Handle any other unexpected exceptions during submission (e.g., database
//           // error)
//           showAlert(Alert.AlertType.ERROR, "Submission Error", "An unexpected error occurred: " + ex.getMessage());
//           ex.printStackTrace();
//         }
//       } else {
//         // Display a single alert with all validation errors
//         showAlert(Alert.AlertType.WARNING, "Validation Error", validationMessage);
//       }
//     });

//     // Form layout
//     VBox form = new VBox(20,
//         heading,
//         imageView,
//         nameTextField,
//         prnField,
//         pField,
//         genderCombo,
//         eField,
//         dob,
//         passField,

//         role,
//         station,
//         upBox,
//         submit);

//     form.setStyle(
//         "-fx-background-color: rgba(255, 255, 255, 0.8); " +
//             "-fx-padding: 40; " +
//             "-fx-background-radius: 15; " +
//             "-fx-border-color: rgba(255, 255, 255, 0.2); " +
//             "-fx-border-width: 1; " +
//             "-fx-border-radius: 15; " +
//             "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 15, 0, 0, 0);");
//     form.setAlignment(Pos.CENTER);
//     form.setMaxWidth(800);

//     Button backButton = new Button("← Back");
//     backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
//     backButton.setStyle(
//         "-fx-background-color: transparent;" +
//             "-fx-border-color: #000000ff" +
//             "-fx-border-width: 1px;" +
//             "-fx-border-radius: 6;" +
//             "-fx-background-radius: 6;" +
//             "-fx-padding: 4 10 4 10;" +
//             "-fx-text-fill: black;" +
//             "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);");

//     backButton.setOnAction(e -> {
//       thread.run();
//     });

//     backButton.setAlignment(Pos.TOP_LEFT);
//     StackPane rootPane = new StackPane();
//     rootPane.setStyle(
//         "-fx-background-color: linear-gradient(to bottom right, #0a192f, #172a45);");
//     rootPane.getChildren().addAll(form);
//     StackPane.setAlignment(form, Pos.CENTER);

//     ScrollPane scrollPane = new ScrollPane(rootPane);
//     scrollPane.setFitToWidth(true);
//     scrollPane.setFitToHeight(true);
//     scrollPane.setHbarPolicy(ScrollBarPolicy.NEVER);
//     scrollPane.setVbarPolicy(ScrollBarPolicy.AS_NEEDED);
//     scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

//     VBox mainContainer = new VBox(backButton, scrollPane);
//     mainContainer.setStyle("-fx-background-color: transparent;");

//     personalInfoStage.getIcons().add(new Image("/Assets/image/policelogo.png"));
//     personalInfoStage.setTitle("Police Sign Up Page");

//     return mainContainer;
//   }

//   /**
//    * Helper method to validate all form inputs.
//    *
//    * @param inputs A list of all input nodes to validate.
//    * @return A String containing all validation error messages. Returns an empty
//    *         string if all inputs are valid.
//    */
//   private String validateAllInputs(TextField nameTextField, TextField pField, TextField eField, TextField prnField,
//       DatePicker dob, ComboBox<String> role, ComboBox<String> station,
//       PasswordField passField, ComboBox<String> genderCombo, TextField photoPathField) {
//     StringBuilder errors = new StringBuilder();

//     // Reset styles for all fields
//     resetFieldStyles(nameTextField, pField, eField, prnField, dob, role, station, passField,
//         genderCombo, photoPathField);

//     // 1. Name validation
//     if (nameTextField.getText().trim().isEmpty()) {
//       errors.append("Name cannot be empty.\n");
//       nameTextField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     }

//     // 2. Address validation
//     if (pField.getText().trim().isEmpty()) {
//       errors.append("Address cannot be empty.\n");
//       pField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     }

//     // 3. Email validation
//     if (eField.getText().trim().isEmpty()) {
//       errors.append("Email cannot be empty.\n");
//       eField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     } else if (!eField.getText().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")) {
//       errors.append("Invalid email format.\n");
//       eField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     }

//     // 4. PRN (Unique ID) validation
//     if (prnField.getText().trim().isEmpty()) {
//       errors.append("Unique ID cannot be empty.\n");
//       prnField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     }

//     // 5. Date of Birth validation
//     if (dob.getValue() == null) {
//       errors.append("Date of Birth must be selected.\n");
//       dob.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     } else if (dob.getValue().isAfter(LocalDate.now())) {
//       errors.append("Date of Birth cannot be in the future.\n");
//       dob.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     }

//     // 6. Role validation
//     if (role.getValue() == null) {
//       errors.append("Role must be selected.\n");
//       role.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     }

//     // 7. Station validation
//     if (station.getValue() == null) {
//       errors.append("Station must be selected.\n");
//       station.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     }

//     // 8. Password and confirm password validation
//     if (passField.getText().isEmpty()) {
//       errors.append("Password cannot be empty.\n");
//       passField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     } else if (passField.getText().length() < 6) {
//       errors.append("Password must be at least 6 characters long.\n");
//       passField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     }
//     // 9. Gender validation
//     if (genderCombo.getValue() == null) {
//       errors.append("Gender must be selected.\n");
//       genderCombo.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     }

//     // 10. Photo upload validation
//     if (photoPathField.getText().trim().isEmpty() || photoPathField.getText().equals("No file selected")) {
//       errors.append("A passport size photo must be uploaded.\n");
//       photoPathField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
//     }

//     return errors.toString();
//   }

//   private void resetFieldStyles(TextField nameTextField, TextField pField, TextField eField, TextField prnField,
//       DatePicker dob, ComboBox<String> role, ComboBox<String> station,
//       PasswordField passField, ComboBox<String> genderCombo, TextField photoPathField) {
//     nameTextField.setStyle(null);
//     pField.setStyle(null);
//     eField.setStyle(null);
//     prnField.setStyle(null);
//     dob.setStyle(null);
//     role.setStyle(null);
//     station.setStyle(null);
//     passField.setStyle(null);
//     genderCombo.setStyle(null);
//     photoPathField.setStyle(null);
//   }

//   // A new helper method to display alerts more cleanly
//   private void showAlert(Alert.AlertType type, String title, String message) {
//     Alert alert = new Alert(type);
//     alert.setTitle(title);
//     alert.setHeaderText(null);
//     alert.setContentText(message);
//     alert.showAndWait();
//   }

//   private TextField createStyledTextField(String prompt) {
//     TextField textField = new TextField();
//     textField.setPromptText(prompt);
//     textField.setMaxWidth(400);
//     textField.setStyle(
//         "-fx-background-color: #E3F2FD; " +
//             "-fx-text-fill: #0D47A1; " +
//             "-fx-prompt-text-fill: #64B5F6; " +
//             "-fx-font-size: 14px; " +
//             "-fx-padding: 10 15 10 15; " +
//             "-fx-border-color: #90CAF9 " +
//             "-fx-border-radius: 5; " +
//             "-fx-background-radius: 5;");
//     return textField;
//   }

//   private PasswordField createStyledPasswordField(String prompt) {
//     PasswordField passwordField = new PasswordField();
//     passwordField.setPromptText(prompt);
//     passwordField.setMaxWidth(400);
//     passwordField.setStyle(
//         "-fx-background-color: #E3F2FD; " +
//             "-fx-text-fill: #0D47A1; " +
//             "-fx-prompt-text-fill:##64B5F6; " +
//             "-fx-font-size: 14px; " +
//             "-fx-padding: 10 15 10 15; " +
//             "-fx-border-color: #90CAF9 " +
//             "-fx-border-radius: 5; " +
//             "-fx-background-radius: 5;");
//     return passwordField;
//   }

//   private ComboBox<String> createStyledComboBox(String prompt) {
//     ComboBox<String> comboBox = new ComboBox<>();
//     comboBox.setPromptText(prompt);
//     comboBox.setMaxWidth(400);
//     comboBox.setStyle(
//         "-fx-background-color: #E3F2FD; " +
//             "-fx-text-fill: #0D47A1; " +
//             "-fx-prompt-text-fill: #64B5F6; " +
//             "-fx-font-size: 14px; " +
//             "-fx-border-color: #90CAF9 " +
//             "-fx-border-radius: 5; " +
//             "-fx-background-radius: 5;");
//     comboBox.setEditable(false);
//     return comboBox;
//   }

//   private DatePicker createStyledDatePicker(String prompt) {
//     DatePicker datePicker = new DatePicker();
//     datePicker.setPromptText(prompt);
//     datePicker.setMaxWidth(400);
//     datePicker.setStyle(
//         "-fx-background-color: #E3F2FD; " +
//             "-fx-text-fill: #0D47A1; " +
//             "-fx-prompt-text-fill: #64B5F6; " +
//             "-fx-font-size: 14px; " +
//             "-fx-border-color: #90CAF9" +
//             "-fx-border-radius: 5; " +
//             "-fx-background-radius: 5;");
//     return datePicker;
//   }

//   public void setScene(Scene personalinfoScene) {
//     this.personlInfoScene = personalinfoScene;
//   }

//   public void setStaage(Stage primaryStage) {
//     this.personalInfoStage = primaryStage;
//   }
// }
package navigation.View;

import java.io.File;
import java.time.LocalDate;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class PersonalInfo {
  Stage personalInfoStage;
  Scene personlInfoScene, homepageScene;

  public void setPersonalInfoStage(Stage personalInfoStage) {
    this.personalInfoStage = personalInfoStage;
  }

  public void setPersonlInfoScene(Scene personlInfoScene) {
    this.personlInfoScene = personlInfoScene;
  }

  public VBox createPersonalInfo(Runnable thread) {
    // Main heading
    Label heading = new Label("Personal Information");
    heading.setTextFill(Color.BLACK);
    heading.setFont(Font.font("Arial", FontWeight.BOLD, 28));
    heading.setStyle("-fx-padding: 0 0 20 0;");

    // Form fields
    TextField nameTextField = createStyledTextField("Enter name");
    TextField prnField = createStyledTextField("Enter your Unique ID");
    TextField pField = createStyledTextField("Enter Address");
    TextField eField = createStyledTextField("Enter email id");
    PasswordField passField = createStyledPasswordField("Enter strong password");

    // // --- Passport Photo Upload
    // TextField photoPathField = createStyledTextField("Upload passport size
    // photo");
    // photoPathField.setEditable(false);
    // Button uplButton = createStyledUploadButton();
    // uplButton.setOnAction(e -> handleFileUpload(personalInfoStage,
    // photoPathField, "Choose Photo"));
    // HBox photoUpBox = new HBox(10, photoPathField, uplButton);
    // photoUpBox.setAlignment(Pos.CENTER);

    // --- Aadhar Card Upload
    TextField aadharPathField = createStyledTextField("Upload Aadhar Card image");
    aadharPathField.setEditable(false);
    Button aadharUplButton = createStyledUploadButton();
    aadharUplButton.setOnAction(e -> handleFileUpload(personalInfoStage, aadharPathField, "Choose Aadhar Card"));
    HBox aadharUpBox = new HBox(10, aadharPathField, aadharUplButton);
    aadharUpBox.setAlignment(Pos.CENTER);

    // --- PAN Card Upload
    TextField panPathField = createStyledTextField("Upload PAN Card image");
    panPathField.setEditable(false);
    Button panUplButton = createStyledUploadButton();
    panUplButton.setOnAction(e -> handleFileUpload(personalInfoStage, panPathField, "Choose PAN Card"));
    HBox panUpBox = new HBox(10, panPathField, panUplButton);
    panUpBox.setAlignment(Pos.CENTER);

    // --- Driving License Upload
    TextField licensePathField = createStyledTextField("Upload Driving License image");
    licensePathField.setEditable(false);
    Button licenseUplButton = createStyledUploadButton();
    licenseUplButton.setOnAction(e -> handleFileUpload(personalInfoStage, licensePathField, "Choose Driving License"));
    HBox licenseUpBox = new HBox(10, licensePathField, licenseUplButton);
    licenseUpBox.setAlignment(Pos.CENTER);
    // -----------------------------

    ComboBox<String> genderCombo = createStyledComboBox("Male/Female");
    genderCombo.getItems().addAll("Male", "Female", "Other");

    DatePicker dob = createStyledDatePicker("Enter DOB");

    ComboBox<String> station = createStyledComboBox("Assigned station");
    station.getItems().addAll("Shivajinagar PS", "Kothrud PS", "Hadasar PS");

    ComboBox<String> role = createStyledComboBox("Select role");
    role.getItems().addAll("Constable", "Head Constable", "Sub-Inspector", "Inspector");

    // Submit button
    Button submit = new Button("SUBMIT");
    submit.setStyle(
        "-fx-background-color: #2196F3; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-font-size: 16px; " +
            "-fx-padding: 12 24 12 24; " +
            "-fx-background-radius: 8; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 15, 0, 0, 0);");
    submit.setOnMouseEntered(e -> submit.setStyle(submit.getStyle() + "-fx-background-color: #1976D2;"));
    submit.setOnMouseExited(e -> submit.setStyle(submit.getStyle() + "-fx-background-color: #2196F3;"));

    submit.setOnAction(e -> {
      String validationMessage = validateAllInputs(nameTextField, pField, eField, prnField, dob, role,
          station, passField, genderCombo, aadharPathField, panPathField, licensePathField);

      if (validationMessage.isEmpty()) {
        try {
          // All validations passed, proceed with form submission logic
          showAlert(Alert.AlertType.INFORMATION, "Submission Successful", "Form submitted successfully!");
          // Call the thread to transition back or to the next page
          thread.run();
        } catch (NumberFormatException ex) {
          showAlert(Alert.AlertType.ERROR, "Invalid Input", "The Unique ID must be a valid number.");
          prnField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
          ex.printStackTrace();
        } catch (Exception ex) {
          showAlert(Alert.AlertType.ERROR, "Submission Error", "An unexpected error occurred: " + ex.getMessage());
          ex.printStackTrace();
        }
      } else {
        showAlert(Alert.AlertType.WARNING, "Validation Error", validationMessage);
      }
    });

    // Form layout
    VBox form = new VBox(20,
        heading,
        nameTextField,
        prnField,
        pField,
        genderCombo,
        eField,
        dob,
        passField,
        aadharUpBox,
        panUpBox,
        licenseUpBox,
        role,
        station,

        submit);

    form.setStyle(
        "-fx-background-color: rgba(255, 255, 255, 0.8); " +
            "-fx-padding: 40; " +
            "-fx-background-radius: 15; " +
            "-fx-border-color: rgba(255, 255, 255, 0.2); " +
            "-fx-border-width: 1; " +
            "-fx-border-radius: 15; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 15, 0, 0, 0);");
    form.setAlignment(Pos.CENTER);
    form.setMaxWidth(800);

    Button backButton = new Button("← Back");
    backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
    backButton.setStyle(
        "-fx-background-color: transparent;" +
            "-fx-border-color: #000000ff" +
            "-fx-border-width: 1px;" +
            "-fx-border-radius: 6;" +
            "-fx-background-radius: 6;" +
            "-fx-padding: 4 10 4 10;" +
            "-fx-text-fill: black;" +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);");

    backButton.setOnAction(e -> {
      thread.run();
    });

    backButton.setAlignment(Pos.TOP_LEFT);
    StackPane rootPane = new StackPane();
    rootPane.setStyle(
        "-fx-background-color: linear-gradient(to bottom right, #0a192f, #172a45);");
    rootPane.getChildren().addAll(form);
    StackPane.setAlignment(form, Pos.CENTER);

    ScrollPane scrollPane = new ScrollPane(rootPane);
    scrollPane.setFitToWidth(true);
    scrollPane.setFitToHeight(true);
    scrollPane.setHbarPolicy(ScrollBarPolicy.NEVER);
    scrollPane.setVbarPolicy(ScrollBarPolicy.AS_NEEDED);
    scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

    VBox mainContainer = new VBox(backButton, scrollPane);
    mainContainer.setStyle("-fx-background-color: transparent;");

    personalInfoStage.getIcons().add(new Image("/Assets/image/policelogo.png"));
    personalInfoStage.setTitle("Police Sign Up Page");

    return mainContainer;
  }

  private Button createStyledUploadButton() {
    Button button = new Button("Upload");
    button.setStyle(
        "-fx-background-color: #4CAF50;" +
            "-fx-text-fill: white;" +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5;" +
            "-fx-padding: 8 16 8 16;" +
            "-fx-font-weight: bold;");
    return button;
  }

  private void handleFileUpload(Stage stage, TextField pathField, String title) {
    try {
      FileChooser fileChooser = new FileChooser();
      fileChooser.setTitle(title);
      fileChooser.getExtensionFilters()
          .addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
      File file = fileChooser.showOpenDialog(stage);
      if (file != null) {
        pathField.setText(file.getAbsolutePath());
      } else {
        pathField.setText("No file selected");
      }
    } catch (Exception ex) {
      showAlert(Alert.AlertType.ERROR, "File Upload Error", "An error occurred during file selection.");
      ex.printStackTrace();
    }
  }

  /**
   * Helper method to validate all form inputs.
   *
   * @param inputs A list of all input nodes to validate.
   * @return A String containing all validation error messages. Returns an empty
   *         string if all inputs are valid.
   */
  private String validateAllInputs(TextField nameTextField, TextField pField, TextField eField, TextField prnField,
      DatePicker dob, ComboBox<String> role, ComboBox<String> station,
      PasswordField passField, ComboBox<String> genderCombo, TextField photoPathField,
      TextField aadharPathField, TextField panPathField) {
    StringBuilder errors = new StringBuilder();

    // Reset styles for all fields
    resetFieldStyles(nameTextField, pField, eField, prnField, dob, role, station, passField,
        genderCombo, photoPathField, aadharPathField, panPathField);

    // 1. Name validation
    if (nameTextField.getText().trim().isEmpty()) {
      errors.append("Name cannot be empty.\n");
      nameTextField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    }

    // 2. Address validation
    if (pField.getText().trim().isEmpty()) {
      errors.append("Address cannot be empty.\n");
      pField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    }

    // 3. Email validation
    if (eField.getText().trim().isEmpty()) {
      errors.append("Email cannot be empty.\n");
      eField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    } else if (!eField.getText().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")) {
      errors.append("Invalid email format.\n");
      eField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    }

    // 4. PRN (Unique ID) validation
    // 4. PRN (Unique ID) validation
    if (prnField.getText().trim().isEmpty()) {
      errors.append("Unique ID cannot be empty.\n");
      prnField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    } else if (!prnField.getText().contains("POLICE")) {
      // This is the new exception handling you requested
      errors.append("Unique ID must contain 'POLICE'.\n");
      prnField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    } else {
      // This block runs if the ID is not empty and contains "POLICE"
      String email = prnField.getText() + "@example.com";
      System.out.println("The Unique ID contains 'POLICE'. Generated email: " + email);
      prnField.setStyle(null); // Reset style on successful validation
    }

    // 5. Date of Birth validation
    if (dob.getValue() == null) {
      errors.append("Date of Birth must be selected.\n");
      dob.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    } else if (dob.getValue().isAfter(LocalDate.now())) {
      errors.append("Date of Birth cannot be in the future.\n");
      dob.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    }

    // 6. Role validation
    if (role.getValue() == null) {
      errors.append("Role must be selected.\n");
      role.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    }

    // 7. Station validation
    if (station.getValue() == null) {
      errors.append("Station must be selected.\n");
      station.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    }

    // 8. Password validation
    if (passField.getText().isEmpty()) {
      errors.append("Password cannot be empty.\n");
      passField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    } else if (passField.getText().length() < 6) {
      errors.append("Password must be at least 6 characters long.\n");
      passField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    }

    // 9. Gender validation
    if (genderCombo.getValue() == null) {
      errors.append("Gender must be selected.\n");
      genderCombo.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    }

    // 10. Photo upload validation
    if (photoPathField.getText().trim().isEmpty() || photoPathField.getText().equals("No file selected")) {
      errors.append("A passport size photo must be uploaded.\n");
      photoPathField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    }

    // --- NEW IMAGE UPLOAD VALIDATIONS ---
    if (aadharPathField.getText().trim().isEmpty() || aadharPathField.getText().equals("No file selected")) {
      errors.append("Aadhar Card image must be uploaded.\n");
      aadharPathField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    }

    if (panPathField.getText().trim().isEmpty() || panPathField.getText().equals("No file selected")) {
      errors.append("PAN Card image must be uploaded.\n");
      panPathField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    }

    // if (licensePathField.getText().trim().isEmpty() ||
    // licensePathField.getText().equals("No file selected")) {
    // errors.append("Driving License image must be uploaded.\n");
    // licensePathField.setStyle("-fx-border-color: red; -fx-border-radius: 5;");
    // }
    // ------------------------------------

    return errors.toString();
  }

  private void resetFieldStyles(TextField nameTextField, TextField pField, TextField eField, TextField prnField,
      DatePicker dob, ComboBox<String> role, ComboBox<String> station,
      PasswordField passField, ComboBox<String> genderCombo, TextField photoPathField,
      TextField aadharPathField, TextField panPathField) {
    nameTextField.setStyle(null);
    pField.setStyle(null);
    eField.setStyle(null);
    prnField.setStyle(null);
    dob.setStyle(null);
    role.setStyle(null);
    station.setStyle(null);
    passField.setStyle(null);
    genderCombo.setStyle(null);
    photoPathField.setStyle(null);
    aadharPathField.setStyle(null);
    panPathField.setStyle(null);
    // licensePathField.setStyle(null);
  }

  private void showAlert(Alert.AlertType type, String title, String message) {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }

  private TextField createStyledTextField(String prompt) {
    TextField textField = new TextField();
    textField.setPromptText(prompt);
    textField.setMaxWidth(400);
    textField.setStyle(
        "-fx-background-color: #E3F2FD; " +
            "-fx-text-fill: #0D47A1; " +
            "-fx-prompt-text-fill: #64B5F6; " +
            "-fx-font-size: 14px; " +
            "-fx-padding: 10 15 10 15; " +
            "-fx-border-color: #90CAF9 " +
            "-fx-border-radius: 5; " +
            "-fx-background-radius: 5;");
    return textField;
  }

  private PasswordField createStyledPasswordField(String prompt) {
    PasswordField passwordField = new PasswordField();
    passwordField.setPromptText(prompt);
    passwordField.setMaxWidth(400);
    passwordField.setStyle(
        "-fx-background-color: #E3F2FD; " +
            "-fx-text-fill: #0D47A1; " +
            "-fx-prompt-text-fill:##64B5F6; " +
            "-fx-font-size: 14px; " +
            "-fx-padding: 10 15 10 15; " +
            "-fx-border-color: #90CAF9 " +
            "-fx-border-radius: 5; " +
            "-fx-background-radius: 5;");
    return passwordField;
  }

  private ComboBox<String> createStyledComboBox(String prompt) {
    ComboBox<String> comboBox = new ComboBox<>();
    comboBox.setPromptText(prompt);
    comboBox.setMaxWidth(400);
    comboBox.setStyle(
        "-fx-background-color: #E3F2FD; " +
            "-fx-text-fill: #0D47A1; " +
            "-fx-prompt-text-fill: #64B5F6; " +
            "-fx-font-size: 14px; " +
            "-fx-border-color: #90CAF9 " +
            "-fx-border-radius: 5; " +
            "-fx-background-radius: 5;");
    comboBox.setEditable(false);
    return comboBox;
  }

  private DatePicker createStyledDatePicker(String prompt) {
    DatePicker datePicker = new DatePicker();
    datePicker.setPromptText(prompt);
    datePicker.setMaxWidth(400);
    datePicker.setStyle(
        "-fx-background-color: #E3F2FD; " +
            "-fx-text-fill: #0D47A1; " +
            "-fx-prompt-text-fill: #64B5F6; " +
            "-fx-font-size: 14px; " +
            "-fx-border-color: #90CAF9" +
            "-fx-border-radius: 5; " +
            "-fx-background-radius: 5;");
    return datePicker;
  }

  public void setScene(Scene personalinfoScene) {
    this.personlInfoScene = personalinfoScene;
  }

  public void setStaage(Stage primaryStage) {
    this.personalInfoStage = primaryStage;
  }
}