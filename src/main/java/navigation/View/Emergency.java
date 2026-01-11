// package navigation.View;

// import javafx.animation.Animation;
// import javafx.animation.KeyFrame;
// import javafx.animation.KeyValue;
// import javafx.animation.ScaleTransition;
// import javafx.animation.Timeline;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Alert;
// import javafx.scene.control.Tooltip;
// import javafx.scene.control.Alert.AlertType;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.media.Media;
// import javafx.scene.media.MediaPlayer;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;
// import javafx.scene.input.Clipboard;
// import javafx.scene.input.ClipboardContent;

// public class Emergency {
//     Stage emergencyStage;
//     Scene emergencyScene;

//     public void setEmergencyScene(Scene emergencyScene) {
//         this.emergencyScene = emergencyScene;

//     }

//     public void setEmergencyStage(Stage emergencyStage) {
//         this.emergencyStage = emergencyStage;
//     }

//     public VBox createemergencyPage(Runnable thread) {

//         // Emergency Image/Button at Top Center
//         Image emergencyImg = new Image(getClass().getResourceAsStream("/Assets/image/emergencybutton.png"));
//         ImageView emergencyImageView = new ImageView(emergencyImg);
//         emergencyImageView.setFitHeight(300);
//         emergencyImageView.setFitWidth(500);
//         emergencyImageView.setPreserveRatio(true);

//         Timeline pulse = new Timeline(
//                 new KeyFrame(Duration.seconds(0), new KeyValue(emergencyImageView.opacityProperty(), 1)),
//                 new KeyFrame(Duration.seconds(0.5), new KeyValue(emergencyImageView.opacityProperty(), 0.3)),
//                 new KeyFrame(Duration.seconds(1), new KeyValue(emergencyImageView.opacityProperty(), 1))

//         );
//         pulse.setCycleCount(Animation.INDEFINITE);
//         pulse.play();

//         Button backButton = new Button("← Back");

//         backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
//         backButton.setStyle(
//                 "-fx-background-color: transparent;" + // Make background transparent
//                         "-fx-border-color: #1a3e72" + // Optional: Add a subtle white border for visibility
//                         "-fx-border-width: 1px;" + // Border width
//                         "-fx-border-radius: 6;" +
//                         "-fx-background-radius: 6;" +
//                         "-fx-padding: 4 10 4 10;" +
//                         "-fx-text-fill: white;" + // Crucial: Make text white for visibility on dark backgrounds
//                         "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);");

//         // Optional: Add hover effects for a better user experience
//         backButton.setOnMouseEntered(e -> {
//             backButton.setStyle(
//                     "-fx-background-color: rgba(255, 255, 255, 0.1);" + // Slight white background on hover
//                             "-fx-border-color: white;" + // Solid white border on hover
//                             "-fx-border-width: 1px;" +
//                             "-fx-border-radius: 6;" +
//                             "-fx-background-radius: 6;" +
//                             "-fx-padding: 4 10 4 10;" +
//                             "-fx-text-fill: white;" +
//                             "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 6, 0, 0, 2);");
//         });

//         backButton.setOnMouseExited(e -> {
//             backButton.setStyle(
//                     "-fx-background-color: transparent;" + // Revert to transparent
//                             "-fx-border-color: rgba(255, 255, 255, 0.5);" + // Revert border
//                             "-fx-border-width: 1px;" +
//                             "-fx-border-radius: 6;" +
//                             "-fx-background-radius: 6;" +
//                             "-fx-padding: 4 10 4 10;" +
//                             "-fx-text-fill: white;" +
//                             "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);" // Revert shadow
//             );
//         });

//         backButton.setOnAction(e -> {
//             thread.run();
//         });

//         VBox backbtnBox = new VBox(backButton);
//         backbtnBox.setAlignment(Pos.TOP_LEFT);
//         ScaleTransition st = new ScaleTransition(Duration.seconds(0.5), emergencyImageView);
//         st.setFromX(1.0);
//         st.setToX(1.1);
//         st.setFromY(1.0);
//         st.setToY(1.1);
//         st.setCycleCount(Animation.INDEFINITE);
//         st.setAutoReverse(true);
//         st.play();

//         emergencyImageView.setOnMouseClicked(e -> {
//             Alert alert = new Alert(AlertType.WARNING);
//             alert.setTitle("EMERGENCY");
//             alert.setHeaderText(null);
//             alert.setContentText("Emergency protocol activated!");
//             alert.showAndWait();
//         });

//         String audioPath = getClass().getResource("/Assets/audio/siren.mp3").toString();
//         Media sound = new Media(audioPath);
//         MediaPlayer mediaPlayer = new MediaPlayer(sound);
//         emergencyImageView.setOnMouseClicked(e -> {
//             mediaPlayer.stop();
//             mediaPlayer.play();
//         });

//         VBox topBox = new VBox(5, emergencyImageView);
//         topBox.setAlignment(Pos.TOP_CENTER);
//         topBox.setPadding(new Insets(5, 0, 5, 0));

//         // Buttons Grid (Shifted upward by reducing VBox space)
//         GridPane grid = new GridPane();
//         grid.setHgap(180);
//         grid.setVgap(30);
//         grid.setPadding(new Insets(5, 0, 5, 0));
//         grid.setAlignment(Pos.TOP_CENTER);

//         String[][] buttons = {
//                 { "MEDICAL", "/Assets/image/medical.jpg" },
//                 { "FIRE", "/Assets/image/fire.jpg" },
//                 { "COPS", "/Assets/image/cops.jpg" },
//                 { "BOMB", "/Assets/image/bomb.jpg" },
//                 { "WOMEN HELPLINE", "/Assets/image/women.jpg" },
//                 { "DISASTER", "/Assets/image/disaster.jpg" }
//         };

//         int col = 0, row = 0;
//         for (int i = 0; i < buttons.length; i++) {
//             String label = buttons[i][0];
//             String iconPath = buttons[i][1];
//             grid.add(createEmergencyButton(label, iconPath), col, row);

//             col++;
//             if (col == 3) {
//                 col = 0;
//                 row++;
//             }
//         }

//         // backbtn (Image)

//         // Image backImg = new
//         // Image(getClass().getResourceAsStream("/Assets/image/backbtn.png")); // Place
//         // your back icon
//         // here
//         // ImageView backView = new ImageView(backImg);
//         // backView.setFitHeight(18);
//         // backView.setFitWidth(18);

//         // Button backButton = new Button("", backView);
//         // backButton.setStyle("-fx-background-color: white; -fx-cursor: hand;");
//         // backButton.setOnAction(e -> {
//         // Stage currentstage = (Stage) backButton.getScene().getWindow();
//         // currentstage.close();

//         // });

//         // HBox backBox = new HBox(backButton);
//         // backBox.setAlignment(Pos.TOP_LEFT);
//         // backBox.setPadding(new Insets(10, 0, 0, 10));

//         // Label locationLabel = new Label("Location: Pune, Maharashtra"); // You can
//         // update this dynamically later
//         // locationLabel.setFont(Font.font("Segoe UI", 12));
//         // locationLabel.setTextFill(Color.WHITE);
//         // VBox.setMargin(locationLabel, new Insets(10, 0, 0, 10));

//         // // ✅ BACK BUTTON UI
//         // Button backButton = new Button("← Back");
//         // backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
//         // backButton.setStyle(
//         // "-fx-background-color: #ffffff;" +
//         // "-fx-border-radius: 6;" +
//         // "-fx-background-radius: 6;" +
//         // "-fx-padding: 4 10 4 10;" +
//         // "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 4, 0, 0, 1);");

//         // backButton.setOnAction(e -> {
//         // Stage currentstage = (Stage) backButton.getScene().getWindow();
//         // currentstage.close();
//         // });

//         // HBox backBox = new HBox(backButton);
//         // backBox.setAlignment(Pos.TOP_LEFT);
//         // backBox.setPadding(new Insets(10, 0, 0, 10));
//         // // ✅ FINAL LAYOUT
//         VBox root = new VBox(10, backbtnBox, topBox, grid);
//         root.setAlignment(Pos.TOP_LEFT);
//         // root.setAlignment(Pos.TOP_CENTER);
//         root.setPadding(new Insets(10, 20, 20, 20));
//         root.setStyle("-fx-background-color: linear-gradient(to bottom, #0F2027, #203A43, #2C5364);");

//         // BorderPane root = new BorderPane();
//         // root.setTop(topBox);
//         // root.setCenter(grid);
//         // BorderPane.setMargin(grid, new Insets(0, 0, 0, 0));

//         // Button backButton = new Button("← Back");
//         // backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
//         // backButton.setStyle(
//         // "-fx-background-color: #ffffff;" +
//         // "-fx-border-radius: 6;" +
//         // "-fx-background-radius: 6;" +
//         // "-fx-padding: 4 10 4 10;" +
//         // "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 4, 0, 0, 1);");

//         // // Close the current window on click
//         // backButton.setOnAction(e -> {
//         // Stage currentstage = (Stage) backButton.getScene().getWindow();
//         // currentstage.close();

//         // });

//         // HBox backBox = new HBox(backButton);
//         // backBox.setAlignment(Pos.TOP_LEFT);
//         // backBox.setPadding(new Insets(10, 0, 0, 10));

//         // VBox root = new VBox(10, backBox, topBox, grid);
//         // root.setAlignment(Pos.TOP_CENTER);
//         // root.setPadding(new Insets(10, 20, 20, 20));
//         // root.setStyle("-fx-background-color: linear-gradient(to bottom, #0F2027,
//         // #203A43, #2C5364);");

//         // Set background image
//         // root.setStyle("-fx-background-image: url('/icons/background.jpg'); " +
//         // "-fx-background-size: cover; " +
//         // "-fx-background-position: center center;" +
//         // "-fx-background-repeat: no-repeat;");

//         // Scene scene = new Scene(root, 800, 600);
//         // stage.setScene(scene);

//         // stage.getIcons().add(new
//         // Image(getClass().getResourceAsStream("Assets/image/Logo.png")));
//         // stage.setTitle("Emergency Section");
//         // stage.show();

//         return root;
//     }

//     // Button Creator Method with Popup and Animation
//     private VBox createEmergencyButton(String label, String iconPath) {
//         Image img = new Image(getClass().getResourceAsStream(iconPath), 70, 70, true, true);
//         ImageView icon = new ImageView(img);
//         icon.setFitHeight(80);
//         icon.setPreserveRatio(true);

//         Text txt = new Text(label);
//         txt.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
//         txt.setFill(Color.web("#333"));

//         VBox button = new VBox(10, icon, txt);
//         button.setAlignment(Pos.CENTER);
//         button.setPrefSize(150, 150);
//         button.setStyle("-fx-background-color: white; "
//                 + "-fx-border-radius: 20; "
//                 + "-fx-background-radius: 20; "
//                 + "-fx-padding: 10; "
//                 + "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 10, 0, 2, 4);");

//         // Animation
//         ScaleTransition st = new ScaleTransition(Duration.millis(200), button);
//         st.setFromX(1);
//         st.setFromY(1);
//         st.setToX(1.1);
//         st.setToY(1.1);

//         button.setOnMouseEntered(e -> st.playFromStart());
//         Tooltip.install(button, new Tooltip("call" + label));
//         button.setOnMouseExited(e -> {
//             st.stop();
//             button.setScaleX(1);
//             button.setScaleY(1);
//         });

//         // Popup on Click

//         button.setOnMouseClicked(e -> {
//             String phoneNumber;
//             String message;

//             switch (label) {
//                 case "MEDICAL":
//                     phoneNumber = "108";
//                     message = "🩺 Medical Emergency\n\n"
//                             + "Contact Number: " + phoneNumber + "\n\n"
//                             + "First Aid Tips:\n"
//                             + "- Keep the patient calm.\n"
//                             + "- Stop bleeding using a clean cloth.\n"
//                             + "- Call the ambulance immediately.\n";

//                     break;

//                 case "FIRE":
//                     phoneNumber = "101";
//                     message = "🔥 Fire Emergency\n\n"
//                             + "Fire Brigade Number: " + phoneNumber + "\n\n"
//                             + "Instructions:\n"
//                             + "- Evacuate immediately.\n"
//                             + "- Do not use elevators.\n"
//                             + "- Contact the fire brigade.";
//                     break;

//                 case "WOMEN HELPLINE":
//                     phoneNumber = "181"; // ✅ Nirbhaya Helpline number
//                     message = "📞 Nirbhaya Women Helpline – 181\n\n"
//                             + "Contact Number: " + phoneNumber + "\n\n"
//                             + "About:\n"

//                             + "• 181 is India's national Women Helpline for emergencies under the Nirbhaya Scheme.\n"
//                             + "• 24x7 support for women facing harassment, abuse, or violence.\n"
//                             + "• Services include police assistance, legal aid, and counseling.\n\n"
//                             + "Safety Tips:\n"
//                             + "• If you’re in danger, call 181/1091 and share your location.\n"
//                             + "• Save the helpline number for immediate use.\n\n"
//                             + "Note: All calls are confidential and free of charge.";
//                     break;

//                 case "DISASTER":
//                     phoneNumber = "1070";
//                     message = "🌪 Disaster Management\n\n"
//                             + "Disaster Helpline: " + phoneNumber + "\n\n"
//                             + "Guidelines:\n"
//                             + "- Follow evacuation orders.\n"
//                             + "- Keep emergency kit ready.\n"
//                             + "- Stay tuned to official updates.";
//                     break;

//                 case "BOMB":
//                     phoneNumber = "112";
//                     message = "💣 Bomb Threat Emergency\n\n"
//                             + "Security Hotline: " + phoneNumber + "\n\n"
//                             + "Safety Instructions:\n"
//                             + "- Evacuate quietly.\n"
//                             + "- Do not touch suspicious objects.\n"
//                             + "- Inform authorities immediately.";
//                     break;

//                 case "COPS":
//                     phoneNumber = "100";
//                     message = "🚓 Police Helpline\n\n"
//                             + "Police Contact Number: " + phoneNumber + "\n\n"
//                             + "Instructions:\n"
//                             + "- Stay calm.\n"
//                             + "- Provide exact location.\n"
//                             + "- Wait for assistance.";
//                     break;

//                 default:
//                     phoneNumber = null;
//                     message = "You clicked on the " + label + " button.";
//             }

//             // ✅ Copy phone number automatically (if available)
//             if (phoneNumber != null) {
//                 Clipboard clipboard = Clipboard.getSystemClipboard();
//                 ClipboardContent contentClipboard = new ClipboardContent();
//                 contentClipboard.putString(phoneNumber);
//                 clipboard.setContent(contentClipboard);
//             }

//             // ✅ Show popup
//             Alert alert = new Alert(Alert.AlertType.INFORMATION);
//             alert.setTitle(label + " Alert");
//             if (phoneNumber != null) {
//                 alert.setHeaderText("Phone number copied to clipboard!");
//             } else {
//                 alert.setHeaderText(null);
//             }
//             alert.setContentText(message);
//             alert.showAndWait();
//         });

//         return button;
//     };
// }

// package navigation.View;

// import javafx.animation.Animation;
// import javafx.animation.KeyFrame;
// import javafx.animation.KeyValue;
// import javafx.animation.ScaleTransition;
// import javafx.animation.Timeline;
// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.Alert;
// import javafx.scene.control.Tooltip;
// import javafx.scene.control.Alert.AlertType;
// import javafx.scene.control.Button;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.media.Media;
// import javafx.scene.media.MediaPlayer;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;
// import javafx.scene.input.Clipboard;
// import javafx.scene.input.ClipboardContent;

// public class Emergency {
// Stage emergencyStage;
// Scene emergencyScene;

// public void setEmergencyScene(Scene emergencyScene) {
// this.emergencyScene = emergencyScene;
// }

// public void setEmergencyStage(Stage emergencyStage) {
// this.emergencyStage = emergencyStage;
// }

// public VBox createemergencyPage(Runnable thread) {

// // Emergency Image/Button at Top Center
// Image emergencyImg = new
// Image(getClass().getResourceAsStream("/Assets/image/emergencyButton.jpg"));
// ImageView emergencyImageView = new ImageView(emergencyImg);
// emergencyImageView.setFitHeight(300);
// emergencyImageView.setFitWidth(500);
// emergencyImageView.setPreserveRatio(true);

// Timeline pulse = new Timeline(
// new KeyFrame(Duration.seconds(0), new
// KeyValue(emergencyImageView.opacityProperty(), 1)),
// new KeyFrame(Duration.seconds(0.5), new
// KeyValue(emergencyImageView.opacityProperty(), 0.3)),
// new KeyFrame(Duration.seconds(1), new
// KeyValue(emergencyImageView.opacityProperty(), 1))

// );
// pulse.setCycleCount(Animation.INDEFINITE);
// pulse.play();

// // Button emergencyButton = new Button("EMERGENCY");
// // emergencyButton.setStyle("-fx-background-color: red;" +
// // "-fx-text-fill: white;" +
// // "-fx-font-size: 24px;" +
// // "-fx-font-weight: bold;" +
// // "-fx-background-radius: 20;" +
// // "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 5, 0, 4, 4);");

// ScaleTransition st = new ScaleTransition(Duration.seconds(0.5),
// emergencyImageView);
// st.setFromX(1.0);
// st.setToX(1.1);
// st.setFromY(1.0);
// st.setToY(1.1);
// st.setCycleCount(Animation.INDEFINITE);
// st.setAutoReverse(true);
// st.play();

// emergencyImageView.setOnMouseClicked(e -> {
// Alert alert = new Alert(AlertType.WARNING);
// alert.setTitle("EMERGENCY");
// alert.setHeaderText(null);
// alert.setContentText("Emergency protocol activated!");
// alert.showAndWait();
// });

// // String audioPath =
// // getClass().getResource("/Assets/audio/siren.mp3").toString();
// // Media sound = new Media(audioPath);
// // MediaPlayer mediaPlayer = new MediaPlayer(sound);
// // emergencyImageView.setOnMouseClicked(e -> {
// // mediaPlayer.stop();
// // mediaPlayer.play();
// // });

// VBox topBox = new VBox(5, emergencyImageView);
// topBox.setAlignment(Pos.TOP_CENTER);
// topBox.setPadding(new Insets(5, 0, 5, 0));

// // Buttons Grid (Shifted upward by reducing VBox space)
// GridPane grid = new GridPane();
// grid.setHgap(180);
// grid.setVgap(30);
// grid.setPadding(new Insets(5, 0, 5, 0));
// grid.setAlignment(Pos.TOP_CENTER);

// String[][] buttons = {
// { "MEDICAL", "/Assets/image/medical.jpg" },
// { "FIRE", "/Assets/image/fire.jpg" },
// { "COPS", "/Assets/image/cops.jpg" },
// { "BOMB", "/Assets/image/bomb.jpg" },
// { "WOMEN HELPLINE", "/Assets/image/women.jpg" },
// { "DISASTER", "/Assets/image/disaster.jpg" }
// };

// int col = 0, row = 0;
// for (int i = 0; i < buttons.length; i++) {
// String label = buttons[i][0];
// String iconPath = buttons[i][1];
// grid.add(createEmergencyButton(label, iconPath), col, row);

// col++;
// if (col == 3) {
// col = 0;
// row++;
// }
// BorderPane root = new BorderPane();
// root.setTop(topBox);
// root.setCenter(grid);
// BorderPane.setMargin(grid, new Insets(0, 0, 0, 0));
// }

// Button backButton = new Button("← Back");
// backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
// backButton.setStyle(
// "-fx-background-color: #ffffff;" +
// "-fx-border-radius: 6;" +
// "-fx-background-radius: 6;" +
// "-fx-padding: 4 10 4 10;" +
// "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 4, 0, 0, 1);");

// // Close the current window on click
// backButton.setOnAction(e -> {
// Stage currentstage = (Stage) backButton.getScene().getWindow();
// currentstage.close();

// });

// HBox backBox = new HBox(backButton);
// backBox.setAlignment(Pos.TOP_LEFT);
// backBox.setPadding(new Insets(10, 0, 0, 10));

// VBox root = new VBox(10, backBox, topBox, grid);
// root.setAlignment(Pos.TOP_CENTER);
// root.setPadding(new Insets(10, 20, 20, 20));
// root.setStyle("-fx-background-color: linear-gradient(to bottom, #0F2027,
// #203A43, #2C5364);");

// // Set background image
// // root.setStyle("-fx-background-image: url('/icons/background.jpg'); " +
// // "-fx-background-size: cover; " +
// // "-fx-background-position: center center;" +
// // "-fx-background-repeat: no-repeat;");

// // Scene scene = new Scene(root, 800, 600);
// // stage.setScene(scene);

// // stage.getIcons().add(new
// // Image(getClass().getResourceAsStream("Assets/image/Logo.png")));
// // stage.setTitle("Emergency Section");
// // stage.show();

// return root;
// }

// // Button Creator Method with Popup and Animation
// private VBox createEmergencyButton(String label, String iconPath) {
// Image img = new Image(getClass().getResourceAsStream(iconPath), 70, 70, true,
// true);
// ImageView icon = new ImageView(img);
// icon.setFitHeight(80);
// icon.setPreserveRatio(true);

// Text txt = new Text(label);
// txt.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
// txt.setFill(Color.web("#333"));

// VBox button = new VBox(10, icon, txt);
// button.setAlignment(Pos.CENTER);
// button.setPrefSize(150, 150);
// button.setStyle("-fx-background-color: white; "
// + "-fx-border-radius: 20; "
// + "-fx-background-radius: 20; "
// + "-fx-padding: 10; "
// + "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 10, 0, 2, 4);");

// // Animation
// ScaleTransition st = new ScaleTransition(Duration.millis(200), button);
// st.setFromX(1);
// st.setFromY(1);
// st.setToX(1.1);
// st.setToY(1.1);

// button.setOnMouseEntered(e -> st.playFromStart());
// Tooltip.install(button, new Tooltip("call" + label));
// button.setOnMouseExited(e -> {
// st.stop();
// button.setScaleX(1);
// button.setScaleY(1);
// });

// // Popup on Click

// button.setOnMouseClicked(e -> {
// String phoneNumber;
// String message;

// switch (label) {
// case "MEDICAL":
// phoneNumber = "108";
// message = "🩺 Medical Emergency\n\n"
// + "Contact Number: " + phoneNumber + "\n\n"
// + "First Aid Tips:\n"
// + "- Keep the patient calm.\n"
// + "- Stop bleeding using a clean cloth.\n"
// + "- Call the ambulance immediately.\n"
// + "- ";
// break;

// case "FIRE":
// phoneNumber = "101";
// message = "🔥 Fire Emergency\n\n"
// + "Fire Brigade Number: " + phoneNumber + "\n\n"
// + "Instructions:\n"
// + "- Evacuate immediately.\n"
// + "- Do not use elevators.\n"
// + "- Contact the fire brigade.";
// break;

// case "WOMEN HELPLINE":
// phoneNumber = "181"; // ✅ Nirbhaya Helpline number
// message = "📞 Nirbhaya Women Helpline – 181\n\n"
// + "Contact Number: " + phoneNumber + "\n\n"
// + "About:\n"

// + "• 181 is India's national Women Helpline for emergencies under the
// Nirbhaya Scheme.\n"
// + "• 24x7 support for women facing harassment, abuse, or violence.\n"
// + "• Services include police assistance, legal aid, and counseling.\n\n"
// + "Safety Tips:\n"
// + "• If you’re in danger, call 181/1091 and share your location.\n"
// + "• Save the helpline number for immediate use.\n\n"
// + "Note: All calls are confidential and free of charge.";
// break;

// case "DISASTER":
// phoneNumber = "1070";
// message = "🌪 Disaster Management\n\n"
// + "Disaster Helpline: " + phoneNumber + "\n\n"
// + "Guidelines:\n"
// + "- Follow evacuation orders.\n"
// + "- Keep emergency kit ready.\n"
// + "- Stay tuned to official updates.";
// break;

// case "BOMB":
// phoneNumber = "112";
// message = "💣 Bomb Threat Emergency\n\n"
// + "Security Hotline: " + phoneNumber + "\n\n"
// + "Safety Instructions:\n"
// + "- Evacuate quietly.\n"
// + "- Do not touch suspicious objects.\n"
// + "- Inform authorities immediately.";
// break;

// case "COPS":
// phoneNumber = "100";
// message = "🚓 Police Helpline\n\n"
// + "Police Contact Number: " + phoneNumber + "\n\n"
// + "Instructions:\n"
// + "- Stay calm.\n"
// + "- Provide exact location.\n"
// + "- Wait for assistance.";
// break;

// default:
// phoneNumber = null;
// message = "You clicked on the " + label + " button.";
// }

// // ✅ Copy phone number automatically (if available)
// if (phoneNumber != null) {
// Clipboard clipboard = Clipboard.getSystemClipboard();
// ClipboardContent contentClipboard = new ClipboardContent();
// contentClipboard.putString(phoneNumber);
// clipboard.setContent(contentClipboard);
// }

// // ✅ Show popup
// Alert alert = new Alert(Alert.AlertType.INFORMATION);
// alert.setTitle(label + " Alert");
// if (phoneNumber != null) {
// alert.setHeaderText("Phone number copied to clipboard!");
// } else {
// alert.setHeaderText(null);
// }
// alert.setContentText(message);
// alert.showAndWait();
// });

// return button;
// };
// }
// -------------------------------------------------------------------------------------------------------
// package navigation.View;

// import javafx.animation.Animation;
// import javafx.animation.KeyFrame;
// import javafx.animation.KeyValue;
// import javafx.animation.ScaleTransition;
// import javafx.animation.Timeline;
// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Alert;
// import javafx.scene.control.Tooltip;
// import javafx.scene.control.Alert.AlertType;
// import javafx.scene.control.Button;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.media.Media;
// import javafx.scene.media.MediaPlayer;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;
// import javafx.scene.input.Clipboard;
// import javafx.scene.input.ClipboardContent;

// public class Emergency extends Application {
// Stage emergencyStage;
// Scene emergencyScene;

// @Override
// public void start(Stage stage) {
// VBox root = createMergedPage();
// Scene scene = new Scene(root, 800, 600);

// stage.setScene(scene);
// stage.getIcons().add(new
// Image(getClass().getResourceAsStream("Assets/image/Logo.png")));
// stage.setTitle("Emergency Section");
// stage.show();
// }

// public void setEmergencyScene(Scene emergencyScene) {
// this.emergencyScene = emergencyScene;
// }

// public void setEmergencyStage(Stage emergencyStage) {
// this.emergencyStage = emergencyStage;
// }

// // New method to create and merge all components into a single VBox
// public VBox createMergedPage() {
// // Create the back button box
// Button backButton = new Button("← Back");
// backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
// backButton.setStyle(
// "-fx-background-color: #ffffff;" +
// "-fx-border-radius: 6;" +
// "-fx-background-radius: 6;" +
// "-fx-padding: 4 10 4 10;" +
// "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 4, 0, 0, 1);");

// backButton.setOnAction(e -> {
// Stage currentstage = (Stage) backButton.getScene().getWindow();
// currentstage.close();
// });

// HBox backBox = new HBox(backButton);
// backBox.setAlignment(Pos.TOP_LEFT);
// backBox.setPadding(new Insets(10, 0, 0, 10));

// // Create the main emergency button box
// Image emergencyImg = new
// Image(getClass().getResourceAsStream("Assets/image/emergency.png"));
// ImageView emergencyImageView = new ImageView(emergencyImg);
// emergencyImageView.setFitHeight(300);
// emergencyImageView.setFitWidth(500);
// emergencyImageView.setPreserveRatio(true);

// Timeline pulse = new Timeline(
// new KeyFrame(Duration.seconds(0), new
// KeyValue(emergencyImageView.opacityProperty(), 1)),
// new KeyFrame(Duration.seconds(0.5), new
// KeyValue(emergencyImageView.opacityProperty(), 0.3)),
// new KeyFrame(Duration.seconds(1), new
// KeyValue(emergencyImageView.opacityProperty(), 1))
// );
// pulse.setCycleCount(Animation.INDEFINITE);
// pulse.play();

// ScaleTransition st = new ScaleTransition(Duration.seconds(0.5),
// emergencyImageView);
// st.setFromX(1.0);
// st.setToX(1.1);
// st.setFromY(1.0);
// st.setToY(1.1);
// st.setCycleCount(Animation.INDEFINITE);
// st.setAutoReverse(true);
// st.play();

// emergencyImageView.setOnMouseClicked(e -> {
// Alert alert = new Alert(AlertType.WARNING);
// alert.setTitle("EMERGENCY");
// alert.setHeaderText(null);
// alert.setContentText("Emergency protocol activated!");
// alert.showAndWait();
// });

// String audioPath =
// getClass().getResource("/alarm/emergency-alarm-69780.mp3").toString();
// Media sound = new Media(audioPath);
// MediaPlayer mediaPlayer = new MediaPlayer(sound);
// emergencyImageView.setOnMouseClicked(e -> {
// mediaPlayer.stop();
// mediaPlayer.play();
// });

// VBox topBox = new VBox(5, emergencyImageView);
// topBox.setAlignment(Pos.TOP_CENTER);
// topBox.setPadding(new Insets(5, 0, 5, 0));

// // Create the grid of buttons
// GridPane grid = new GridPane();
// grid.setHgap(180);
// grid.setVgap(30);
// grid.setPadding(new Insets(5, 0, 5, 0));
// grid.setAlignment(Pos.TOP_CENTER);

// String[][] buttons = {
// { "MEDICAL", "Assets/image/medical.jpg" },
// { "FIRE", "Assets/image/Fire.jpg" },
// { "COPS", "Assets/image/cops.jpg" },
// { "BOMB", "Assets/image/Bomb.jpg" },
// { "WOMEN HELPLINE", "Assets/image/women.jpg" },
// { "DISASTER", "Assets/image/Disaster.jpg" }
// };

// int col = 0, row = 0;
// for (int i = 0; i < buttons.length; i++) {
// String label = buttons[i][0];
// String iconPath = buttons[i][1];
// grid.add(createEmergencyButton(label, iconPath), col, row);

// col++;
// if (col == 3) {
// col = 0;
// row++;
// }
// }

// // Merge all components into a single main VBox
// VBox root = new VBox(10, backBox, topBox, grid);
// root.setAlignment(Pos.TOP_CENTER);
// root.setPadding(new Insets(10, 20, 20, 20));
// root.setStyle("-fx-background-color: linear-gradient(to bottom, #0F2027,
// #203A43, #2C5364);");

// return root;
// }

// private VBox createEmergencyButton(String label, String iconPath) {
// Image img = new Image(getClass().getResourceAsStream(iconPath), 70, 70, true,
// true);
// ImageView icon = new ImageView(img);
// icon.setFitHeight(80);
// icon.setPreserveRatio(true);

// Text txt = new Text(label);
// txt.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
// txt.setFill(Color.web("#333"));

// VBox button = new VBox(10, icon, txt);
// button.setAlignment(Pos.CENTER);
// button.setPrefSize(150, 150);
// button.setStyle("-fx-background-color: white; "
// + "-fx-border-radius: 20; "
// + "-fx-background-radius: 20; "
// + "-fx-padding: 10; "
// + "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 10, 0, 2, 4);");

// ScaleTransition st = new ScaleTransition(Duration.millis(200), button);
// st.setFromX(1);
// st.setFromY(1);
// st.setToX(1.1);
// st.setToY(1.1);

// button.setOnMouseEntered(e -> st.playFromStart());
// Tooltip.install(button, new Tooltip("call" + label));
// button.setOnMouseExited(e -> {
// st.stop();
// button.setScaleX(1);
// button.setScaleY(1);
// });

// button.setOnMouseClicked(e -> {
// String phoneNumber;
// String message;

// switch (label) {
// case "MEDICAL":
// phoneNumber = "108";
// message = "🩺 Medical Emergency\n\n"
// + "Contact Number: " + phoneNumber + "\n\n"
// + "First Aid Tips:\n"
// + "- Keep the patient calm.\n"
// + "- Stop bleeding using a clean cloth.\n"
// + "- Call the ambulance immediately.\n"
// + "- ";
// break;
// case "FIRE":
// phoneNumber = "101";
// message = "🔥 Fire Emergency\n\n"
// + "Fire Brigade Number: " + phoneNumber + "\n\n"
// + "Instructions:\n"
// + "- Evacuate immediately.\n"
// + "- Do not use elevators.\n"
// + "- Contact the fire brigade.";
// break;
// case "WOMEN HELPLINE":
// phoneNumber = "181";
// message = "📞 Nirbhaya Women Helpline – 181\n\n"
// + "Contact Number: " + phoneNumber + "\n\n"
// + "About:\n"
// + "• 181 is India's national Women Helpline for emergencies under the
// Nirbhaya Scheme.\n"
// + "• 24x7 support for women facing harassment, abuse, or violence.\n"
// + "• Services include police assistance, legal aid, and counseling.\n\n"
// + "Safety Tips:\n"
// + "• If you’re in danger, call 181/1091 and share your location.\n"
// + "• Save the helpline number for immediate use.\n\n"
// + "Note: All calls are confidential and free of charge.";
// break;
// case "DISASTER":
// phoneNumber = "1070";
// message = "🌪 Disaster Management\n\n"
// + "Disaster Helpline: " + phoneNumber + "\n\n"
// + "Guidelines:\n"
// + "- Follow evacuation orders.\n"
// + "- Keep emergency kit ready.\n"
// + "- Stay tuned to official updates.";
// break;
// case "BOMB":
// phoneNumber = "112";
// message = "💣 Bomb Threat Emergency\n\n"
// + "Security Hotline: " + phoneNumber + "\n\n"
// + "Safety Instructions:\n"
// + "- Evacuate quietly.\n"
// + "- Do not touch suspicious objects.\n"
// + "- Inform authorities immediately.";
// break;
// case "COPS":
// phoneNumber = "100";
// message = "🚓 Police Helpline\n\n"
// + "Police Contact Number: " + phoneNumber + "\n\n"
// + "Instructions:\n"
// + "- Stay calm.\n"
// + "- Provide exact location.\n"
// + "- Wait for assistance.";
// break;
// default:
// phoneNumber = null;
// message = "You clicked on the " + label + " button.";
// }

// if (phoneNumber != null) {
// Clipboard clipboard = Clipboard.getSystemClipboard();
// ClipboardContent contentClipboard = new ClipboardContent();
// contentClipboard.putString(phoneNumber);
// clipboard.setContent(contentClipboard);
// }

// Alert alert = new Alert(Alert.AlertType.INFORMATION);
// alert.setTitle(label + " Alert");
// if (phoneNumber != null) {
// alert.setHeaderText("Phone number copied to clipboard!");
// } else {
// alert.setHeaderText(null);
// }
// alert.setContentText(message);
// alert.showAndWait();
// });

// StackPane stackPane = new StackPane(root,button);

// return stackPane;

// }

//////////////////////////////////////////
/// 
/// 
/// 
/// 
/// 
/// 
/// 

package navigation.View;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.ScaleTransition;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Tooltip;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;

import javafx.stage.Modality;

import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import com.google.cloud.firestore.DocumentReference;

import com.google.api.core.ApiFuture;
import com.google.cloud.Timestamp;
import navigation.Controller.FirebaseInitializer;

import java.util.HashMap;
import java.util.Map;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Emergency {
    Stage emergencyStage;
    Scene emergencyScene;

    public void setEmergencyScene(Scene emergencyScene) {
        this.emergencyScene = emergencyScene;

    }

    public void setEmergencyStage(Stage emergencyStage) {
        this.emergencyStage = emergencyStage;
    }

    public VBox createemergencyPage(Runnable thread) {

        // Emergency Image/Button at Top Center
        Image emergencyImg = new Image(getClass().getResourceAsStream("/Assets/image/emergencybutton.png"));
        ImageView emergencyImageView = new ImageView(emergencyImg);
        emergencyImageView.setFitHeight(300);
        emergencyImageView.setFitWidth(500);
        emergencyImageView.setPreserveRatio(true);

        Timeline pulse = new Timeline(
                new KeyFrame(Duration.seconds(0), new KeyValue(emergencyImageView.opacityProperty(), 1)),
                new KeyFrame(Duration.seconds(0.5), new KeyValue(emergencyImageView.opacityProperty(), 0.3)),
                new KeyFrame(Duration.seconds(1), new KeyValue(emergencyImageView.opacityProperty(), 1))

        );
        pulse.setCycleCount(Animation.INDEFINITE);
        pulse.play();

        Button backButton = new Button("← Back");

        backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        backButton.setStyle(
                "-fx-background-color: transparent;" + // Make background transparent
                        "-fx-border-color: #1a3e72" + // Optional: Add a subtle white border for visibility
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
                            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 6, 0, 0, 2);");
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

        VBox backbtnBox = new VBox(backButton);
        backbtnBox.setAlignment(Pos.TOP_LEFT);
        ScaleTransition st = new ScaleTransition(Duration.seconds(0.5), emergencyImageView);
        st.setFromX(1.0);
        st.setToX(1.1);
        st.setFromY(1.0);
        st.setToY(1.1);
        st.setCycleCount(Animation.INDEFINITE);
        st.setAutoReverse(true);
        st.play();

        emergencyImageView.setOnMouseClicked(e -> {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("EMERGENCY");
            alert.setHeaderText(null);
            alert.setContentText("Emergency protocol activated!");
            alert.showAndWait();
        });

        String audioPath = getClass().getResource("/Assets/audio/siren.mp3").toString();
        Media sound = new Media(audioPath);
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        emergencyImageView.setOnMouseClicked(e -> {
            mediaPlayer.stop();
            mediaPlayer.play();
        });

        VBox topBox = new VBox(5, emergencyImageView);
        topBox.setAlignment(Pos.TOP_CENTER);
        topBox.setPadding(new Insets(5, 0, 5, 0));

        // Buttons Grid (Shifted upward by reducing VBox space)
        GridPane grid = new GridPane();
        grid.setHgap(180);
        grid.setVgap(30);
        grid.setPadding(new Insets(5, 0, 5, 0));
        grid.setAlignment(Pos.TOP_CENTER);

        String[][] buttons = {
                { "MEDICAL", "/Assets/image/medical.jpg" },
                { "FIRE", "/Assets/image/fire.jpg" },
                { "COPS", "/Assets/image/cops.jpg" },
                { "BOMB", "/Assets/image/bomb.jpg" },
                { "WOMEN HELPLINE", "/Assets/image/women.jpg" },
                { "DISASTER", "/Assets/image/disaster.jpg" }
        };

        int col = 0, row = 0;
        for (int i = 0; i < buttons.length; i++) {
            String label = buttons[i][0];
            String iconPath = buttons[i][1];
            grid.add(createEmergencyButton(label, iconPath), col, row);

            col++;
            if (col == 3) {
                col = 0;
                row++;
            }
        }

        VBox root = new VBox(10, backbtnBox, topBox, grid);
        root.setAlignment(Pos.TOP_LEFT);
        // root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(10, 20, 20, 20));
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #0F2027, #203A43, #2C5364);");

        return root;
    }

    // Button Creator Method with Popup and Animation
    private VBox createEmergencyButton(String label, String iconPath) {
        Image img = new Image(getClass().getResourceAsStream(iconPath), 70, 70, true, true);
        ImageView icon = new ImageView(img);
        icon.setFitHeight(80);
        icon.setPreserveRatio(true);

        Text txt = new Text(label);
        txt.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        txt.setFill(Color.web("#333"));

        VBox button = new VBox(10, icon, txt);
        button.setAlignment(Pos.CENTER);
        button.setPrefSize(150, 150);
        button.setStyle("-fx-background-color: white; "
                + "-fx-border-radius: 20; "
                + "-fx-background-radius: 20; "
                + "-fx-padding: 10; "
                + "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 10, 0, 2, 4);");

        // Animation
        ScaleTransition st = new ScaleTransition(Duration.millis(200), button);
        st.setFromX(1);
        st.setFromY(1);
        st.setToX(1.1);
        st.setToY(1.1);

        button.setOnMouseEntered(e -> st.playFromStart());
        Tooltip.install(button, new Tooltip("call" + label));
        button.setOnMouseExited(e -> {
            st.stop();
            button.setScaleX(1);
            button.setScaleY(1);
        });

        // Popup on Click

        button.setOnMouseClicked(e -> {
            String phoneNumber;
            String message;
            showEmergencyForm(label);
            switch (label) {
                case "MEDICAL":
                    phoneNumber = "108";
                    message = "🩺 Medical Emergency\n\n"
                            + "Contact Number: " + phoneNumber + "\n\n"
                            + "First Aid Tips:\n"
                            + "- Keep the patient calm.\n"
                            + "- Stop bleeding using a clean cloth.\n"
                            + "- Call the ambulance immediately.\n";

                    break;

                case "FIRE":
                    phoneNumber = "101";
                    message = "🔥 Fire Emergency\n\n"
                            + "Fire Brigade Number: " + phoneNumber + "\n\n"
                            + "Instructions:\n"
                            + "- Evacuate immediately.\n"
                            + "- Do not use elevators.\n"
                            + "- Contact the fire brigade.";
                    break;

                case "WOMEN HELPLINE":
                    phoneNumber = "181"; // ✅ Nirbhaya Helpline number
                    message = "📞 Nirbhaya Women Helpline – 181\n\n"
                            + "Contact Number: " + phoneNumber + "\n\n"
                            + "About:\n"

                            + "• 181 is India's national Women Helpline for emergencies under the Nirbhaya Scheme.\n"
                            + "• 24x7 support for women facing harassment, abuse, or violence.\n"
                            + "• Services include police assistance, legal aid, and counseling.\n\n"
                            + "Safety Tips:\n"
                            + "• If you’re in danger, call 181/1091 and share your location.\n"
                            + "• Save the helpline number for immediate use.\n\n"
                            + "Note: All calls are confidential and free of charge.";
                    break;

                case "DISASTER":
                    phoneNumber = "1070";
                    message = "🌪 Disaster Management\n\n"
                            + "Disaster Helpline: " + phoneNumber + "\n\n"
                            + "Guidelines:\n"
                            + "- Follow evacuation orders.\n"
                            + "- Keep emergency kit ready.\n"
                            + "- Stay tuned to official updates.";
                    break;

                case "BOMB":
                    phoneNumber = "112";
                    message = "💣 Bomb Threat Emergency\n\n"
                            + "Security Hotline: " + phoneNumber + "\n\n"
                            + "Safety Instructions:\n"
                            + "- Evacuate quietly.\n"
                            + "- Do not touch suspicious objects.\n"
                            + "- Inform authorities immediately.";
                    break;

                case "COPS":
                    phoneNumber = "100";
                    message = "🚓 Police Helpline\n\n"
                            + "Police Contact Number: " + phoneNumber + "\n\n"
                            + "Instructions:\n"
                            + "- Stay calm.\n"
                            + "- Provide exact location.\n"
                            + "- Wait for assistance.";
                    break;

                default:
                    phoneNumber = null;
                    message = "You clicked on the " + label + " button.";
            }

            // ✅ Copy phone number automatically (if available)
            if (phoneNumber != null) {
                Clipboard clipboard = Clipboard.getSystemClipboard();
                ClipboardContent contentClipboard = new ClipboardContent();
                contentClipboard.putString(phoneNumber);
                clipboard.setContent(contentClipboard);
            }

            // ✅ Show popup
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(label + " Alert");
            if (phoneNumber != null) {
                alert.setHeaderText("Phone number copied to clipboard!");
            } else {
                alert.setHeaderText(null);
            }
            alert.setContentText(message);
            alert.showAndWait();
        });

        return button;
    };

    private void showEmergencyForm(String emergencyType) {
        Stage formStage = new Stage();
        formStage.initModality(Modality.APPLICATION_MODAL);
        formStage.setTitle("Report " + emergencyType + " Emergency");

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f4f9ff;");

        Label title = new Label("Report " + emergencyType + " Emergency");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        TextField locationField = new TextField();
        locationField.setPromptText("Enter your location (e.g., Near ABC Hospital)");
        locationField.setStyle("-fx-prompt-text-fill: gray;");

        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Briefly describe the situation...");
        descriptionArea.setWrapText(true);
        descriptionArea.setPrefHeight(100);
        descriptionArea.setStyle("-fx-prompt-text-fill: gray;");

        Button sendButton = new Button("Send Alert");
        sendButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        sendButton.setStyle("-fx-background-color: #ef5350; -fx-text-fill: white;");

        Button cancelButton = new Button("Cancel");
        cancelButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));

        HBox buttonBox = new HBox(10, sendButton, cancelButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        root.getChildren().addAll(title, new Label("Location:"), locationField, new Label("Description:"),
                descriptionArea, buttonBox);

        cancelButton.setOnAction(e -> formStage.close());

        sendButton.setOnAction(e -> {
            String location = locationField.getText();
            String description = descriptionArea.getText();

            if (location.isEmpty() || description.isEmpty()) {
                Alert emptyAlert = new Alert(AlertType.ERROR);
                emptyAlert.setHeaderText("Incomplete Information");
                emptyAlert.setContentText("Please provide both location and a brief description.");
                emptyAlert.showAndWait();
                return;
            }

            // Firebase Firestore मध्ये डेटा पाठवणे
            sendEmergencyNotificationToAdmin(emergencyType, location, description);

            formStage.close();
            showAlert("Emergency alert sent successfully!", AlertType.INFORMATION);
        });

        Scene scene = new Scene(root, 400, 350);
        formStage.setScene(scene);
        formStage.show();
    }

    // ही नवीन showAlert मेथड जोडा
    private void showAlert(String message, AlertType type) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // ही नवीन sendEmergencyNotificationToAdmin मेथड जोडा
    private void sendEmergencyNotificationToAdmin(String emergencyType, String location, String description) {

        Map<String, Object> notification = new HashMap<>();
        notification.put("type", "emergency");
        notification.put("emergencyType", emergencyType);
        notification.put("location", location);
        notification.put("description", description);
        notification.put("timestamp", Timestamp.now());
        notification.put("status", "pending"); // नवीन नोटिफिकेशनसाठी 'pending' स्थिती

        try {
            ApiFuture<DocumentReference> future = FirebaseInitializer.db.collection("notifications").add(notification);
            future.get(); // सिंक्रोनस कॉल, पण UI थ्रेडला ब्लॉक करणार नाही
            System.out.println("Emergency notification sent successfully to Firestore.");
        } catch (Exception e) {
            System.err.println("Error sending emergency notification: " + e.getMessage());
        }
    }

}