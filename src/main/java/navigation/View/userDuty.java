package navigation.View;

import javafx.animation.FadeTransition;

// import javafx.collections.FXCollections;
// import javafx.collections.transformation.FilteredList;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.control.*;
// import javafx.scene.control.cell.PropertyValueFactory;
// import javafx.scene.layout.*;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.Stage;
// import javafx.scene.Scene;

// import java.util.ArrayList;
// import java.util.List;

// public class userDuty {

//   Stage setUserdutyStage;
//   Scene setUserdutyScene;

//   public void setSetUserdutyStage(Stage setUserdutyStage) {
//     this.setUserdutyStage = setUserdutyStage;
//   }

//   public void setSetUserdutyScene(Scene setUserdutyScene) {
//     this.setUserdutyScene = setUserdutyScene;
//   }

//   public StackPane createuserduty(Runnable thread) {

//     TableView<PoliceEntry> table = new TableView<>();
//     table.setStyle("-fx-font-size: 14px; -fx-table-cell-border-color: transparent;");
//     table.setStyle("-fx-alignment: CENTER; -fx-background-color: #f0f0f0;");

//     // Search bar
//     TextField searchField = new TextField();
//     searchField.setPromptText("Search police by name...");
//     searchField.setStyle("-fx-font-size: 14px; -fx-padding: 5px;");

//     Button searchButton = new Button("Search");
//     searchButton.setStyle("-fx-background-color: #007ACC; -fx-text-fill: white; -fx-font-size: 14px;");
//     Button resetButton = new Button("Reset");
//     resetButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;");

//     // Table columns
//     TableColumn<PoliceEntry, String> nameCol = new TableColumn<>("Police Name");
//     TableColumn<PoliceEntry, String> dutyCol = new TableColumn<>("Assigned Duty");
//     TableColumn<PoliceEntry, String> shiftCol = new TableColumn<>("Shift");
//     TableColumn<PoliceEntry, String> dateCol = new TableColumn<>("Date");
//     TableColumn<PoliceEntry, String> timeCol = new TableColumn<>("Time");
//     TableColumn<PoliceEntry, String> placeCol = new TableColumn<>("Place");

//     nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
//     dutyCol.setCellValueFactory(new PropertyValueFactory<>("duty"));
//     shiftCol.setCellValueFactory(new PropertyValueFactory<>("shift"));
//     dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
//     timeCol.setCellValueFactory(new PropertyValueFactory<>("time"));
//     placeCol.setCellValueFactory(new PropertyValueFactory<>("place"));

//     // Set preferred widths for better readability
//     nameCol.setPrefWidth(100);
//     dutyCol.setPrefWidth(130);
//     shiftCol.setPrefWidth(50);
//     dateCol.setPrefWidth(80);
//     timeCol.setPrefWidth(80);
//     placeCol.setPrefWidth(120);

//     table.setStyle("-fx-font-size: 15px;");
//     // ******* FIX: Add columns to the table *******
//     table.getColumns().addAll(nameCol, dutyCol, shiftCol, dateCol, timeCol, placeCol);
//     // table.getColumns().remove(6);
//     table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

//     // Hardcoded data
//     List<PoliceEntry> data = new ArrayList<>();
//     data.add(new PoliceEntry("Raj Singh", "Traffic Control", "Morning", "23/07/2025", "8:00 AM", "Sector 9"));
//     data.add(new PoliceEntry("Amit Joshi", "Patrolling", "Night", "23/07/2025", "10:00 PM", "Zone 5"));
//     data.add(new PoliceEntry("Sunita Kale", "Surveillance", "Evening", "23/07/2025", "6:00 PM", "Mall Area"));
//     data.add(new PoliceEntry("Ravi Patil", "Checkpost", "Morning", "23/07/2025", "7:00 AM", "Border Outpost"));
//     data.add(new PoliceEntry("Deepa Deshmukh", "VIP Duty", "Afternoon", "23/07/2025", "2:00 PM", "Govt Office"));
//     data.add(new PoliceEntry("Mahesh Kulkarni", "Cyber Crime", "Evening", "23/07/2025", "5:30 PM", "Tech Park"));
//     data.add(new PoliceEntry("Sneha More", "Public Safety", "Morning", "23/07/2025", "9:00 AM", "Metro Station"));
//     data.add(new PoliceEntry("Nikhil Wagh", "Crime Unit", "Night", "23/07/2025", "11:00 PM", "Downtown"));

//     FilteredList<PoliceEntry> filteredData = new FilteredList<>(FXCollections.observableArrayList(data), p -> true);
//     table.setItems(filteredData);

//     // Search actions
//     searchButton.setOnAction(e -> {
//       String term = searchField.getText().toLowerCase();
//       filteredData.setPredicate(entry -> entry.getName().toLowerCase().contains(term));
//     });

//     resetButton.setOnAction(e -> {
//       searchField.clear();
//       filteredData.setPredicate(p -> true);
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

//     // Layout
//     HBox searchBox = new HBox(10, searchField, searchButton, resetButton);
//     searchBox.setAlignment(Pos.CENTER);
//     searchBox.setPadding(new Insets(10));
//     HBox hb2 = new HBox(backButton);
//     hb2.setAlignment(Pos.TOP_LEFT);
//     hb2.setPadding(new Insets(30, 0, 0, 30));
//     VBox layout = new VBox(20, searchBox, table, backButton);
//     layout.setPadding(new Insets(10));
//     layout.setAlignment(Pos.CENTER);
//     backButton.setOnAction(e -> {
//       thread.run();
//     });

//     StackPane stackPane = new StackPane(layout);
//     stackPane.setStyle("-fx-background-color: #0a192f;");
//     return stackPane;
//   }

//   // Inner class for table data
//   public static class PoliceEntry {
//     private final String name, duty, shift, date, time, place;

//     public PoliceEntry(String name, String duty, String shift, String date, String time, String place) {
//       this.name = name;
//       this.duty = duty;
//       this.shift = shift;
//       this.date = date;
//       this.time = time;
//       this.place = place;
//     }

//     public String getName() {
//       return name;
//     }

//     public String getDuty() {
//       return duty;
//     }

//     public String getShift() {
//       return shift;
//     }

//     public String getDate() {
//       return date;
//     }

//     public String getTime() {
//       return time;
//     }

//     public String getPlace() {
//       return place;
//     }
//   }
// }import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class userDuty {

  // Image paths (in a real app, these would be proper resource paths)
  private final String[] vehicleImages = {
      "Assets/image/humvee1.jpeg", // Humvee
      "Assets/image/militarytruack1.jpeg", // Truck
      "Assets/image/scorpio.jpg", // APC
      "Assets/image/gypsy.jpg",
      "Assets/image/bolero.jpg", // APC
      "Assets/image/dodge.jpeg", // Motorcycle
  };

  Stage setUserdutyStage;
  Scene setUserdutyScene;

  public void setSetUserdutyStage(Stage setUserdutyStage) {
    this.setUserdutyStage = setUserdutyStage;
  }

  public void setSetUserdutyScene(Scene setUserdutyScene) {
    this.setUserdutyScene = setUserdutyScene;
  }

  public StackPane createuserduty(Runnable thread) {
    // Main container with military-themed gradient
    BorderPane root = new BorderPane();
    root.setStyle("-fx-background-color: linear-gradient(to bottom right, #0a1a2a, #1a3a5a);");

    // Header with Yoddha Connect branding
    HBox header = createHeader();
    root.setTop(header);

    // Content area
    StackPane contentPane = new StackPane();
    contentPane.setPadding(new Insets(20));

    // Create modules
    VBox weaponModule = createWeaponModule();
    VBox dutyModule = createDutyModule();
    VBox vehicleModule = createVehicleModule();

    // Initially show weapon module
    contentPane.getChildren().add(weaponModule);

    Button backButton = new Button("← Back");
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
    backButton.setAlignment(Pos.BOTTOM_LEFT);
    // Navigation tabs
    // VBox vb = new VBox(backButton);
    HBox navTabs = createNavigationTabs(contentPane, weaponModule, dutyModule, vehicleModule);
    root.setCenter(contentPane);
    // root.setBottom(navTabs);
    HBox bottomBox = new HBox();
    bottomBox.setPadding(new Insets(10, 20, 10, 20)); // Add some padding
    bottomBox.setAlignment(Pos.CENTER_LEFT); // Align the content to the left
    bottomBox.getChildren().add(backButton);

    // NEW: Add the navigation tabs and the back button to the bottom of the
    // BorderPane
    VBox bottomContainer = new VBox();
    bottomContainer.getChildren().addAll(navTabs, bottomBox);
    root.setBottom(bottomContainer);

    // Scene setup
    return new StackPane(root);
    // Scene setup

    // Scene scene = new Scene(root, 1000, 700);
    // StackPane sp = new StackPane(root, backButton);
    // return sp;
  }

  private HBox createHeader() {
    HBox header = new HBox(15);
    header.setAlignment(Pos.CENTER_LEFT);
    header.setPadding(new Insets(15, 25, 15, 25));
    header.setStyle("-fx-background-color: #081420; -fx-border-color: #1a3a5a; -fx-border-width: 0 0 2 0;");

    // // Logo placeholder (in real app, use proper logo)
    // Rectangle logoPlaceholder = new Rectangle(50, 50);
    // logoPlaceholder.setArcWidth(10);
    // logoPlaceholder.setArcHeight(10);
    // logoPlaceholder.setFill(new LinearGradient(0, 0, 1, 1, true,
    // CycleMethod.NO_CYCLE,
    // new Stop(0, Color.web("#4a6b8a")), new Stop(1, Color.web("#1a3a5a"))));
    // logoPlaceholder.setEffect(new DropShadow(10, Color.BLACK));

    // StackPane logo = new StackPane(logoPlaceholder);

    // Title and subtitle
    VBox titles = new VBox(3);
    Text title = new Text("YODDHA CONNECT");
    title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
    title.setFill(Color.WHITE);

    titles.getChildren().addAll(title);

    // Spacer to push version to right
    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

    // // Version label
    // Text version = new Text("v2.1.0");
    // version.setFont(Font.font("Arial", FontWeight.LIGHT, 12));
    // version.setFill(Color.web("#708090"));

    header.getChildren().addAll(titles, spacer);
    return header;
  }

  private HBox createNavigationTabs(StackPane contentPane, VBox weaponModule, VBox dutyModule, VBox vehicleModule) {
    HBox navTabs = new HBox(5);
    navTabs.setAlignment(Pos.CENTER);
    navTabs.setPadding(new Insets(10, 20, 20, 20));
    // navTabs.setStyle("-fx-background-color: #081420;");

    Button weaponBtn = createNavButton("WEAPON SYSTEMS", "#8e44ad");
    Button dutyBtn = createNavButton("DUTY ROSTER", "#3498db");
    Button vehicleBtn = createNavButton("VEHICLE FLEET", "#e67e22");

    // Button actions with animations
    weaponBtn.setOnAction(e -> switchModule(contentPane, weaponModule));
    dutyBtn.setOnAction(e -> switchModule(contentPane, dutyModule));
    vehicleBtn.setOnAction(e -> switchModule(contentPane, vehicleModule));

    navTabs.getChildren().addAll(weaponBtn, dutyBtn, vehicleBtn);
    return navTabs;
  }

  private Button createNavButton(String text, String color) {
    Button btn = new Button(text);
    btn.setStyle("-fx-background-color: " + color + "; " +
        "-fx-text-fill: white; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 14px; " +
        "-fx-padding: 12 25; " +
        "-fx-background-radius: 5;");

    // Hover effect with animation
    ScaleTransition scaleIn = new ScaleTransition(Duration.millis(100), btn);
    scaleIn.setToX(1.05);
    scaleIn.setToY(1.05);

    ScaleTransition scaleOut = new ScaleTransition(Duration.millis(100), btn);
    scaleOut.setToX(1.0);
    scaleOut.setToY(1.0);

    btn.setOnMouseEntered(e -> {
      btn.setStyle("-fx-background-color: derive(" + color + ", 20%); " +
          "-fx-text-fill: white; " +
          "-fx-font-weight: bold; " +
          "-fx-font-size: 14px; " +
          "-fx-padding: 12 25; " +
          "-fx-background-radius: 5;");
      scaleIn.play();
    });

    btn.setOnMouseExited(e -> {
      btn.setStyle("-fx-background-color: " + color + "; " +
          "-fx-text-fill: white; " +
          "-fx-font-weight: bold; " +
          "-fx-font-size: 14px; " +
          "-fx-padding: 12 25; " +
          "-fx-background-radius: 5;");
      scaleOut.play();
    });

    return btn;
  }

  private void switchModule(StackPane contentPane, VBox newModule) {
    // Fade out current content
    if (!contentPane.getChildren().isEmpty()) {
      FadeTransition fadeOut = new FadeTransition(Duration.millis(200), contentPane.getChildren().get(0));
      fadeOut.setFromValue(1.0);
      fadeOut.setToValue(0.0);
      fadeOut.setOnFinished(e -> {
        contentPane.getChildren().clear();
        contentPane.getChildren().add(newModule);
        // Fade in new content
        FadeTransition fadeIn = new FadeTransition(Duration.millis(200), newModule);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();
      });
      fadeOut.play();
    } else {
      contentPane.getChildren().add(newModule);
    }
  }

  private VBox createWeaponModule() {
    VBox weaponBox = new VBox(20);
    weaponBox.setAlignment(Pos.TOP_CENTER);
    weaponBox.setPadding(new Insets(20));
    weaponBox.setStyle(
        "-fx-background-color: rgba(10, 25, 40, 0.8); -fx-background-radius: 10; -fx-border-color: #1a3a5a; -fx-border-radius: 10; -fx-border-width: 1;");
    applyHoverEffect(weaponBox);

    Label title = new Label("WEAPON SYSTEMS INVENTORY");
    title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
    title.setTextFill(Color.WHITE);
    title.setStyle("-fx-border-color: #8e44ad; -fx-border-width: 0 0 2 0; -fx-padding: 0 0 5 0;");

    // Weapon table
    TableView<Weapon> weaponTable = new TableView<>();
    weaponTable.setStyle("-fx-background-color: transparent; -fx-border-color: #1a3a5a; -fx-border-radius: 15;");
    weaponTable.setPlaceholder(new Label("No weapon data available"));
    weaponTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

    // Columns
    TableColumn<Weapon, String> typeCol = new TableColumn<>("Type");
    typeCol.setCellValueFactory(cellData -> cellData.getValue().typeProperty());
    typeCol.setStyle("-fx-alignment: CENTER_LEFT;");

    TableColumn<Weapon, String> serialCol = new TableColumn<>("Serial No");
    serialCol.setCellValueFactory(cellData -> cellData.getValue().serialProperty());

    TableColumn<Weapon, String> statusCol = new TableColumn<>("Status");
    statusCol.setCellValueFactory(cellData -> cellData.getValue().statusProperty());

    TableColumn<Weapon, String> assignedCol = new TableColumn<>("Assigned To");
    assignedCol.setCellValueFactory(cellData -> cellData.getValue().assignedToProperty());

    weaponTable.getColumns().addAll(typeCol, serialCol, statusCol, assignedCol);
    weaponTable.setPrefHeight(350);

    // Style columns
    for (TableColumn<?, ?> col : weaponTable.getColumns()) {
      col.setStyle("-fx-alignment: CENTER; -fx-font-size: 17px;");
      // col.setResizable(false);
    }

    // Sample data
    weaponTable.getItems().addAll(
        new Weapon("Assault Rifle", "AR-2023-001", "Available", "Unassigned"),
        new Weapon("Sniper Rifle", "SR-2023-005", "In Service", "Unit Alpha"),
        new Weapon("Machine Gun", "MG-2023-012", "Available", "Unassigned"),
        new Weapon("Pistol", "P-2023-023", "Assigned", "Capt. Sharma"),
        new Weapon("Grenade Launcher", "GL-2023-008", "Maintenance", "Armory"));

    // // Controls
    // HBox controls = new HBox(15);
    // controls.setAlignment(Pos.CENTER);

    // Button addBtn = createControlButton("ADD WEAPON", "#27ae60");
    // Button serviceBtn = createControlButton("REQUEST SERVICE", "#f39c12");
    // Button assignBtn = createControlButton("ASSIGN WEAPON", "#3498db");

    // controls.getChildren().addAll(addBtn, serviceBtn, assignBtn);

    weaponBox.getChildren().addAll(title, weaponTable);
    return weaponBox;
  }

  private VBox createDutyModule() {
    VBox dutyBox = new VBox(20);
    dutyBox.setAlignment(Pos.TOP_CENTER);
    dutyBox.setPadding(new Insets(20));
    dutyBox.setStyle(
        "-fx-background-color: rgba(10, 25, 40, 0.8); -fx-background-radius: 10;-fx-border-color: #1a3a5a; -fx-border-radius: 10; -fx-border-width: 1;");
    applyHoverEffect(dutyBox);

    Label title = new Label("DUTY ROSTER MANAGEMENT");
    title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
    title.setTextFill(Color.WHITE);
    title.setStyle("-fx-border-color: #3498db; -fx-border-width: 0 0 2 0; -fx-padding: 0 0 5 0;");

    // Calendar and filters
    HBox filterBox = new HBox(15);
    filterBox.setAlignment(Pos.CENTER);

    // DatePicker datePicker = new DatePicker();
    // datePicker
    // .setStyle("-fx-font-size: 14; -fx-background-color: #0a1a2a; -fx-text-fill:
    // white; -fx-border-color: #1a3a5a;");

    // ComboBox<String> unitFilter = new ComboBox<>();
    // unitFilter.getItems().addAll("All Units", "Alpha Team", "Bravo Team",
    // "Charlie Team", "Delta Team");
    // unitFilter.setValue("All Units");
    // unitFilter
    // .setStyle("-fx-font-size: 14; -fx-background-color: #0a1a2a; -fx-text-fill:
    // white; -fx-border-color: #1a3a5a;");

    // filterBox.getChildren().addAll(
    // new Label("Date:"), datePicker,
    // new Label("Unit:"), unitFilter);

    // Duty assignments list
    ListView<DutyAssignment> dutyList = new ListView<>();
    dutyList.setStyle("-fx-background-color: transparent;x-border-color: #ffffffff; -fx-border-radius: 5;");
    dutyList.setCellFactory(param -> new ListCell<DutyAssignment>() {
      @Override
      protected void updateItem(DutyAssignment item, boolean empty) {
        super.updateItem(item, empty);
        if (empty || item == null) {
          setText(null);
          setStyle("-fx-background-color: transparent;");
        } else {
          setText(item.toString());
          setStyle(
              "-fx-background-color: #0a1a2a; -fx-border-color: #1a3a5a; -fx-border-width:0 0 1 0; -fx-padding: 10; font-size:25px");
          setFont(Font.font("Arial", 14));
          setTextFill(Color.WHITE);
        }
      }
    });

    dutyList.setPrefHeight(300);

    // Sample data
    dutyList.getItems().addAll(
        new DutyAssignment("Patrolling", "9.00", "Mr.Ajit Kumar", "2025-08-06", "Night"),
        new DutyAssignment("Emergency Response", "4.00", "Mrs.Rani", "2025-08-05", "Morning"),
        new DutyAssignment("Investigation", "1.00", "Mrs.Sunil Varma", "2025-08-05", "Evening"),
        new DutyAssignment("Investigation", "5.00", "Rahul Shrma", "2025-08-05", "Evening"),
        new DutyAssignment("Investigation", "5.00", "Rakesh Shrma", "2025-08-05", "Night"),
        new DutyAssignment("Traffic Control", "5.00", "dhanashri", "2025-07-29", "Morning"),
        new DutyAssignment("Patroling", "3.00", "Sayali", "2025-08-01", "Evening"),
        new DutyAssignment("Investigation", "2.00", "Raj Varma", "2025-06-18", "Morning"),
        new DutyAssignment("Traffic Control", "2.00", "Rahul Shrma", "2025-07-09", "Morning"));

    // Controls
    // HBox controls = new HBox(15);
    // controls.setAlignment(Pos.CENTER);

    // Button assignBtn = createControlButton("ASSIGN DUTY", "#3498db");
    // Button swapBtn = createControlButton("REQUEST SWAP", "#e74c3c");
    // Button reportBtn = createControlButton("GENERATE REPORT", "#2ecc71");

    // controls.getChildren().addAll(assignBtn, swapBtn, reportBtn);

    dutyBox.getChildren().addAll(title, filterBox, dutyList);
    return dutyBox;
  }

  private VBox createVehicleModule() {
    VBox vehicleBox = new VBox(20);
    vehicleBox.setAlignment(Pos.TOP_CENTER);
    vehicleBox.setPadding(new Insets(20));
    vehicleBox.setStyle(
        "-fx-background-color: rgba(10, 25, 40, 0.8); -fx-background-radius: 10; -fx-border-color: #1a3a5a; -fx-border-radius: 10; -fx-border-width: 1;");
    applyHoverEffect(vehicleBox);

    Label title = new Label("VEHICLE FLEET STATUS");
    title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
    title.setTextFill(Color.WHITE);
    title.setStyle("-fx-border-color: #e67e22; -fx-border-width: 0 0 2 0; -fx-padding: 0 0 5 0;");

    // Vehicle status grid
    GridPane vehicleGrid = new GridPane();
    vehicleGrid.setHgap(50);
    vehicleGrid.setVgap(35);
    vehicleGrid.setPadding(new Insets(10));
    vehicleGrid.setAlignment(Pos.CENTER);

    // Add vehicle cards
    addVehicleCard(vehicleGrid, 0, 0, "Humvee", "V-1234", "Available", "#2ecc71", vehicleImages[0]);
    addVehicleCard(vehicleGrid, 1, 0, "Military Truck", "V-5678", "In Maintenance", "#e74c3c", vehicleImages[1]);
    addVehicleCard(vehicleGrid, 2, 0, "Scorpio", "V-9012", "Assigned", "#f39c12", vehicleImages[2]);
    addVehicleCard(vehicleGrid, 0, 1, "Gypsy", "V-3456", "Available", "#f39c12", vehicleImages[3]);
    addVehicleCard(vehicleGrid, 1, 1, "Bolero", "V-1234", "Available", "#2ecc71", vehicleImages[4]);
    addVehicleCard(vehicleGrid, 2, 1, "Dodge", "V-5678", "In Maintenance", "#e74c3c", vehicleImages[5]);

    // // Controls
    // HBox controls = new HBox(15);
    // controls.setAlignment(Pos.CENTER);

    // Button dispatchBtn = createControlButton("DISPATCH VEHICLE", "#3498db");
    // Button serviceBtn = createControlButton("REQUEST SERVICE", "#e74c3c");
    // Button historyBtn = createControlButton("VIEW HISTORY", "#9b59b6");

    // controls.getChildren().addAll(dispatchBtn, serviceBtn, historyBtn);

    vehicleBox.getChildren().addAll(title, vehicleGrid);
    return vehicleBox;
  }

  private void addVehicleCard(GridPane grid, int col, int row, String type, String id, String status, String color,
      String imageUrl) {
    VBox card = new VBox(25);
    card.setAlignment(Pos.CENTER);
    card.setPadding(new Insets(15));
    card.setStyle(String.format("-fx-background-color: %s; -fx-background-radius: 8;", color));
    card.setEffect(new DropShadow(5, Color.BLACK));

    // Vehicle image
    ImageView imageView = new ImageView(new Image(imageUrl, true));
    imageView.setFitWidth(180);
    imageView.setFitHeight(100);
    imageView.setPreserveRatio(true);

    // Vehicle info
    Label typeLabel = new Label(type);
    typeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
    typeLabel.setTextFill(Color.WHITE);

    Label idLabel = new Label("ID: " + id);
    idLabel.setFont(Font.font("Arial", 14));
    idLabel.setTextFill(Color.WHITE);

    Label statusLabel = new Label(status);
    statusLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
    statusLabel.setTextFill(Color.WHITE);

    card.getChildren().addAll(imageView, typeLabel, idLabel, statusLabel);
    grid.add(card, col, row);

    // Add hover effect with animation
    ScaleTransition scaleIn = new ScaleTransition(Duration.millis(100), card);
    scaleIn.setToX(1.05);
    scaleIn.setToY(1.05);

    ScaleTransition scaleOut = new ScaleTransition(Duration.millis(100), card);
    scaleOut.setToX(1.0);
    scaleOut.setToY(1.0);

    card.setOnMouseEntered(e -> {
      card.setEffect(new DropShadow(15, Color.BLACK));
      scaleIn.play();
    });
    card.setOnMouseExited(e -> {
      card.setEffect(new DropShadow(5, Color.BLACK));
      scaleOut.play();
    });
  }

  private Button createControlButton(String text, String color) {
    Button btn = new Button(text);
    btn.setStyle("-fx-background-color: " + color + "; " +
        "-fx-text-fill: white; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 13px; " +
        "-fx-padding: 10 20; " +
        "-fx-background-radius: 5;");

    // Hover effect
    btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: derive(" + color + ", 20%); " +
        "-fx-text-fill: white; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 13px; " +
        "-fx-padding: 10 20; " +
        "-fx-background-radius: 5;"));

    btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color + "; " +
        "-fx-text-fill: white; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 13px; " +
        "-fx-padding: 10 20; " +
        "-fx-background-radius: 5;"));

    return btn;
  }

  private void applyHoverEffect(VBox box) {
    ScaleTransition scaleIn = new ScaleTransition(Duration.millis(100), box);
    scaleIn.setToX(1.01);
    scaleIn.setToY(1.01);

    ScaleTransition scaleOut = new ScaleTransition(Duration.millis(100), box);
    scaleOut.setToX(1.0);
    scaleOut.setToY(1.0);

    box.setOnMouseEntered(e -> scaleIn.play());
    box.setOnMouseExited(e -> scaleOut.play());
  }

  // Data model classes
  public static class Weapon {
    private final String type;
    private final String serial;
    private final String status;
    private final String assignedTo;

    public Weapon(String type, String serial, String status, String assignedTo) {
      this.type = type;
      this.serial = serial;
      this.status = status;
      this.assignedTo = assignedTo;
    }

    public String getType() {
      return type;
    }

    public String getSerial() {
      return serial;
    }

    public String getStatus() {
      return status;
    }

    public String getAssignedTo() {
      return assignedTo;
    }

    // Property methods for table binding
    public StringProperty typeProperty() {
      return new SimpleStringProperty(type);
    }

    public StringProperty serialProperty() {
      return new SimpleStringProperty(serial);
    }

    public StringProperty statusProperty() {
      return new SimpleStringProperty(status);
    }

    public StringProperty assignedToProperty() {
      return new SimpleStringProperty(assignedTo);
    }
  }

  public static class DutyAssignment {
    private final String unit;
    private final String duty;
    private final String time;
    private final String Shift;
    private final String date1;

    public DutyAssignment(String unit, String duty, String time, String date1, String Shift) {
      this.unit = unit;
      this.duty = duty;
      this.time = time;
      this.date1 = date1;
      this.Shift = Shift;
    }

    @Override
    public String toString() {
      return String.format("%s  -  %s  -  %s  -  %s  -  %s ", time, date1, duty, unit, Shift);
    }
  }
}