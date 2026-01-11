package navigation.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class service {

  Scene servicesScene;
  Stage serviceStage;

  public void setServicesScene(Scene servicesScene) {
    this.servicesScene = servicesScene;
  }

  public void setServiceStage(Stage serviceStage) {
    this.serviceStage = serviceStage;
  }

  public Parent createService(Runnable thread) {
    // Main container
    VBox mainContainer = new VBox(20);
    mainContainer.setAlignment(Pos.TOP_CENTER);
    mainContainer.setPadding(new Insets(20));
    mainContainer.setBackground(new Background(new BackgroundFill(
        Color.web("#acd2f3ff"), CornerRadii.EMPTY, Insets.EMPTY)));

    // Header
    Label headerLabel = new Label("Services We Provide in YoddhaConnect");
    headerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
    headerLabel.setTextFill(Color.web("#1a3e72"));
    headerLabel.setStyle("-fx-drop-shadow: black");

    // Add some police icon (you can replace with your actual image)
    ImageView policeIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/2702/2702634.png"));
    policeIcon.setFitHeight(40);
    policeIcon.setFitWidth(40);

    HBox headerBox = new HBox(10, policeIcon, headerLabel);
    headerBox.setAlignment(Pos.CENTER);

    // Scrollable content area
    VBox contentBox = new VBox(20);
    contentBox.setPadding(new Insets(10));

    // Create service cards
    contentBox.getChildren().addAll(
        createServiceCard("Patrol Duty",
            "24/7 police patrols across the city to ensure public safety and quick response to incidents.",
            "https://cdn-icons-png.flaticon.com/512/1995/1995450.png"),
        createServiceCard("FIR Registration",
            "File First Information Reports (FIR) online or at any police station. Track your FIR status in real-time.",
            "https://cdn-icons-png.flaticon.com/512/1570/1570887.png"),
        createServiceCard("Officer Training",
            "Specialized training programs for police personnel covering law, technology, and community relations.",
            "https://cdn-icons-png.flaticon.com/512/4052/4052984.png"),
        createServiceCard("Emergency Response",
            "Dedicated emergency response teams with rapid deployment for critical situations.",
            "https://cdn-icons-png.flaticon.com/512/3273/3273065.png"),

        createServiceCard("Location searching", "Special modem in which we can search for a specific location",
            "https://cdn-icons-png.flaticon.com/512/2936/2936886.png")
    // createServiceCard("Traffic Management", "Smart traffic control systems and
    // enforcement to ensure road safety and reduce congestion.",
    // "https://cdn-icons-png.flaticon.com/512/3069/3069172.png"),
    );

    ScrollPane scrollPane = new ScrollPane(contentBox);
    scrollPane.setFitToWidth(true);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
    contentBox.setAlignment(Pos.CENTER);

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
            "-fx-text-fill: black;" + // Crucial: Make text white for visibility on dark backgrounds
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
              "-fx-text-fill: black;" +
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
              "-fx-text-fill: black;" +
              "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);" // Revert shadow
      );
    });

    backButton.setOnAction(e -> {
      thread.run();
    });

    HBox hb = new HBox(backButton);
    hb.setAlignment(Pos.TOP_LEFT);
    mainContainer.getChildren().addAll(hb, headerBox, scrollPane);

    VBox vb = new VBox(mainContainer);
    return vb;
  }

  private HBox createServiceCard(String title, String description, String iconUrl) {
    // Card container
    HBox card = new HBox(20);
    card.setAlignment(Pos.CENTER_LEFT);
    card.setPadding(new Insets(20));
    card.setMaxWidth(800);

    // Card styling with semi-transparent blue background
    card.setBackground(new Background(new BackgroundFill(
        Color.rgb(26, 62, 114, 0.7), new CornerRadii(10), Insets.EMPTY)));
    card.setBorder(new Border(new BorderStroke(
        Color.web("#1a3e72"), BorderStrokeStyle.SOLID, new CornerRadii(10),
        new BorderWidths(2))));

    // Add shadow effect
    DropShadow shadow = new DropShadow();
    shadow.setColor(Color.rgb(0, 0, 0, 0.3));
    shadow.setRadius(10);
    shadow.setOffsetX(3);
    shadow.setOffsetY(3);
    card.setEffect(shadow);

    // Service icon
    ImageView icon = new ImageView(new Image(iconUrl));
    icon.setFitHeight(60);
    icon.setFitWidth(60);

    // Text content
    VBox textContent = new VBox(8);

    Label titleLabel = new Label(title);
    titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
    titleLabel.setTextFill(Color.BLACK);

    Label descLabel = new Label(description);
    descLabel.setFont(Font.font("Arial", 14));
    descLabel.setTextFill(Color.rgb(255, 255, 255, 0.9));
    descLabel.setWrapText(true);
    descLabel.setMaxWidth(650);

    textContent.getChildren().addAll(titleLabel, descLabel);

    card.getChildren().addAll(icon, textContent);

    // Hover effect
    card.setOnMouseEntered(e -> {
      card.setBackground(new Background(new BackgroundFill(
          Color.rgb(26, 62, 114, 0.9), new CornerRadii(10), Insets.EMPTY)));
      card.setTranslateY(-2);
    });

    card.setOnMouseExited(e -> {
      card.setBackground(new Background(new BackgroundFill(
          Color.rgb(26, 62, 114, 0.7), new CornerRadii(10), Insets.EMPTY)));
      card.setTranslateY(0);
    });

    return card;
  }
}