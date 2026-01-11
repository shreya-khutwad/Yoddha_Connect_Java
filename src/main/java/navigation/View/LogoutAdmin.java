package navigation.View;

// package navigation.View;

// import java.time.LocalDateTime;
// import java.time.format.DateTimeFormatter;

// import javafx.animation.KeyFrame;
// import javafx.animation.Timeline;
// import javafx.application.Platform;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.Stage;
// import javafx.util.Duration;

// public class LogoutAdmin {
//   private int countdown = 10;

//   public Scene getScene(Stage primaryStage) {
//     primaryStage.setTitle("Admin Logout - YoddhaConnect");

//     VBox root = new VBox(15);
//     root.setPadding(new Insets(30));
//     root.setAlignment(Pos.CENTER);
//     root.setStyle("-fx-background-color: #f4f4f4;");

//     Label lockIcon = new Label("\uD83D\uDD12");
//     lockIcon.setFont(Font.font("Arial", FontWeight.BOLD, 48));
//     lockIcon.setTextFill(Color.DARKBLUE);

//     Label title = new Label("You have been securely logged out.");
//     title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
//     title.setTextFill(Color.BLACK);

//     Label subtext = new Label("Your session has ended for security purposes.\n" +
//         "Thank you for maintaining the integrity of YoddhaConnect.");
//     subtext.setFont(Font.font("Segoe UI", 14));
//     subtext.setTextFill(Color.GRAY);
//     subtext.setWrapText(true);
//     subtext.setMaxWidth(400);
//     subtext.setAlignment(Pos.CENTER);

//     Label timerLabel = new Label("🔁 Redirecting to login in " + countdown + "seconds...");
//     timerLabel.setFont(Font.font("Segoe UI", 13));
//     timerLabel.setTextFill(Color.DARKRED);

//     Button loginBtn = new Button("🔁 Login Again");
//     Button exitBtn = new Button("🚪 Exit");
//     loginBtn.setStyle("-fx-background-color: #2b4f81; -fx-text-fill: white;-fx-font-weight: bold;");
//     exitBtn.setStyle("-fx-background-color: #555555; -fx-text-fill: white;-fx-font-weight: bold;");
//     exitBtn.setOnAction(e -> {
//       try {
//         Platform.exit();
//       } catch (Exception ex) {
//         ex.printStackTrace();
//       }
//     });

//     exitBtn.setOnAction(e -> primaryStage.close());

//     VBox buttonBox = new VBox(10, loginBtn, exitBtn);
//     buttonBox.setAlignment(Pos.CENTER);

//     DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd MMMM yyyy | hh:mma");
//     Label dateTime = new Label("📅 " + dtf.format(LocalDateTime.now()));
//     dateTime.setTextFill(Color.DIMGRAY);
//     dateTime.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));

//     Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
//       countdown--;
//       timerLabel.setText("🔁 Redirecting to login in " + countdown + "seconds...");
//       // if (countdown == 0) {
//       // // LoginPage loginPage = new LoginPage();
//       // try {
//       // primaryStage.setScene(loginPage.getScene(primaryStage));
//       // // loginPage.start(AdminFront.primaryStage);
//       // } catch (Exception ex) {
//       // ex.printStackTrace();
//       // }
//       // }
//     }));
//     timeline.setCycleCount(Timeline.INDEFINITE);
//     timeline.play();

//     root.getChildren().addAll(lockIcon, title, subtext, timerLabel, buttonBox,
//         dateTime);
//     return new Scene(root, 1550, 800);

//   }

// }

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform; // Make sure this is imported
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;
import navigation.View.User_Login; // Ensure this import is correct

public class LogoutAdmin {
  private int countdown = 10;

  public Scene getScene(Stage primaryStage) {
    primaryStage.setTitle("Admin Logout - YoddhaConnect");

    VBox root = new VBox(15);
    root.setPadding(new Insets(30));
    root.setAlignment(Pos.CENTER);
    root.setStyle("-fx-background-color: #f4f4f4;");

    Label lockIcon = new Label("\uD83D\uDD12");
    lockIcon.setFont(Font.font("Arial", FontWeight.BOLD, 48));
    lockIcon.setTextFill(Color.DARKBLUE);

    Label title = new Label("You have been securely logged out.");
    title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
    title.setTextFill(Color.BLACK);

    Label subtext = new Label("Your session has ended for security purposes.\n" +
        "Thank you for maintaining the integrity of YoddhaConnect.");
    subtext.setFont(Font.font("Segoe UI", 14));
    subtext.setTextFill(Color.GRAY);
    subtext.setWrapText(true);
    subtext.setMaxWidth(400);
    subtext.setAlignment(Pos.CENTER);

    Label timerLabel = new Label("🔁 Redirecting to login in " + countdown + " seconds...");
    timerLabel.setFont(Font.font("Segoe UI", 13));
    timerLabel.setTextFill(Color.DARKRED);

    Button loginBtn = new Button("🔁 Login Again");
    Button exitBtn = new Button("🚪 Exit");
    loginBtn.setStyle("-fx-background-color: #2b4f81; -fx-text-fill: white;-fx-font-weight: bold;");
    exitBtn.setStyle("-fx-background-color: #555555; -fx-text-fill: white;-fx-font-weight: bold;");

    exitBtn.setOnAction(e -> {
      try {
        Platform.exit();
      } catch (Exception ex) {
        ex.printStackTrace();
      }
    });

    loginBtn.setOnAction(e -> {
      User_Login loginPage = new User_Login();
      try {
        // Ensure UI updates are on the JavaFX Application Thread
        Platform.runLater(() -> {
          loginPage.showLoginScreen(primaryStage);
        });
      } catch (Exception ex) {
        ex.printStackTrace();
      }
    });

    VBox buttonBox = new VBox(10, loginBtn, exitBtn);
    buttonBox.setAlignment(Pos.CENTER);

    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd MMMM yyyy | hh:mma");
    Label dateTime = new Label("📅 " + dtf.format(LocalDateTime.now()));
    dateTime.setTextFill(Color.DIMGRAY);
    dateTime.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));

    // Timeline timeline = 1;
    Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
      countdown--;
      timerLabel.setText("🔁 Redirecting to login in " + countdown + " seconds...");
      if (countdown == 0) {
        // timeline.stop(); // Stop the countdown
        User_Login loginPage = new User_Login(); // Instantiate User_Login
        try {
          // Crucial: Run UI updates on the JavaFX Application Thread
          Platform.runLater(() -> {
            loginPage.showLoginScreen(primaryStage);
          });
        } catch (Exception ex) {
          ex.printStackTrace();
        }
      }
    }));
    timeline.setCycleCount(Timeline.INDEFINITE);
    timeline.play();

    root.getChildren().addAll(lockIcon, title, subtext, timerLabel, buttonBox, dateTime);
    return new Scene(root, 1550, 800);
  }
}