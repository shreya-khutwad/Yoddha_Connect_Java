
// package navigation.View;

// import javafx.animation.ScaleTransition;
// import javafx.animation.TranslateTransition;
// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.effect.Glow;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.scene.text.TextFlow;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class trainingWindow {

//   Stage traininStage;
//   Scene trainingScene;

//   public void setTraininStage(Stage traininStage) {
//     this.traininStage = traininStage;
//   }

//   public void setTrainingScene(Scene trainingScene) {
//     this.trainingScene = trainingScene;
//   }

//   public VBox showTrainingInfo(Runnable thread) {
//     // --- Main Layout Container ---
//     BorderPane root = new BorderPane();
//     root.setPadding(new Insets(20));
//     root.setStyle("-fx-background-color: #e0e0e0;"); // Light gray background

//     // --- Top Information Section ---
//     VBox topInfoSection = createTopInfoSection();
//     root.setTop(topInfoSection);
//     BorderPane.setMargin(topInfoSection, new Insets(0, 0, 20, 0));

//     // --- Types of Police Training Section ---
//     VBox trainingTypesSection = createTrainingTypesSection();
//     root.setCenter(trainingTypesSection);

//     VBox vb = new VBox(root);
//     return vb;
//   }

//   private VBox createTopInfoSection() {
//     VBox topSection = new VBox(15);
//     topSection.setPadding(new Insets(25));
//     topSection.setAlignment(Pos.CENTER);
//     topSection.setStyle("-fx-background-color: #3f51b5; " +
//         "-fx-background-radius: 12px;");

//     DropShadow dropShadow = new DropShadow();
//     dropShadow.setColor(Color.gray(0.2, 0.7));
//     dropShadow.setRadius(15);
//     dropShadow.setOffsetX(5);
//     dropShadow.setOffsetY(5);
//     topSection.setEffect(dropShadow);

//     Label title = new Label("Police Training Details");
//     title.setFont(Font.font("Arial", FontWeight.BOLD, 30));
//     title.setTextFill(Color.WHITE);

//     TextFlow dateFlow = createTextFlow("Date & Time: ", "15-Aug-2025, 07:00 AM");
//     TextFlow durationFlow = createTextFlow("Duration: ", "8 Hours Daily");
//     TextFlow trainerFlow = createTextFlow("Trainer: ", "Mr.Romam Cadre, Police Academy");
//     TextFlow locationFlow = createTextFlow("Location: ", "National Police Academy, Hyderabad");

//     topSection.getChildren().addAll(title, dateFlow, durationFlow, trainerFlow, locationFlow);

//     return topSection;
//   }

//   private TextFlow createTextFlow(String boldPrefix, String text) {
//     Text prefix = new Text(boldPrefix);
//     prefix.setFont(Font.font("Arial", FontWeight.BOLD, 18));
//     prefix.setFill(Color.WHITE);

//     Text value = new Text(text);
//     value.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
//     value.setFill(Color.WHITE);

//     TextFlow textFlow = new TextFlow(prefix, value);
//     return textFlow;
//   }

//   private VBox createTrainingTypesSection() {
//     VBox mainSection = new VBox(40);
//     mainSection.setPadding(new Insets(10, 0, 0, 0));
//     mainSection.setAlignment(Pos.CENTER);
//     // mainSection.setStyle("");
//     mainSection.setStyle("-fx-background-color: #8a9af7ff; " +
//         "-fx-background-radius: 12px;" + "-fx-border-width: 15px" + "-fx-border-color: #0b0d0eff");

//     DropShadow dropShadow = new DropShadow();
//     dropShadow.setColor(Color.gray(0.2, 0.7));
//     dropShadow.setRadius(15);
//     dropShadow.setOffsetX(5);
//     dropShadow.setOffsetY(5);
//     mainSection.setEffect(dropShadow);

//     Label sectionTitle = new Label("Types of Police Training");
//     sectionTitle.setFont(Font.font("Arial", FontWeight.BOLD, 30));
//     sectionTitle.setStyle("-fx-text-fill: #333;");
//     sectionTitle.setAlignment(Pos.CENTER);

//     DropShadow textShadow = new DropShadow();
//     textShadow.setColor(Color.rgb(0, 0, 0, 0.2));
//     textShadow.setRadius(2);
//     textShadow.setOffsetX(1);
//     textShadow.setOffsetY(1);
//     sectionTitle.setEffect(textShadow);

//     FlowPane cardContainer = new FlowPane();
//     cardContainer.setHgap(38);
//     cardContainer.setVgap(35);
//     cardContainer.setAlignment(Pos.TOP_CENTER);
//     cardContainer.setPadding(new Insets(10));

//     cardContainer.getChildren().addAll(
//         createTrainingCard("Tactical Operations",
//             "Intensive training focused on strategic maneuvers, hostage rescue, and high-risk incident management.",
//             "Assets/image/newtraining3.jpg"),
//         createTrainingCard("Physical Fitness & Endurance",
//             "Rigorous programs designed to enhance strength, stamina, and agility essential for demanding police duties.",
//             "Assets/image/newtraining1.jpg"),
//         createTrainingCard("Investigative Techniques",
//             "Comprehensive courses on evidence collection, crime scene analysis, interviewing, and digital forensics.",
//             "Assets/image/newtraining2.jpg"),
//         createTrainingCard("Firearms and Weapons Training",
//             "Expert instruction on safe firearm handling, marksmanship, tactical shooting, and weapon maintenance.",
//             "Assets/image/newtraining4.jpg"),
//         createTrainingCard("Crowd Control & Riot Management",
//             "Training in de-escalation tactics, formation movements, and legal aspects of managing public assemblies.",
//             "Assets/image/newtraining5.jpg"),
//         createTrainingCard("CyberCrime and Technology",
//             "Deals with crimes involving technology and online threats,Digital evidence andling,using police databases",
//             "Assets/image/newtraining7.jpg"),
//         createTrainingCard("Leagal and Ethics Training",
//             "Informs officers about laws,rights and ethical conduct.Constitutional laws,civil rights,search and seizure and code of conduct",
//             "Assets/image/newtraining6.jpg")

//     );

//     ScrollPane scrollPane = new ScrollPane(cardContainer);
//     scrollPane.setFitToWidth(true);
//     scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//     scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

//     mainSection.getChildren().addAll(sectionTitle, scrollPane);
//     return mainSection;
//   }

//   private VBox createTrainingCard(String title, String description, String imagePath) {
//     VBox card = new VBox(20);
//     card.setPrefWidth(280);
//     card.setEffect(new Glow(0.3));
//     card.setPadding(new Insets(20));
//     card.setAlignment(Pos.TOP_CENTER);
//     card.setStyle("-fx-background-color: lightblue; " +
//         "-fx-background-radius: 15px;" + "-fx-border-width: 15px" + "-fx-border-color: #0b0d0eff");

//     DropShadow cardShadow = new DropShadow();
//     cardShadow.setColor(Color.gray(0, 0.3));
//     cardShadow.setRadius(5);
//     cardShadow.setOffsetX(2);
//     cardShadow.setOffsetY(2);
//     card.setEffect(cardShadow);

//     ImageView imageView = new ImageView();
//     try {
//       Image image = new Image(imagePath, 220, 120, false, true);
//       imageView.setImage(image);
//     } catch (Exception e) {
//       System.err.println("Failed to load image from path: " + imagePath);

//     }

//     Label titleLabel = new Label(title);
//     titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
//     titleLabel.setStyle("-fx-text-fill: #222;");
//     titleLabel.setWrapText(true);
//     titleLabel.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);

//     Label descriptionLabel = new Label(description);
//     descriptionLabel.setFont(Font.font("Arial", 18));
//     descriptionLabel.setStyle("-fx-text-fill: #555;");
//     descriptionLabel.setWrapText(true);
//     descriptionLabel.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);

//     card.getChildren().addAll(imageView, titleLabel, descriptionLabel);

//     card.setOnMouseEntered(e -> {
//       ScaleTransition scaleIn = new ScaleTransition(Duration.millis(150), card);
//       scaleIn.setToX(1.03);
//       scaleIn.setToY(1.03);
//       scaleIn.play();

//       TranslateTransition lift = new TranslateTransition(Duration.millis(150), card);
//       lift.setToY(-8);
//       lift.play();

//       cardShadow.setRadius(15);
//       cardShadow.setOffsetX(5);
//       cardShadow.setOffsetY(5);
//       cardShadow.setColor(Color.gray(0, 0.3));
//       card.setEffect(cardShadow);
//     });

//     card.setOnMouseExited(e -> {
//       ScaleTransition scaleOut = new ScaleTransition(Duration.millis(150), card);
//       scaleOut.setToX(1.0);
//       scaleOut.setToY(1.0);
//       scaleOut.play();

//       TranslateTransition lower = new TranslateTransition(Duration.millis(150), card);
//       lower.setToY(0);
//       lower.play();

//       cardShadow.setRadius(5);
//       cardShadow.setOffsetX(2);
//       cardShadow.setOffsetY(2);
//       cardShadow.setColor(Color.grayRgb(0, 0.4));
//       card.setEffect(cardShadow);
//     });

//     return card;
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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import javafx.util.Duration;

public class trainingWindow {

  Stage traininStage;
  Scene trainingScene;

  public void setTraininStage(Stage traininStage) {
    this.traininStage = traininStage;
  }

  public void setTrainingScene(Scene trainingScene) {
    this.trainingScene = trainingScene;
  }

  public VBox showTrainingInfo(Runnable thread) {
    // --- Main Layout Container (Root of the content) ---
    BorderPane root = new BorderPane();
    root.setPadding(new Insets(25)); // Increased padding
    // Modern, subtle background color
    root.setStyle("-fx-background-color: #F0F2F5;"); // Light gray-blue, modern background

    // --- Top Information Section ---
    VBox topInfoSection = createTopInfoSection();
    root.setTop(topInfoSection);
    BorderPane.setMargin(topInfoSection, new Insets(0, 0, 30, 0)); // More margin below

    // --- Types of Police Training Section ---
    VBox trainingTypesSection = createTrainingTypesSection();
    root.setCenter(trainingTypesSection);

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
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);" // Slightly adjusted shadow for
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

    VBox vb = new VBox(backButton, root);
    // Add a subtle fade-in animation for the entire content when it's displayed
    FadeTransition rootFadeIn = new FadeTransition(Duration.millis(800), vb);
    rootFadeIn.setFromValue(0);
    rootFadeIn.setToValue(1);
    rootFadeIn.play();

    return vb;
  }

  private VBox createTopInfoSection() {
    VBox topSection = new VBox(12); // Slightly reduced spacing for a tighter look
    topSection.setPadding(new Insets(30)); // Increased padding
    topSection.setAlignment(Pos.CENTER);
    // Deeper, professional blue for the top section
    topSection.setStyle("-fx-background-color: #2C3E50; " + // Dark Slate Blue
        "-fx-background-radius: 15px;"); // Slightly more rounded corners

    DropShadow dropShadow = new DropShadow();
    dropShadow.setColor(Color.rgb(0, 0, 0, 0.4)); // Darker, more prominent shadow
    dropShadow.setRadius(20); // Larger shadow
    dropShadow.setOffsetX(7);
    dropShadow.setOffsetY(7);
    topSection.setEffect(dropShadow);

    Label title = new Label("Police Training Details");
    title.setFont(Font.font("Montserrat", FontWeight.BOLD, 36)); // Larger, modern font
    title.setTextFill(Color.WHITE);

    // Add a subtle glow to the title for prominence
    Glow titleGlow = new Glow(0.5); // Adjust glow amount
    DropShadow titleShadow = new DropShadow(BlurType.GAUSSIAN, Color.rgb(255, 255, 255, 0.3), 10, 0, 0, 0);
    title.setEffect(new javafx.scene.effect.Blend(null, titleGlow, titleShadow));

    TextFlow dateFlow = createTextFlow("Date & Time: ", "06-08-2025, 07:00 AM");
    // TextFlow durationFlow = createTextFlow("Duration: ", "8 Hours Daily");
    TextFlow trainerFlow = createTextFlow("Trainer: ", "Mr.Sahil Sharma");
    TextFlow locationFlow = createTextFlow("Location: ", "Mumbai");

    topSection.getChildren().addAll(title, dateFlow, trainerFlow, locationFlow);

    return topSection;
  }

  private TextFlow createTextFlow(String boldPrefix, String text) {
    Text prefix = new Text(boldPrefix);
    prefix.setFont(Font.font("Open Sans", FontWeight.BOLD, 18)); // Modern font
    prefix.setFill(Color.web("#ECF0F1")); // Off-white/light gray for text

    Text value = new Text(text);
    value.setFont(Font.font("Open Sans", FontWeight.NORMAL, 18));
    value.setFill(Color.web("#BDC3C7")); // Slightly darker off-white for value

    TextFlow textFlow = new TextFlow(prefix, value);
    textFlow.setTextAlignment(javafx.scene.text.TextAlignment.CENTER); // Center text within the flow
    return textFlow;
  }

  private VBox createTrainingTypesSection() {
    VBox mainSection = new VBox(30); // Slightly reduced spacing
    mainSection.setPadding(new Insets(25)); // Increased padding
    mainSection.setAlignment(Pos.TOP_CENTER); // Align content to top center

    // Lighter, inviting blue for the main section background
    mainSection.setStyle("-fx-background-color: #E6EBF5; " + // Light Steel Blue
        "-fx-background-radius: 15px;" +
        "-fx-border-color: #B0C4DE; " + // Light Slate Gray for border
        "-fx-border-width: 2px;"); // Thinner border, more subtle

    DropShadow dropShadow = new DropShadow();
    dropShadow.setColor(Color.rgb(0, 0, 0, 0.3)); // Subtle shadow
    dropShadow.setRadius(10);
    dropShadow.setOffsetX(4);
    dropShadow.setOffsetY(4);
    mainSection.setEffect(dropShadow);

    Label sectionTitle = new Label("Types of Police Training");
    sectionTitle.setFont(Font.font("Montserrat", FontWeight.BOLD, 32)); // Larger, modern font
    sectionTitle.setStyle("-fx-text-fill: #34495E;"); // Darker blue-gray text color
    sectionTitle.setAlignment(Pos.CENTER);

    // More refined text shadow
    DropShadow textShadow = new DropShadow();
    textShadow.setColor(Color.rgb(0, 0, 0, 0.15));
    textShadow.setRadius(3);
    textShadow.setOffsetX(1.5);
    textShadow.setOffsetY(1.5);
    sectionTitle.setEffect(textShadow);

    FlowPane cardContainer = new FlowPane();
    cardContainer.setHgap(30); // Reduced gap slightly
    cardContainer.setVgap(30); // Reduced gap slightly
    cardContainer.setAlignment(Pos.CENTER); // Center cards within the flow pane
    cardContainer.setPadding(new Insets(10));

    cardContainer.getChildren().addAll(
        createTrainingCard("Tactical Operations",
            "Intensive training focused on strategic maneuvers, hostage rescue, and high-risk incident management.",
            "Assets/image/newtraining3.jpg"),
        createTrainingCard("Physical Fitness & Endurance",
            "Rigorous programs designed to enhance strength, stamina, and agility essential for demanding police duties.",
            "Assets/image/newtraining1.jpg"),
        createTrainingCard("Investigative Techniques",
            "Comprehensive courses on evidence collection, crime scene analysis, interviewing, and digital forensics.",
            "Assets/image/newtraining2.jpg"),
        createTrainingCard("Firearms and Weapons Training",
            "Expert instruction on safe firearm handling, marksmanship, tactical shooting, and weapon maintenance.",
            "Assets/image/newtraining4.jpg"),
        createTrainingCard("Crowd Control & Riot Management",
            "Training in de-escalation tactics, formation movements, and legal aspects of managing public assemblies.",
            "Assets/image/newtraining5.jpg"),
        createTrainingCard("CyberCrime and Technology",
            "Deals with crimes involving technology and online threats,Digital evidence andling,using police databases",
            "Assets/image/newtraining7.jpg"),
        createTrainingCard("Legal and Ethics Training", // Corrected typo: Leagal -> Legal
            "Informs officers about laws,rights and ethical conduct.Constitutional laws,civil rights,search and seizure and code of conduct",
            "Assets/image/newtraining6.jpg"));

    ScrollPane scrollPane = new ScrollPane(cardContainer);
    scrollPane.setFitToWidth(true);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    // Transparent ScrollPane styling for a seamless look
    scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

    mainSection.getChildren().addAll(sectionTitle, scrollPane);
    return mainSection;
  }

  private VBox createTrainingCard(String title, String description, String imagePath) {
    VBox card = new VBox(10); // Reduced spacing in card
    card.setPrefWidth(300); // Slightly wider cards
    card.setMaxWidth(300); // Ensure consistent width
    card.setPadding(new Insets(25)); // More padding for content
    card.setAlignment(Pos.TOP_CENTER);
    // White card background with a subtle border and radius
    card.setStyle("-fx-background-color: #FFFFFF; " + // Pure white for cards
        "-fx-background-radius: 10px;" +
        "-fx-border-color: #DDE2E7; " + // Very light gray border
        "-fx-border-width: 1px;"); // Very thin border

    // Initial subtle shadow
    DropShadow cardShadow = new DropShadow();
    cardShadow.setColor(Color.rgb(0, 0, 0, 0.1)); // Lighter shadow
    cardShadow.setRadius(5);
    cardShadow.setOffsetX(0);
    cardShadow.setOffsetY(2);
    card.setEffect(cardShadow);

    ImageView imageView = new ImageView();
    try {
      Image image = new Image(imagePath, 250, 140, false, true); // Larger image preview
      imageView.setImage(image);
      imageView.setPreserveRatio(true);
      imageView.setFitWidth(250); // Ensure image fits card width
      imageView.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 0);"); // Shadow on image
    } catch (Exception e) {
      System.err.println("Failed to load image from path: " + imagePath);
      // Placeholder for missing image
      imageView.setImage(new Image("Assets/image/placeholder.png", 250, 140, false, true));
    }

    Label titleLabel = new Label(title);
    titleLabel.setFont(Font.font("Montserrat", FontWeight.BOLD, 22)); // Modern, bold font
    titleLabel.setStyle("-fx-text-fill: #34495E;"); // Dark blue-gray text
    titleLabel.setWrapText(true);
    titleLabel.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
    VBox.setMargin(titleLabel, new Insets(10, 0, 0, 0)); // Margin above title

    Label descriptionLabel = new Label(description);
    descriptionLabel.setFont(Font.font("Open Sans", 16)); // Slightly smaller, readable font
    descriptionLabel.setStyle("-fx-text-fill: #607D8B;"); // Muted text color for description
    descriptionLabel.setWrapText(true);
    descriptionLabel.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
    VBox.setVgrow(descriptionLabel, Priority.ALWAYS); // Allow description to take space

    card.getChildren().addAll(imageView, titleLabel, descriptionLabel);

    // Hover animations for a more polished feel
    card.setOnMouseEntered(e -> {
      ScaleTransition scaleIn = new ScaleTransition(Duration.millis(200), card);
      scaleIn.setToX(1.05); // More prominent scale
      scaleIn.setToY(1.05);
      scaleIn.play();

      TranslateTransition lift = new TranslateTransition(Duration.millis(200), card);
      lift.setToY(-10); // Lift more
      lift.play();

      // Increase shadow on hover
      DropShadow hoverShadow = new DropShadow();
      hoverShadow.setColor(Color.rgb(0, 0, 0, 0.25)); // Darker, more prominent shadow
      hoverShadow.setRadius(15);
      hoverShadow.setOffsetX(0);
      hoverShadow.setOffsetY(8);
      card.setEffect(hoverShadow);
    });

    card.setOnMouseExited(e -> {
      ScaleTransition scaleOut = new ScaleTransition(Duration.millis(200), card);
      scaleOut.setToX(1.0);
      scaleOut.setToY(1.0);
      scaleOut.play();

      TranslateTransition lower = new TranslateTransition(Duration.millis(200), card);
      lower.setToY(0);
      lower.play();

      // Revert to initial subtle shadow
      DropShadow exitShadow = new DropShadow();
      exitShadow.setColor(Color.rgb(0, 0, 0, 0.1));
      exitShadow.setRadius(5);
      exitShadow.setOffsetX(0);
      exitShadow.setOffsetY(2);
      card.setEffect(exitShadow);
    });

    return card;
  }

  // This method needs to be implemented correctly if you intend to use it
  // It's currently throwing an UnsupportedOperationException
  public Parent showTrainingInfo(Object object) {
    // You likely want to cast 'object' to a Runnable or another type if you want to
    // use it
    // For now, returning the VBox from the main showTrainingInfo method.
    // Or you might need to create a new scene here based on the 'object'.
    // Example:
    if (object instanceof Runnable) {
      return showTrainingInfo((Runnable) object);
    } else {
      // Handle other types of objects or throw a specific exception/log
      System.err.println("Unsupported object type passed to showTrainingInfo(Object): " + object.getClass().getName());
      return new VBox(new Label("Error: Invalid input for training info."));
    }
  }

  // You can add a main method here for standalone testing if this is an
  // Application class
  public static void main(String[] args) {
    Application.launch(TestApp.class, args);
  }

  // A simple test application to launch trainingWindow
  public static class TestApp extends Application {
    @Override
    public void start(Stage primaryStage) {
      trainingWindow tw = new trainingWindow();
      tw.setTraininStage(primaryStage); // Set the stage

      VBox trainingContent = tw.showTrainingInfo(() -> System.out.println("Runnable executed"));
      Scene scene = new Scene(trainingContent, 1200, 800); // Set a reasonable size
      primaryStage.setTitle("YoddhaConnect - Training Info");
      primaryStage.setScene(scene);
      primaryStage.show();
    }
  }
}