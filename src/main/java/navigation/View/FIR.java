
// package navigation.View;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.chart.BarChart;
// import javafx.scene.chart.CategoryAxis;
// import javafx.scene.chart.NumberAxis;
// import javafx.scene.chart.XYChart;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.FileChooser;
// import javafx.stage.Stage;

// import java.io.File;
// import java.io.IOException;
// import java.io.PrintWriter;
// import java.util.Arrays;
// import java.util.List;
// import java.util.stream.Collectors;

// public class FIR {

//   Stage firStage;

//   public void setFirStage(Stage firStage) {
//     this.firStage = firStage;
//   }

//   public void setFirsScene(Scene firsScene) {
//     this.firsScene = firsScene;
//   }

//   Scene firsScene;
//   private List<String> dummyFIRList = Arrays.asList("FIR001-Cognizable-Reported theft in shivajiNagar",
//       "FIR002-Child missing-Complaint filed at Railway Station", "FIR003-Neighbourhood dispute near Tilak road",
//       "FIR004-Cyber Frund Reported via online portal", "FIR005-Assault case closed after settlement");
//   private ListView<String> searchResultsList = new ListView<>();

//   public VBox createfir(Runnable thread) {
//     firStage.setTitle("FIR Registration Dashboard");

//     VBox sidebar = new VBox(25);
//     sidebar.setPadding(new Insets(20));
//     sidebar.setStyle("-fx-background-color: #2c3e50;");
//     sidebar.setPrefWidth(250);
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
//             "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);");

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
//     HBox backBox = new HBox(backButton);
//     backBox.setAlignment(Pos.TOP_LEFT);
//     backBox.setPadding(new Insets(10, 0, 0, 10));

//     Image firmImage = new Image("/Assets/image/FIR.jpg");
//     ImageView firmImageView = new ImageView(firmImage);
//     firmImageView.setFitHeight(70);
//     firmImageView.setFitWidth(70);

//     Label dashboardTitle = new Label("User FIR Dashboard");
//     dashboardTitle.setTextFill(Color.WHITE);
//     dashboardTitle.setFont(Font.font(16));
//     VBox topBox = new VBox(backButton, firmImageView, dashboardTitle);
//     topBox.setSpacing(10);
//     topBox.setAlignment(Pos.CENTER);

//     Label departmentLabel = new Label("FIR Departments");
//     departmentLabel.setTextFill(Color.WHITE);
//     departmentLabel.setFont(Font.font(null, javafx.scene.text.FontWeight.BOLD, 14));

//     Button cognizableBtn = createStyledButton("Cognizable", "#28a745");
//     cognizableBtn.setOnAction(e -> {
//       Alert alert = new Alert(Alert.AlertType.INFORMATION);
//       alert.setTitle("Cognizable FIR");
//       alert.setHeaderText(null);
//       alert.setContentText("Cognizable FIR:\n- Serious offences\n- Police can arrest without warrant");
//       alert.showAndWait();
//     });
//     Button zeroFIRBtn = createStyledButton("Zero FIR", "#17a2b8");
//     zeroFIRBtn.setOnAction(e -> {
//       Alert alert = new Alert(Alert.AlertType.INFORMATION);
//       alert.setTitle("Zero FIR");
//       alert.setHeaderText(null);
//       alert.setContentText("Zero FIR:\n- Can be filed at any station\n- Transferred later to correct jurisdiction");
//       alert.showAndWait();
//     });

//     Button crossFIRBtn = createStyledButton("Cross FIR", "#ffc107", "#000");
//     crossFIRBtn.setOnAction(e -> {
//       Alert alert = new Alert(Alert.AlertType.INFORMATION);
//       alert.setTitle("Cross FIR");
//       alert.setHeaderText(null);
//       alert.setContentText(
//           "Cross FIR:\n" +
//               "- Filed by the opposing party\n" +
//               "- Same incident, but different narrative");
//       alert.showAndWait();
//     });
//     Button electronicFIRBtn = createStyledButton("Electronic FIR", "#6c757d");
//     electronicFIRBtn.setOnAction(e -> {
//       Alert alert = new Alert(Alert.AlertType.INFORMATION);
//       alert.setTitle("Electronic FIR");
//       alert.setHeaderText(null);
//       alert.setContentText(
//           "Electronic FIR:\n" +
//               "- FIR registered online\n" +
//               "- Useful for cybercrimes or remote complaints");
//       alert.showAndWait();
//     });

//     sidebar.getChildren().addAll(topBox, departmentLabel, cognizableBtn, zeroFIRBtn, crossFIRBtn, electronicFIRBtn);

//     TextField searchField = new TextField();
//     searchField.setPromptText("🔍 Search FIR...");
//     searchField.setPrefWidth(180);
//     searchField.setStyle("-fx-font-size: 14; -fx-background-radius: 8;");

//     Button clearBtn = new Button("✖");
//     clearBtn.setOnAction(e -> searchField.clear());
//     clearBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #555;");

//     Button searchBtn = new Button("Search");
//     searchBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");

//     Button cancelBtn = new Button("Cancel");
//     cancelBtn.setOnAction(e -> {
//       searchResultsList.setVisible(false); // hide FIR result
//     });

//     HBox searchBox = new HBox(5, searchField, clearBtn, searchBtn, cancelBtn);
//     searchBox.setAlignment(Pos.CENTER_LEFT);

//     searchResultsList.setPrefHeight(100);

//     searchBtn.setOnAction(e -> {
//       String query = searchField.getText().trim().toLowerCase();
//       List<String> results = dummyFIRList.stream()
//           .filter(fir -> fir.toLowerCase().contains(query))
//           .collect(Collectors.toList());
//       searchResultsList.getItems().clear();
//       if (!results.isEmpty()) {
//         searchResultsList.getItems().addAll(results);
//       } else {
//         searchResultsList.getItems().add("\uD83D\uDD0D Data not found");
//       }
//     });

//     Label statusLabel = new Label("Showing all FIRs");
//     statusLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
//     statusLabel.setTextFill(Color.DARKBLUE);

//     Button pendingBtn = new Button("Pending");
//     pendingBtn.setStyle("-fx-background-color: orange; -fx-text-fill: white;");
//     pendingBtn.setOnAction(e -> {
//       Alert alert = new Alert(Alert.AlertType.INFORMATION);
//       alert.setTitle("Pending Cases");
//       alert.setHeaderText(null);
//       alert.setContentText(
//           "Pending Cases:\n" +
//               "- Pending Cases:10\n" +
//               "- FIRs that are registered\n" +
//               "- Investigation is yet to begin or is incomplete");
//       alert.showAndWait();
//     });
//     Button resolvedBtn = new Button("Resolved");
//     resolvedBtn.setStyle("-fx-background-color: green; -fx-text-fill: white;");
//     resolvedBtn.setOnAction(e -> {
//       Alert alert = new Alert(Alert.AlertType.INFORMATION);
//       alert.setTitle("Resolved Cases");
//       alert.setHeaderText(null);
//       alert.setContentText(
//           "Resolved Cases:\n" +
//               "- Resolved Cases:15\n" +
//               "- Investigation completed\n" +
//               "- Final report submitted or case closed");
//       alert.showAndWait();
//     });
//     Button workingBtn = new Button("Working");
//     workingBtn.setStyle("-fx-background-color: blue; -fx-text-fill: white;");
//     workingBtn.setOnAction(e -> {
//       Alert alert = new Alert(Alert.AlertType.INFORMATION);
//       alert.setTitle("Working Cases");
//       alert.setHeaderText(null);
//       alert.setContentText(
//           "Working Cases:\n" +
//               "- Working Cases:20\n" +
//               "- Investigation is actively in progress\n" +
//               "- Evidence collection or witness questioning ongoing");
//       alert.showAndWait();
//     });

//     HBox statusBox = new HBox(10, pendingBtn, resolvedBtn, workingBtn);
//     statusBox.setAlignment(Pos.CENTER_LEFT);
//     statusBox.setPadding(new Insets(10, 0, 10, 0));

//     Button viewFIRBtn = new Button("View FIR");
//     Button uploadBtn = new Button("Upload Evidence");
//     Button downloadBtn = new Button("Download FIR Report");

//     viewFIRBtn.setStyle("-fx-background-color: #007bff; -fx-text-fill: white;");
//     uploadBtn.setStyle("-fx-background-color: #6610f2; -fx-text-fill: white;");
//     downloadBtn.setStyle("-fx-background-color: #20c997; -fx-text-fill: white;");

//     viewFIRBtn.setOnAction(e -> {
//       String selectedFIR = searchResultsList.getSelectionModel().getSelectedItem();
//       if (selectedFIR != null && !selectedFIR.equals("\uD83D\uDD0D Data not found")) {
//         Alert alert = new Alert(Alert.AlertType.INFORMATION);
//         alert.setTitle("FIR Details");
//         alert.setHeaderText("FIR Details");
//         alert.setContentText("Details for:\n" + selectedFIR + "\n\nThis is a sample FIR content.");
//         alert.showAndWait();
//       } else {
//         new Alert(Alert.AlertType.WARNING, "Please select a valid FIR.").showAndWait();
//       }
//     });

//     uploadBtn.setOnAction(e -> {
//       FileChooser fileChooser = new FileChooser();
//       fileChooser.setTitle("Select Evidence File");
//       File selectedFile = fileChooser.showOpenDialog(firStage);
//       if (selectedFile != null) {
//         new Alert(Alert.AlertType.INFORMATION, "File uploaded: " + selectedFile.getName()).showAndWait();
//       }
//     });

//     downloadBtn.setOnAction(e -> {
//       String selectedFIR = searchResultsList.getSelectionModel().getSelectedItem();
//       if (selectedFIR != null && !selectedFIR.equals("\uD83D\uDD0D Data not found")) {
//         FileChooser fileChooser = new FileChooser();
//         fileChooser.setTitle("Save FIR Report");
//         fileChooser.setInitialFileName("FIR_Report.txt");
//         File saveFile = fileChooser.showSaveDialog(firStage);
//         if (saveFile != null) {
//           try (PrintWriter writer = new PrintWriter(saveFile)) {
//             writer.println("FIR Report");
//             writer.println("==============");
//             writer.println("Details for: " + selectedFIR);
//             writer.println("\nEvidence and case details here...");
//             new Alert(Alert.AlertType.INFORMATION, "FIR Report downloaded.").showAndWait();
//           } catch (IOException ex) {
//             ex.printStackTrace();
//           }
//         }
//       } else {
//         new Alert(Alert.AlertType.WARNING, "Please select a FIR to download.").showAndWait();
//       }
//     });

//     HBox actionButtons = new HBox(10, viewFIRBtn, uploadBtn, downloadBtn);
//     actionButtons.setPadding(new Insets(10, 0, 10, 0));

//     CategoryAxis xAxis = new CategoryAxis();
//     NumberAxis yAxis = new NumberAxis();
//     BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
//     barChart.setTitle("FIR Statistics");
//     XYChart.Series<String, Number> dataSeries = new XYChart.Series<>();
//     dataSeries.setName("Cases");
//     dataSeries.getData().add(new XYChart.Data<>("Cognizable", 15));
//     dataSeries.getData().add(new XYChart.Data<>("Zero FIR", 8));
//     dataSeries.getData().add(new XYChart.Data<>("Cross", 5));
//     dataSeries.getData().add(new XYChart.Data<>("Electronic", 7));
//     barChart.getData().add(dataSeries);
//     barChart.setMinHeight(300);

//     VBox centerPane = new VBox(10, searchBox, searchResultsList, statusBox, actionButtons, barChart);
//     centerPane.setPadding(new Insets(20));
//     centerPane.setAlignment(Pos.TOP_CENTER);
//     centerPane.setPrefWidth(900);

//     BorderPane root = new BorderPane();
//     // BorderPane.setPadding(new Insets(10));
//     root.setLeft(sidebar);
//     root.setCenter(centerPane);

//     VBox vb = new VBox(root);
//     return vb;

//   }

//   private Button createStyledButton(String text, String bgColor) {
//     return createStyledButton(text, bgColor, "#fff");
//   }

//   private Button createStyledButton(String text, String bgColor, String textColor) {
//     Button btn = new Button(text);
//     btn.setStyle("-fx-background-color: " + bgColor + ";" +
//         "-fx-text-fill: " + textColor + ";" +
//         "-fx-background-radius: 8;" +
//         "-fx-padding: 8 16;" +
//         "-fx-font-size: 14px;");
//     btn.setMaxWidth(Double.MAX_VALUE);
//     return btn;
//   }
// }

package navigation.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FIR {

  Stage firStage;

  public void setFirStage(Stage firStage) {
    this.firStage = firStage;
  }

  public void setFirsScene(Scene firsScene) {
    this.firsScene = firsScene;
  }

  Scene firsScene;
  private List<String> dummyFIRList = Arrays.asList("FIR001-Cognizable-Reported theft in shivajiNagar",
      "FIR002-Child missing-Complaint filed at Railway Station", "FIR003-Neighbourhood dispute near Tilak road",
      "FIR004-Cyber Frund Reported via online portal", "FIR005-Assault case closed after settlement");
  private ListView<String> searchResultsList = new ListView<>();

  public VBox createfir(Runnable thread) {
    firStage.setTitle("FIR Registration Dashboard");

    // --- Navbar Creation ---
    HBox navbar = new HBox();
    navbar.setPadding(new Insets(10, 20, 10, 20)); // Padding around the navbar
    navbar.setAlignment(Pos.CENTER_LEFT); // Align content to the left
    navbar.setStyle("-fx-background-color: #2c3e50;"); // A distinct blue for the navbar

    Label navbarTitle = new Label("FIR Page");
    navbarTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
    navbarTitle.setTextFill(Color.WHITE);
    navbar.getChildren().add(navbarTitle);
    navbar.setAlignment(Pos.CENTER);
    // --- End Navbar Creation ---

    VBox sidebar = new VBox(25);
    sidebar.setPadding(new Insets(20));
    sidebar.setStyle("-fx-background-color: #2c3e50;");
    sidebar.setPrefWidth(250);
    Button backButton = new Button("← Back");
    backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
    backButton.setStyle(
        "-fx-background-color: transparent;" + // Make background transparent
            "-fx-border-color: #1a3e72;" + // Optional: Add a subtle white border for visibility
            "-fx-border-width: 1px;" + // Border width
            "-fx-border-radius: 6;" +
            "-fx-background-radius: 6;" +
            "-fx-padding: 4 10 4 10;" +
            "-fx-text-fill: white;" + // Crucial: Make text white for visibility on dark backgrounds
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);");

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
              "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 6, 0, 0, 2);" // More pronounced shadow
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
    HBox backBox = new HBox(backButton);
    backBox.setAlignment(Pos.TOP_LEFT);
    backBox.setPadding(new Insets(10, 0, 0, 10));

    Image firmImage = null;
    try {
      // Attempt to load the image. Adjust path if necessary based on your project
      // structure.
      firmImage = new Image(getClass().getResourceAsStream("/Assets/image/FIR.jpg"));
    } catch (Exception e) {
      System.err.println("Error loading FIR image: " + e.getMessage());
      // Optionally, load a placeholder or log the error
    }
    ImageView firmImageView = new ImageView(firmImage);
    firmImageView.setFitHeight(70);
    firmImageView.setFitWidth(70);

    VBox topSidebarContent = new VBox(10, backButton, firmImageView);
    topSidebarContent.setAlignment(Pos.CENTER);
    VBox.setMargin(topSidebarContent, new Insets(0, 0, 20, 0)); // Margin below this section

    Label departmentLabel = new Label("FIR Departments");
    departmentLabel.setTextFill(Color.WHITE);
    departmentLabel.setFont(Font.font(null, javafx.scene.text.FontWeight.BOLD, 14));

    Button cognizableBtn = createStyledButton("Cognizable", "#28a745");
    cognizableBtn.setOnAction(e -> {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setTitle("Cognizable FIR");
      alert.setHeaderText(null);
      alert.setContentText("Cognizable FIR:\n- Serious offences\n- Police can arrest without warrant");
      alert.showAndWait();
    });
    Button zeroFIRBtn = createStyledButton("Zero FIR", "#17a2b8");
    zeroFIRBtn.setOnAction(e -> {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setTitle("Zero FIR");
      alert.setHeaderText(null);
      alert.setContentText("Zero FIR:\n- Can be filed at any station\n- Transferred later to correct jurisdiction");
      alert.showAndWait();
    });

    Button crossFIRBtn = createStyledButton("Cross FIR", "#ffc107", "#000");
    crossFIRBtn.setOnAction(e -> {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setTitle("Cross FIR");
      alert.setHeaderText(null);
      alert.setContentText(
          "Cross FIR:\n" +
              "- Filed by the opposing party\n" +
              "- Same incident, but different narrative");
      alert.showAndWait();
    });
    Button electronicFIRBtn = createStyledButton("Electronic FIR", "#6c757d");
    electronicFIRBtn.setOnAction(e -> {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setTitle("Electronic FIR");
      alert.setHeaderText(null);
      alert.setContentText(
          "Electronic FIR:\n" +
              "- FIR registered online\n" +
              "- Useful for cybercrimes or remote complaints");
      alert.showAndWait();
    });

    sidebar.getChildren().addAll(topSidebarContent, departmentLabel, cognizableBtn, zeroFIRBtn, crossFIRBtn,
        electronicFIRBtn);

    TextField searchField = new TextField();
    searchField.setPromptText("🔍 Search FIR...");
    searchField.setPrefWidth(180);
    searchField.setStyle("-fx-font-size: 14; -fx-background-radius: 8;");

    Button clearBtn = new Button("✖");
    clearBtn.setOnAction(e -> searchField.clear());
    clearBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #555;");

    Button searchBtn = new Button("Search");
    searchBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");

    Button cancelBtn = new Button("Cancel");
    cancelBtn.setOnAction(e -> {
      searchResultsList.setVisible(false);
    });

    HBox searchBox = new HBox(5, searchField, clearBtn, searchBtn, cancelBtn);
    searchBox.setAlignment(Pos.CENTER_LEFT);

    searchResultsList.setPrefHeight(100);

    searchBtn.setOnAction(e -> {
      String query = searchField.getText().trim().toLowerCase();
      List<String> results = dummyFIRList.stream()
          .filter(fir -> fir.toLowerCase().contains(query))
          .collect(Collectors.toList());
      searchResultsList.getItems().clear();
      if (!results.isEmpty()) {
        searchResultsList.getItems().addAll(results);
      } else {
        searchResultsList.getItems().add("\uD83D\uDD0D Data not found");
      }
    });

    Label statusLabel = new Label("Showing all FIRs");
    statusLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
    statusLabel.setTextFill(Color.DARKBLUE);

    Button pendingBtn = new Button("Pending");
    pendingBtn.setStyle("-fx-background-color: orange; -fx-text-fill: white;");
    pendingBtn.setOnAction(e -> {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setTitle("Pending Cases");
      alert.setHeaderText(null);
      alert.setContentText(
          "Pending Cases:\n" +
              "- Pending Cases:10\n" +
              "- FIRs that are registered\n" +
              "- Investigation is yet to begin or is incomplete");
      alert.showAndWait();
    });
    Button resolvedBtn = new Button("Resolved");
    resolvedBtn.setStyle("-fx-background-color: green; -fx-text-fill: white;");
    resolvedBtn.setOnAction(e -> {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setTitle("Resolved Cases");
      alert.setHeaderText(null);
      alert.setContentText(
          "Resolved Cases:\n" +
              "- Resolved Cases:15\n" +
              "- Investigation completed\n" +
              "- Final report submitted or case closed");
      alert.showAndWait();
    });
    Button workingBtn = new Button("Working");
    workingBtn.setStyle("-fx-background-color: blue; -fx-text-fill: white;");
    workingBtn.setOnAction(e -> {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setTitle("Working Cases");
      alert.setHeaderText(null);
      alert.setContentText(
          "Working Cases:\n" +
              "- Working Cases:20\n" +
              "- Investigation is actively in progress\n" +
              "- Evidence collection or witness questioning ongoing");
      alert.showAndWait();
    });

    // HBox statusBox = new HBox(10, pendingBtn, resolvedBtn, workingBtn);
    // statusBox.setAlignment(Pos.CENTER_LEFT);
    // statusBox.setPadding(new Insets(10, 0, 10, 0));

    Button viewFIRBtn = new Button("View FIR");
    Button uploadBtn = new Button("Upload Evidence");
    Button downloadBtn = new Button("Download FIR Report");

    viewFIRBtn.setStyle("-fx-background-color: #007bff; -fx-text-fill: white;");
    uploadBtn.setStyle("-fx-background-color: #6610f2; -fx-text-fill: white;");
    downloadBtn.setStyle("-fx-background-color: #20c997; -fx-text-fill: white;");

    viewFIRBtn.setOnAction(e -> {
      String selectedFIR = searchResultsList.getSelectionModel().getSelectedItem();
      if (selectedFIR != null && !selectedFIR.equals("\uD83D\uDD0D Data not found")) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("FIR Details");
        alert.setHeaderText("FIR Details");
        alert.setContentText("Details for:\n" + selectedFIR + "\n\nThis is a sample FIR content.");
        alert.showAndWait();
      } else {
        new Alert(Alert.AlertType.WARNING, "Please select a valid FIR.").showAndWait();
      }
    });

    uploadBtn.setOnAction(e -> {
      FileChooser fileChooser = new FileChooser();
      fileChooser.setTitle("Select Evidence File");
      File selectedFile = fileChooser.showOpenDialog(firStage);
      if (selectedFile != null) {
        new Alert(Alert.AlertType.INFORMATION, "File uploaded: " + selectedFile.getName()).showAndWait();
      }
    });

    downloadBtn.setOnAction(e -> {
      String selectedFIR = searchResultsList.getSelectionModel().getSelectedItem();
      if (selectedFIR != null && !selectedFIR.equals("\uD83D\uDD0D Data not found")) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save FIR Report");
        fileChooser.setInitialFileName("FIR_Report.txt");
        File saveFile = fileChooser.showSaveDialog(firStage);
        if (saveFile != null) {
          try (PrintWriter writer = new PrintWriter(saveFile)) {
            writer.println("FIR Report");
            writer.println("==============");
            writer.println("Details for: " + selectedFIR);
            writer.println("\nEvidence and case details here...");
            new Alert(Alert.AlertType.INFORMATION, "FIR Report downloaded.").showAndWait();
          } catch (IOException ex) {
            ex.printStackTrace();
          }
        }
      } else {
        new Alert(Alert.AlertType.WARNING, "Please select a FIR to download.").showAndWait();
      }
    });

    HBox actionButtons = new HBox(10, viewFIRBtn, uploadBtn, downloadBtn);
    actionButtons.setPadding(new Insets(10, 0, 10, 0));

    CategoryAxis xAxis = new CategoryAxis();
    NumberAxis yAxis = new NumberAxis();
    BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
    barChart.setTitle("FIR Statistics");
    XYChart.Series<String, Number> dataSeries = new XYChart.Series<>();
    dataSeries.setName("Cases");
    dataSeries.getData().add(new XYChart.Data<>("Cognizable", 15));
    dataSeries.getData().add(new XYChart.Data<>("Zero FIR", 8));
    dataSeries.getData().add(new XYChart.Data<>("Cross", 5));
    dataSeries.getData().add(new XYChart.Data<>("Electronic", 7));
    barChart.getData().add(dataSeries);
    barChart.setMinHeight(300);

    VBox centerPane = new VBox(10, searchBox, searchResultsList, actionButtons, barChart);
    centerPane.setPadding(new Insets(20));
    centerPane.setAlignment(Pos.TOP_CENTER);
    centerPane.setPrefWidth(900);

    // --- Main layout (BorderPane) now holds Navbar at TOP, and the rest (sidebar +
    // centerPane) in CENTER ---
    BorderPane mainContentArea = new BorderPane();
    mainContentArea.setLeft(sidebar);
    mainContentArea.setCenter(centerPane);

    BorderPane root = new BorderPane();
    root.setTop(navbar); // Place the newly created navbar at the top
    root.setCenter(mainContentArea); // The rest of your content goes in the center

    VBox vb = new VBox(root);
    // Ensure the main layout expands to fill the VBox
    VBox.setVgrow(root, Priority.ALWAYS);
    return vb;
  }

  private Button createStyledButton(String text, String bgColor) {
    return createStyledButton(text, bgColor, "#fff");
  }

  private Button createStyledButton(String text, String bgColor, String textColor) {
    Button btn = new Button(text);
    btn.setStyle("-fx-background-color: " + bgColor + ";" +
        "-fx-text-fill: " + textColor + ";" +
        "-fx-background-radius: 8;" +
        "-fx-padding: 8 16;" +
        "-fx-font-size: 14px;");
    btn.setMaxWidth(Double.MAX_VALUE);
    return btn;
  }
}