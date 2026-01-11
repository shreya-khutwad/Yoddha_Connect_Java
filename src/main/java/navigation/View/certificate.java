// package navigation.View;

// import java.io.File;
// import java.io.IOException;
// import java.util.ArrayList;
// import java.util.List;

// import java.awt.Desktop;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.input.MouseEvent;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.Priority;
// import javafx.scene.layout.Region;
// import javafx.scene.layout.StackPane;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Rectangle;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.FileChooser;
// import javafx.stage.Stage;

// public class certificate {
//   private Stage certiStage;
//   private Scene certiScene;
//   private final List<File> certificates = new ArrayList<>();

//   private final VBox certificateListContainer = new VBox(20);
//   private final Label countLabel = new Label("Certificates: 0");
//   private final Label emptyLabel = new Label("No Certificate added yet");

//   public void setCertiStage(Stage certiStage) {
//     this.certiStage = certiStage;
//   }

//   public void setCertiScene(Scene certiScene) {
//     this.certiScene = certiScene;
//   }

//   public StackPane uploadCertificate(Runnable thread) {
//     // Certificate display container setup
//     certificateListContainer.setPadding(new Insets(10));
//     certificateListContainer.setStyle(
//         "-fx-background-color: #b3bae0ff; -fx-border-color: black; -fx-border-radius: 10; -fx-background-radius: 20;");
//     certificateListContainer.setPrefHeight(500);
//     certificateListContainer.setAlignment(Pos.TOP_LEFT);
//     certificateListContainer.getChildren().add(emptyLabel);

//     emptyLabel.setStyle("-fx-font-style: italic; -fx-text-fill: grey; -fx-font-size: 20");

//     // Upload panel design
//     Rectangle rect = new Rectangle(460, 120);
//     rect.setArcWidth(20);
//     rect.setArcHeight(20);
//     rect.setFill(Color.web("#eed444ff"));
//     rect.setStroke(Color.TEAL);
//     rect.setStrokeWidth(2);

//     Label icon = new Label("\uD83D\uDCC1"); // Folder emoji
//     icon.setStyle("-fx-font-size: 40px;");

//     Text text = new Text("Click to upload certificate");
//     text.setStyle("-fx-font-size: 14px;");
//     VBox content = new VBox(10, icon, text);
//     content.setAlignment(Pos.CENTER);

//     StackPane stackPane = new StackPane(rect, content);
//     stackPane.setOnMouseClicked((MouseEvent e) -> {
//       FileChooser fileChooser = new FileChooser();
//       fileChooser.setTitle("Select Certificate");
//       fileChooser.getExtensionFilters().addAll(
//           new FileChooser.ExtensionFilter("Image or PDF", "*.png", "*.jpg", "*.jpeg", "*.pdf"));
//       File file = fileChooser.showOpenDialog(certiStage);
//       if (file != null) {
//         addCertificate(file);
//       }
//     });

//     Button backButton = new Button("← Back");
//     // backButton.setAlignment(Pos.TOP_LEFT); // Alignment should be set on the
//     // parent container if in HBox/VBox
//     backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
//     backButton.setStyle(
//         "-fx-background-color: transparent;" + // Make background transparent
//             "-fx-border-color: #1a3e72" + // Optional: Add a subtle white border for visibility
//             "-fx-border-width: 1px;" + // Border width
//             "-fx-border-radius: 6;" +
//             "-fx-background-radius: 6;" +
//             "-fx-padding: 4 10 4 10;" +
//             "-fx-text-fill: white;" + // Crucial: Make text white for visibility on dark backgrounds
//             "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);" // Slightly adjusted shadow for
//                                                                                    // transparency
//     );

//     // Optional: Add hover effects for a better user experience
//     backButton.setOnMouseEntered(e -> {
//       backButton.setStyle(
//           "-fx-background-color: rgba(255, 255, 255, 0.1);" + // Slight white background on hover
//               "-fx-border-color: white;" + // Solid white border on hover
//               "-fx-border-width: 1px;" +
//               "-fx-border-radius: 6;" +
//               "-fx-background-radius: 6;" +
//               "-fx-padding: 4 10 4 10;" +
//               "-fx-text-fill: white;" +
//               "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 6, 0, 0, 2);" // More pronounced shadow
//       );
//     });

//     backButton.setOnMouseExited(e -> {
//       backButton.setStyle(
//           "-fx-background-color: transparent;" + // Revert to transparent
//               "-fx-border-color: rgba(255, 255, 255, 0.5);" + // Revert border
//               "-fx-border-width: 1px;" +
//               "-fx-border-radius: 6;" +
//               "-fx-background-radius: 6;" +
//               "-fx-padding: 4 10 4 10;" +
//               "-fx-text-fill: white;" +
//               "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);" // Revert shadow
//       );
//     });

//     backButton.setOnAction(e -> {
//       thread.run();
//     });

//     HBox hb = new HBox(backButton);
//     hb.setAlignment(Pos.TOP_LEFT);
//     hb.setPadding(new Insets(10));

//     VBox vb = new VBox(20, stackPane, countLabel, certificateListContainer);
//     vb.setPadding(new Insets(20));
//     vb.setAlignment(Pos.TOP_CENTER);
//     vb.setStyle(
//         "-fx-background-radius: 50; -fx-background-color: linear-gradient(to right, #7F7FD5, #86A8E7, #91EAE4) -fx-box-shadow: 0 8px 16px rgba(20, 2, 2, 0.5);");
//     vb.setMaxHeight(700);
//     vb.setMaxWidth(800);

//     certiStage.setTitle("Training Information");

//     StackPane sPane = new StackPane(hb, vb);
//     sPane.setMaxHeight(1000);
//     sPane.setMaxWidth(800);
//     sPane.setStyle(
//         " -fx-background-color: linear-gradient(to right, #090968ff, #3867bdff, #626ad6ff); -fx-box-shadow: 0 8px 16px rgba(247, 240, 240, 0.5);");
//     StackPane.setAlignment(hb, Pos.TOP_LEFT);
//     StackPane.setAlignment(vb, Pos.CENTER);

//     return sPane;
//   }

//   private void addCertificate(File file) {
//     certificates.add(file);
//     updateCertificateList();
//   }

//   private void updateCertificateList() {
//     certificateListContainer.getChildren().clear();

//     if (certificates.isEmpty()) {
//       certificateListContainer.getChildren().add(emptyLabel);
//     } else {
//       for (File cert : certificates) {
//         HBox item = new HBox(10);
//         item.setPadding(new Insets(5));
//         item.setAlignment(Pos.CENTER_LEFT);

//         Label fileName = new Label(cert.getName());
//         fileName.setFont(new Font(30));
//         Button viewButton = new Button("👁"); // Eye icon
//         viewButton.setOnAction(e -> openFile(cert));
//         viewButton.setMaxSize(10, 30);
//         viewButton.setStyle(
//             "-fx-font-size: 14px; -fx-background-radius: 10px; -fx-box-shadow: 0 8px 16px rgba(27, 24, 24, 0.5);");

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);

//         item.getChildren().addAll(fileName, spacer, viewButton);
//         certificateListContainer.getChildren().add(item);
//       }
//     }

//     countLabel.setText("Certificates: " + certificates.size());
//     countLabel.setFont(new Font(30));
//     countLabel.setStyle("");
//   }

//   private void openFile(File file) {
//     try {
//       if (Desktop.isDesktopSupported()) {
//         Desktop.getDesktop().open(file);
//       } else {
//         System.out.println("Opening not supported on this platform.");
//       }
//     } catch (IOException e) {
//       System.out.println("Failed to open file: " + e.getMessage());
//     }
//   }
// }

package navigation.View;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import java.awt.Desktop; // Keep Desktop for file opening

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane; // Added ScrollPane for long lists
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class certificate {
  private Stage certiStage;
  private Scene certiScene;
  private final List<File> certificates = new ArrayList<>();

  // Renamed for clarity, using VBox directly for dynamic content
  private final VBox certificateItemsContainer = new VBox(10); // Spacing between individual cert items
  private final Label countLabel = new Label("Certificates: 0");
  private final Label emptyLabel = new Label("No Certificates Added Yet.");

  public void setCertiStage(Stage certiStage) {
    this.certiStage = certiStage;
  }

  public void setCertiScene(Scene certiScene) {
    this.certiScene = certiScene;
  }

  public StackPane uploadCertificate(Runnable thread) {
    certiStage.setTitle("Certificate Management - YodhaConnect"); // More descriptive title

    // --- Outer StackPane (Background Gradient) ---
    StackPane outerStackPane = new StackPane();
    outerStackPane.setStyle(
        "-fx-background-color: linear-gradient(to bottom right, #1A3E6D, #3E6D99);" + // Darker blue gradient
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 20, 0, 0, 10);" // Subtle shadow for depth
    );

    // --- Inner VBox (Main Content Container) ---
    VBox mainContentVBox = new VBox(25); // Increased overall spacing
    mainContentVBox.setPadding(new Insets(30));
    mainContentVBox.setAlignment(Pos.TOP_CENTER);
    mainContentVBox.setMaxWidth(850); // Slightly wider to accommodate content better
    mainContentVBox.setMaxHeight(750); // Increased max height
    mainContentVBox.setStyle(
        "-fx-background-color: linear-gradient(to bottom, #F0F3F7, #E0E5EC);" + // Soft grayish blue gradient
            "-fx-background-radius: 20;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 15, 0, 0, 8);" // Inner shadow for elevation
    );

    // --- Back Button (Top Left) ---
    Button backButton = new Button("← Back ");
    backButton.setFont(Font.font("Montserrat", FontWeight.MEDIUM, 14));
    backButton.setStyle(
        "-fx-background-color: transparent;" +
            "-fx-border-color: #555555;" + // Muted border for light background
            "-fx-border-width: 1px;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 8 15;" +
            "-fx-text-fill: #ffffffff;" // Dark text for light background
    );

    // Back button hover animation
    backButton.setOnMouseEntered(e -> {
      backButton.setStyle(
          "-fx-background-color: rgba(0, 0, 0, 0.05);" + // Light hover effect
              "-fx-border-color: #1A3E6D;" + // Stronger border on hover
              "-fx-border-width: 1px;" +
              "-fx-border-radius: 8;" +
              "-fx-background-radius: 8;" +
              "-fx-padding: 8 15;" +
              "-fx-text-fill: #ffffffff;" + // Darker text on hover
              "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 3);");
    });
    backButton.setOnMouseExited(e -> {
      backButton.setStyle(
          "-fx-background-color: transparent;" +
              "-fx-border-color: #555555;" +
              "-fx-border-width: 1px;" +
              "-fx-border-radius: 8;" +
              "-fx-background-radius: 8;" +
              "-fx-padding: 8 15;" +
              "-fx-text-fill: #ffffffff;");
    });
    backButton.setOnAction(e -> thread.run());
    backButton.setCursor(javafx.scene.Cursor.HAND);

    // --- Page Title ---
    Label pageTitle = new Label("Manage Certificates");
    pageTitle.setFont(Font.font("Montserrat", FontWeight.BOLD, 28));
    pageTitle.setTextFill(Color.web("#1A3E6D")); // Dark blue for title
    VBox.setMargin(pageTitle, new Insets(10, 0, 20, 0)); // More margin below title

    // --- Upload Panel Design ---
    Rectangle rect = new Rectangle(500, 150); // Larger clickable area
    rect.setArcWidth(25); // More rounded corners
    rect.setArcHeight(25);
    rect.setFill(Color.web("#F0F8FF")); // Very light blue/white
    rect.setStroke(Color.web("#6699CC")); // Muted blue stroke
    rect.setStrokeWidth(2);
    rect.setEffect(new DropShadow(BlurType.GAUSSIAN, Color.rgb(0, 0, 0, 0.1), 10, 0, 0, 5)); // Subtle shadow

    Label icon = new Label("\uD83D\uDCC4"); // Document emoji, looks cleaner
    icon.setStyle("-fx-font-size: 50px; -fx-text-fill: #3B82F6;"); // Blue color for icon

    Text uploadText = new Text("Drag & Drop or Click to Upload Certificates");
    uploadText.setFont(Font.font("Roboto", FontWeight.SEMI_BOLD, 16));
    uploadText.setFill(Color.web("#555555")); // Dark gray text

    VBox uploadContent = new VBox(10, icon, uploadText);
    uploadContent.setAlignment(Pos.CENTER);

    StackPane uploadPanel = new StackPane(rect, uploadContent);
    uploadPanel.setOnMouseClicked((MouseEvent e) -> {
      FileChooser fileChooser = new FileChooser();
      fileChooser.setTitle("Select Certificate");
      fileChooser.getExtensionFilters().addAll(
          new FileChooser.ExtensionFilter("Image or PDF", "*.png", "*.jpg", "*.jpeg", "*.pdf"));
      List<File> files = fileChooser.showOpenMultipleDialog(certiStage); // Allow multiple file selection
      if (files != null) {
        files.forEach(this::addCertificate);
      }
    });
    uploadPanel.setCursor(javafx.scene.Cursor.HAND); // Indicate clickable

    // --- Certificate List Section ---
    Label listSectionTitle = new Label("Uploaded Certificates");
    listSectionTitle.setFont(Font.font("Montserrat", FontWeight.BOLD, 20));
    listSectionTitle.setTextFill(Color.web("#1A3E6D"));
    VBox.setMargin(listSectionTitle, new Insets(20, 0, 10, 0)); // Margin above list section

    countLabel.setFont(Font.font("Roboto", FontWeight.MEDIUM, 16));
    countLabel.setTextFill(Color.web("#555555"));
    VBox.setMargin(countLabel, new Insets(0, 0, 10, 0));

    emptyLabel.setStyle("-fx-font-style: italic; -fx-text-fill: #777777; -fx-font-size: 16px;");
    emptyLabel.setPadding(new Insets(20)); // Padding for empty message

    certificateItemsContainer.setPadding(new Insets(15));
    certificateItemsContainer.setStyle(
        "-fx-background-color: #F8F9FA;" + // Light background for the list area
            "-fx-border-color: #DDE2E7;" + // Subtle border
            "-fx-border-width: 1px;" +
            "-fx-border-radius: 12;" +
            "-fx-background-radius: 12;" +
            "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);" // Inner shadow for subtle depth
    );
    certificateItemsContainer.setAlignment(Pos.TOP_LEFT);
    certificateItemsContainer.getChildren().add(emptyLabel); // Add empty label initially

    // Use a ScrollPane for the certificate list container
    ScrollPane scrollPane = new ScrollPane(certificateItemsContainer);
    scrollPane.setFitToWidth(true); // Ensures the content fills the width
    scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    scrollPane.setPrefHeight(300); // Fixed height for the scrollable area
    scrollPane.setStyle(
        "-fx-background-color: transparent;" + // Make ScrollPane background transparent
            "-fx-border-color: transparent;" // Remove ScrollPane default border
    );

    // --- Assemble mainContentVBox ---
    mainContentVBox.getChildren().addAll(
        pageTitle,
        uploadPanel,
        listSectionTitle,
        countLabel,
        scrollPane // Add the scrollable list here
    );

    // --- Assemble outerStackPane ---
    outerStackPane.getChildren().addAll(backButton, mainContentVBox);
    StackPane.setAlignment(backButton, Pos.TOP_LEFT); // Ensure back button stays top-left
    StackPane.setMargin(backButton, new Insets(20)); // Margin for back button
    StackPane.setAlignment(mainContentVBox, Pos.CENTER); // Center the main content VBox

    // Initial update to ensure count is correct and list reflects initial state
    updateCertificateList();

    return outerStackPane;
  }

  private void addCertificate(File file) {
    certificates.add(file);
    updateCertificateList();
  }

  private void updateCertificateList() {
    certificateItemsContainer.getChildren().clear(); // Clear the actual items container

    if (certificates.isEmpty()) {
      certificateItemsContainer.getChildren().add(emptyLabel);
    } else {
      for (File cert : certificates) {
        HBox item = new HBox(15); // Increased spacing in item
        item.setPadding(new Insets(10, 15, 10, 15)); // More padding for each item
        item.setAlignment(Pos.CENTER_LEFT);
        item.setStyle(
            "-fx-background-color: #FFFFFF;" + // White background for each item
                "-fx-background-radius: 8;" +
                "-fx-border-color: #E0E0E0;" + // Subtle border
                "-fx-border-width: 1px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 1);" // Subtle shadow
        );
        HBox.setHgrow(item, Priority.ALWAYS); // Ensure item expands horizontally

        Label fileName = new Label(cert.getName());
        fileName.setFont(Font.font("Roboto", FontWeight.NORMAL, 14)); // Smaller, readable font
        fileName.setTextFill(Color.web("#333333")); // Dark text

        Button viewButton = new Button("View"); // Text label for clarity
        viewButton.setStyle(
            "-fx-background-color: #3B82F6;" + // Vibrant blue
                "-fx-text-fill: white;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 5 12;");
        // Hover effect for view button
        viewButton.setOnMouseEntered(e -> viewButton.setStyle(viewButton.getStyle().replace("#3B82F6", "#2563EB")));
        viewButton.setOnMouseExited(e -> viewButton.setStyle(viewButton.getStyle().replace("#2563EB", "#3B82F6")));
        viewButton.setCursor(javafx.scene.Cursor.HAND);
        viewButton.setOnAction(e -> openFile(cert));

        Button deleteButton = new Button("Delete");
        deleteButton.setStyle(
            "-fx-background-color: #DC3545;" + // Red for delete
                "-fx-text-fill: white;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 5 12;");
        // Hover effect for delete button
        deleteButton
            .setOnMouseEntered(e -> deleteButton.setStyle(deleteButton.getStyle().replace("#DC3545", "#C82333")));
        deleteButton
            .setOnMouseExited(e -> deleteButton.setStyle(deleteButton.getStyle().replace("#C82333", "#DC3545")));
        deleteButton.setCursor(javafx.scene.Cursor.HAND);
        deleteButton.setOnAction(e -> {
          certificates.remove(cert); // Remove the file from the list
          updateCertificateList(); // Update the UI
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        item.getChildren().addAll(fileName, spacer, viewButton, deleteButton); // Added delete button
        certificateItemsContainer.getChildren().add(item);
      }
    }

    countLabel.setText("Certificates: " + certificates.size());
  }

  private void openFile(File file) {
    try {
      if (Desktop.isDesktopSupported()) {
        Desktop.getDesktop().open(file);
      } else {
        // This will show an alert dialog instead of just printing to console
        new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING,
            "Opening files is not supported on this platform.").showAndWait();
      }
    } catch (IOException e) {
      new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR,
          "Failed to open file: " + e.getMessage()).showAndWait();
    }
  }
}