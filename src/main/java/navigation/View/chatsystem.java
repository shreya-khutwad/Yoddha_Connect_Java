
package navigation.View;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class chatsystem {

  VBox messageContainer;
  ScrollPane scrollPane;
  TextField inputField;
  Button sendButton;

  Scene setChatSCene;
  Stage setChatStage;

  public void setchatstage(Stage setChatStage) {
    this.setChatStage = setChatStage;
  }

  public void setchatScene(Scene setChatSCene) {
    this.setChatSCene = setChatSCene;
  }

  public VBox createchat(Runnable thread) {

    Text tx = new Text("Communication Center");
    tx.setStyle(
        "-fx-fill: white;" +
            "-fx-font-family: 'Segoe UI', Arial, sans-serif;" +
            "-fx-font-size: 18px;" +
            "-fx-font-weight: bold;");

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

    HBox hb1 = new HBox(backButton);
    hb1.setAlignment(Pos.TOP_LEFT);
    HBox hb = new HBox(600, hb1, tx);

    // hb.setAlignment(Pos.CENTER);

    hb.setPrefHeight(60);
    hb.setMaxWidth(Double.MAX_VALUE); // Allow it to expand
    hb.setStyle(
        "-fx-background-color: #003d99;" + // Deep blue for header
            "-fx-padding: 10px 0;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);" // Subtle shadow
    );

    messageContainer = new VBox(10);
    messageContainer.setPadding(new Insets(10));
    messageContainer.setFillWidth(true);
    messageContainer.setPrefWidth(400);
    messageContainer.setStyle("-fx-background-color: #f0f2f5;");

    scrollPane = new ScrollPane(messageContainer);
    scrollPane.setFitToWidth(true);
    scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS); // Always show vertical scroll bar
    scrollPane.setStyle(
        "-fx-background-color: transparent;" + // Make scroll pane background transparent
            "-fx-border-color: transparent;" + // Remove any default border
            "-fx-padding: 0;");

    scrollPane.viewportBoundsProperty().addListener((observable, oldValue, newValue) -> {
      if (scrollPane.getContent() != null) {
        scrollPane.getContent().setStyle("-fx-background-color: #f0f2f5;"); // Match chat background
      }
    });

    // Custom ScrollBar Styling (using lookupAll to target internal nodes)
    // Tracks
    scrollPane.lookupAll(".scroll-bar:vertical .track")
        .forEach(node -> node.setStyle("-fx-background-color: #e0e0e0;-fx-background-radius: 5px;"));
    scrollPane.lookupAll(".scroll-bar:horizontal .track")
        .forEach(node -> node.setStyle("-fx-background-color: #e0e0e0;-fx-background-radius: 5px;"));
    scrollPane.lookupAll(".scroll-bar:vertical .track-background")
        .forEach(node -> node.setStyle("-fx-background-color: transparent;"));
    scrollPane.lookupAll(".scroll-bar:horizontal .track-background")
        .forEach(node -> node.setStyle("-fx-background-color: transparent;"));

    // Thumbs
    scrollPane.lookupAll(".scroll-bar:vertical .thumb")
        .forEach(node -> node.setStyle("-fx-background-color: #bdbdbd;-fx-background-radius: 5px;"));
    scrollPane.lookupAll(".scroll-bar:horizontal .thumb")
        .forEach(node -> node.setStyle("-fx-background-color: #bdbdbd;-fx-background-radius: 5px;"));

    // Hide Increment/Decrement Buttons (optional, for a cleaner look)
    scrollPane.lookupAll(".scroll-bar .increment-button")
        .forEach(node -> node.setStyle("-fx-padding: 0; -fx-background-color: transparent;"));
    scrollPane.lookupAll(".scroll-bar .decrement-button")
        .forEach(node -> node.setStyle("-fx-padding: 0; -fx-background-color: transparent;"));
    scrollPane.lookupAll(".scroll-bar .increment-arrow, .scroll-bar .decrement-arrow")
        .forEach(node -> node.setStyle("-fx-shape: null;"));

    // --- Message Input Field ---
    inputField = new TextField();
    inputField.setPromptText("Type a message...");
    inputField.setPrefHeight(40);
    inputField.setMaxWidth(Double.MAX_VALUE); // Allow it to grow horizontally

    // Default style for input field
    String inputFieldDefaultStyle = "-fx-font-family: 'Segoe UI', 'Helvetica Neue', Arial, sans-serif;" +
        "-fx-font-size: 14px;" +
        "-fx-prompt-text-fill: #999;" +
        "-fx-background-radius: 20px;" +
        "-fx-border-radius: 20px;" +
        "-fx-background-color: #f0f2f5;" +
        "-fx-border-color: #ccc;" +
        "-fx-border-width: 1px;" +
        "-fx-padding: 8px 15px;" +
        "-fx-effect: innershadow(gaussian, rgba(0,0,0,0.05), 3, 0, 0, 1);";
    inputField.setStyle(inputFieldDefaultStyle);

    // Focus listener for input field animation/styling
    inputField.focusedProperty().addListener((obs, oldVal, newVal) -> {
      if (newVal) {
        inputField.setStyle(
            "-fx-font-family: 'Segoe UI', 'Helvetica Neue', Arial, sans-serif;" +
                "-fx-font-size: 14px;" +
                "-fx-prompt-text-fill: #999;" +
                "-fx-background-radius: 20px;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-color: white;" + // White background on focus
                "-fx-border-color: #007bff;" + // Primary blue border on focus
                "-fx-border-width: 1px;" +
                "-fx-padding: 8px 15px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,123,255,0.2), 5, 0, 0, 0);" // Glow on focus
        );
      } else {
        inputField.setStyle(inputFieldDefaultStyle); // Revert to original style when focus is lost
      }
    });

    // --- Send Button ---
    sendButton = new Button("Send");
    sendButton.setPrefHeight(40);
    sendButton.setPrefWidth(80);

    // Default style for send button
    String sendButtonDefaultStyle = "-fx-font-family: 'Segoe UI', 'Helvetica Neue', Arial, sans-serif;" +
        "-fx-font-size: 14px;" +
        "-fx-background-color: #007bff;" + // Primary blue
        "-fx-text-fill: white;" +
        "-fx-background-radius: 20px;" + // Rounded button
        "-fx-padding: 8px 18px;" +
        "-fx-cursor: hand;" + // Pointer cursor on hover
        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);" +
        "-fx-pref-width: 80px;";
    sendButton.setStyle(sendButtonDefaultStyle);

    // Hover and pressed effects using listeners
    String sendButtonHoverStyle = "-fx-font-family: 'Segoe UI', 'Helvetica Neue', Arial, sans-serif;" +
        "-fx-font-size: 14px;" +
        "-fx-background-color: #0056b3;" + // Darker blue on hover
        "-fx-text-fill: white;" +
        "-fx-background-radius: 20px;" +
        "-fx-padding: 8px 18px;" +
        "-fx-cursor: hand;" +
        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);" +
        "-fx-pref-width: 80px;";

    String sendButtonPressedStyle = "-fx-font-family: 'Segoe UI', 'Helvetica Neue', Arial, sans-serif;" +
        "-fx-font-size: 14px;" +
        "-fx-background-color: #004085;" + // Even darker on press
        "-fx-text-fill: white;" +
        "-fx-background-radius: 20px;" +
        "-fx-padding: 8px 18px;" +
        "-fx-cursor: hand;" +
        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 3, 0, 0, 1);" + // Less intense shadow on press
        "-fx-scale-x: 0.98;" +
        "-fx-scale-y: 0.98;" +
        "-fx-pref-width: 80px;";

    sendButton.setOnMouseEntered(e -> sendButton.setStyle(sendButtonHoverStyle));
    sendButton.setOnMouseExited(e -> sendButton.setStyle(sendButtonDefaultStyle)); // Revert to default
    sendButton.setOnMousePressed(e -> sendButton.setStyle(sendButtonPressedStyle));
    sendButton.setOnMouseReleased(
        e -> sendButton.setStyle(sendButton.isHover() ? sendButtonHoverStyle : sendButtonDefaultStyle));

    // --- Input Area (HBox containing text field and button) ---
    HBox inputArea = new HBox(10, inputField, sendButton); // Spacing between input and button
    inputArea.setPadding(new Insets(10));
    inputArea.setAlignment(Pos.CENTER);
    inputArea.setStyle(
        "-fx-background-color: white;" + // White background for input bar
            "-fx-border-width: 1px 0 0 0;" + // Top border to separate from chat area
            "-fx-border-color: #e0e0e0;" +
            "-fx-spacing: 10px;");

    // --- Root Layout (BorderPane to combine main chat area and input) ---
    BorderPane root = new BorderPane();
    root.setCenter(scrollPane);
    root.setBottom(inputArea);
    root.setStyle("-fx-background-color: #f0f2f5;"); // Overall background for the chat view

    // --- Action Handlers (Your existing logic) ---
    sendButton.setOnAction(e -> sendMessage("admin", inputField.getText()));
    inputField.setOnAction(e -> sendMessage("admin", inputField.getText())); // Send on Enter key press

    // --- Main VBox to combine header and chat content ---
    VBox vb = new VBox(0, hb, root); // 0 spacing between header and main content
    return vb;
  }

  public void sendMessage(String sender, String messageText) {
    if (messageText.trim().isEmpty()) {
      return;
    }

    HBox messageBox = new HBox();
    messageBox.setPadding(new Insets(5)); // Padding around the message bubble

    Label messageLabel = new Label(messageText);
    messageLabel.setWrapText(true); // Allow text to wrap within the label
    messageLabel.setMaxWidth(250); // Max width for message bubbles

    // Base style for message labels
    String labelStyle = "-fx-font-family: 'Segoe UI', 'Helvetica Neue', Arial, sans-serif;" +
        "-fx-font-size: 14px;" +
        "-fx-padding: 10px 12px;" +
        "-fx-background-radius: 18px;" + // More rounded corners for bubbles
        "-fx-text-fill: #333;" + // Dark gray text
        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);"; // Subtle shadow for depth

    if (sender.equals("admin")) {
      messageBox.setAlignment(Pos.CENTER_RIGHT); // Align admin messages to the right
      labelStyle += "-fx-background-color: #0d256eff;-fx-text-fill: white;-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 5, 0, 0, 2);";
    } else {
      messageBox.setAlignment(Pos.CENTER_LEFT); // Align other messages to the left
      labelStyle += "-fx-background-color: #e4e6eb;-fx-text-fill: #333;"; // Light gray for incoming
    }
    messageLabel.setStyle(labelStyle);

    messageBox.getChildren().add(messageLabel);

    messageBox.setOpacity(0); // Start invisible
    FadeTransition ft = new FadeTransition(Duration.millis(300), messageBox); // 300ms fade duration
    ft.setFromValue(0.0); // Start from fully transparent
    ft.setToValue(1.0); // End at fully opaque
    ft.play();

    messageContainer.getChildren().add(messageBox); // Add message to the container
    inputField.clear(); // Clear input field after sending

    messageContainer.layout();
    scrollPane.layout();

    Timeline timeline = new Timeline(new KeyFrame(Duration.millis(5), event -> {
      scrollPane.setVvalue(1.0); // Scroll to the very bottom
    }));
    timeline.setCycleCount(1); // Run once
    timeline.play();
  }
}