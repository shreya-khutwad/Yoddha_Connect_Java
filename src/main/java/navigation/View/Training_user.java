package navigation.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Training_user {

  Stage trainingStage;
  Scene mainScene, traiScene, certifiScene, locatioScene;

  public void setTrainingStage(Stage trainingStage) {
    this.trainingStage = trainingStage;
  }

  public void setMainScene(Scene mainScene) {
    this.mainScene = mainScene;
  }

  public void setTraiScene(Scene traiScene) {
    this.traiScene = traiScene;
  }

  public void setCertifiScene(Scene certifiScene) {
    this.certifiScene = certifiScene;
  }

  public StackPane createtraining(Runnable thread) {
    // Main VBox
    // Image logo = new Image("assets/image/police_logo.jpg");
    VBox vBox = new VBox(20);
    vBox.setPadding(new Insets(10));
    vBox.setEffect(new DropShadow());
    vBox.setStyle(
        "-fx-background-color: #ffffffff; -fx-border-color: black; -fx-border-width: 10; -fx-background-radius: 10;");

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

    Text slogan = new Text("Unleash Your Potential. Train Smart !!!👮‍♀🎯");
    slogan.setStyle(
        " -fx-text-fill: white; -fx-font-weight: bold; -fx-text-font: bold; -fx-font-size: 35; -fx-text-shadow: 0 8px 16px rgba(235, 66, 164, 0.5);  ");
    HBox hbox = new HBox(20); // spacing between elements
    hbox.setPadding(new Insets(5));
    vBox.setEffect(new DropShadow());
    hbox.setAlignment(Pos.TOP_CENTER);
    hbox.setSpacing(170);
    hbox.setMaxHeight(50);
    hbox.getChildren().addAll(slogan);
    hbox.setStyle(
        "-fx-background-color: #ffffffff; -fx-border-width: 15; -fx-background-radius: 20; -fx-box-shadow: 0 8px 16px rgba(53, 41, 221, 0.5);");
    HBox imageContainer = new HBox(5);
    imageContainer.setAlignment(Pos.CENTER);

    for (int i = 1; i <= 13; i++) {
      try {
        Image image = new Image("assets/image/training" + i + ".jpg");
        // Image image = new Image(getClass().getResourceAsStream("image/training" + i +
        // ".jpg"));
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(300);
        imageView.setFitHeight(330);
        imageContainer.getChildren().add(imageView);
      } catch (Exception e) {
        System.out.println("image not found");
      }
    }

    ScrollPane scrollPane = new ScrollPane(imageContainer);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
    scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    scrollPane.setFitToHeight(true);
    scrollPane.setPrefHeight(300);
    scrollPane.setStyle("-fx-background-color: black;");
    HBox buttonBox = new HBox(70);
    buttonBox.setAlignment(Pos.CENTER);
    buttonBox.setPadding(new Insets(5));
    buttonBox.setStyle("-fx-background-color: #ffffffff; ");
    Image image1 = new Image("Assets/image/trainingtraining.jpg");
    ImageView imageView1 = new ImageView(image1);
    imageView1.setFitWidth(200);
    imageView1.setFitHeight(200);
    Text tx1 = new Text("My Training");
    tx1.setFont(new Font(28));
    tx1.setStyle("-fx-font-weight: bold");
    VBox vb1 = new VBox(imageView1, tx1);
    vb1.setAlignment(Pos.BASELINE_CENTER);
    vb1.setSpacing(3);
    Button btn1 = new Button();
    btn1.setGraphic(vb1);
    btn1.setMaxWidth(200);
    btn1.setMaxHeight(150);
    btn1.setEffect(new DropShadow());
    btn1.setOnAction(e -> {
      initializeTrainingInfoPage();
      trainingStage.setScene(traiScene);
    });

    vb1.setStyle(
        "-fx-background-radius: 50; -fx-background-color: transparent; -fx-border-width: 20; -fx-box-shadow: 0 8px 16px rgba(53, 41, 221, 0.5);");
    Image image2 = new Image("Assets/image/certificate.jpg");
    ImageView imageView2 = new ImageView(image2);
    imageView2.setFitWidth(200);
    imageView2.setFitHeight(200);
    Text tx2 = new Text("Certificate");
    tx2.setFont(new Font(28));
    tx2.setStyle("-fx-font-weight: bold");
    VBox vb2 = new VBox(imageView2, tx2);
    vb2.setAlignment(Pos.BASELINE_CENTER);
    vb2.setSpacing(3);
    Button btn2 = new Button();
    btn2.setGraphic(vb2);
    btn2.setMaxSize(150, 150);
    btn2.setPrefSize(150, 150);
    btn2.setEffect(new DropShadow());
    btn2.setOnAction(e -> {
      initializeCertificatePage();
      trainingStage.setScene(certifiScene);
    });
    vb2.setStyle(
        "-fx-background-radius: 50; -fx-background-color: transparent; -fx-border-width: 20; -fx-box-shadow: 0 8px 16px rgba(53, 41, 221, 0.5);");

    Image image3 = new Image("Assets/image/locationtraining.jpg");
    ImageView imageView3 = new ImageView(image3);
    imageView3.setFitWidth(200);
    imageView3.setFitHeight(200);
    Text tx3 = new Text("Location");
    tx3.setFont(new Font(28));
    tx3.setStyle("-fx-font-weight: bold");
    VBox vb3 = new VBox(imageView3, tx3);
    vb3.setAlignment(Pos.BASELINE_CENTER);
    vb3.setSpacing(3);

    Button btn3 = new Button();
    btn3.setGraphic(vb3);
    btn3.setMaxSize(150, 150);
    btn3.setPrefSize(150, 150);
    btn3.setOnAction(e -> {
      initializelocation();
      trainingStage.setScene(locatioScene);
    });
    btn3.setEffect(new DropShadow());
    vb3.setStyle(
        "-fx-background-radius: 50; -fx-background-color: transparent; -fx-border-width: 20; -fx-box-shadow: 0 8px 16px rgba(53, 41, 221, 0.5);");

    buttonBox.getChildren().addAll(btn1, btn2, btn3);
    vBox.getChildren().addAll(hbox, scrollPane, buttonBox);
    vBox.setMaxHeight(650);
    vBox.setMaxWidth(1400);
    vBox.setAlignment(Pos.CENTER);

    HBox hb3 = new HBox(backButton);
    hb3.setPadding(new Insets(10, 0, 0, 20));
    StackPane sp1 = new StackPane(hb3, vBox);

    sp1.setStyle("-fx-background-color: #001f4d; ");
    // // Scene scene = new Scene(sp1, 1200, 550);
    // scene.setFill(Color.BLUEVIOLET);
    // trainingStage.setTitle("Training page");
    // trainingStage.getIcons().add(logo,sp1);

    // mainScene = scene;
    // trainingStage = primaryStage;
    // trainingStage.setScene(scene);
    // trainingStage.show();
    trainingStage.setTitle("Training_Page");
    trainingStage.getIcons().add(new Image("Assets/image/policelogo.png"));
    return sp1;

  }

  private void initializelocation() {
    mapviewer map = new mapviewer();
    map.setMapStage(trainingStage);
    locatioScene = new Scene(map.createLocationPage(() -> handleBack()), 1530, 800);
    map.setMapScene(locatioScene);

  }

  private void initializeCertificatePage() {
    certificate certi = new certificate();
    certi.setCertiStage(trainingStage);
    certifiScene = new Scene(certi.uploadCertificate(() -> handleBack()), 1530, 800);
    certi.setCertiScene(certifiScene);
  }

  private void initializeTrainingInfoPage() {
    trainingWindow window = new trainingWindow();
    window.setTraininStage(trainingStage);
    traiScene = new Scene(window.showTrainingInfo(() -> handleBack()), 1530, 800);
    window.setTrainingScene(traiScene);
  }

  private void handleBack() {
    trainingStage.setScene(mainScene);
  }

}

// import javafx.scene.Scene;

// public class Training_user {
// // Stage trainingStage;
// // Scene mainScene, traiScene, certifiScene;

// public Scene getScene() {

// Image logo = new Image("assets/image/police_logo.jpg");
// VBox vBox = new VBox(20);
// vBox.setPadding(new Insets(10));
// vBox.setEffect(new DropShadow());
// vBox.setStyle(
// "-fx-background-color: #b0d4d6ff; -fx-border-color: black; -fx-border-width:
// 10; -fx-background-radius: 10;");
// Button backButton = new Button("← Back");
// // backButton.setOnAction(e -> thread.run());
// backButton.setStyle(
// "-fx-background-color: #f4f5f8ff; -fx-border-width: 15; -fx-text-fill: black;
// -fx-font-size: 20; -fx-padding: 8px 16px; -fx-background-radius: 10px;
// -fx-box-shadow: 0 8px 16px rgba(91, 81, 245, 0.5); ");

// Text slogan = new Text("Unleash Your Potential. Train Smart !!!👮‍♀🎯");
// slogan.setStyle(
// " -fx-text-fill: white; -fx-font-style: italic; -fx-font-weight: bold;
// -fx-text-font: bold; -fx-font-size: 40; -fx-text-shadow: 0 8px 16px rgba(235,
// 66, 164, 0.5); ");
// HBox hbox = new HBox(20); // spacing between elements
// hbox.setPadding(new Insets(5));
// vBox.setEffect(new DropShadow());
// hbox.setAlignment(Pos.TOP_LEFT);
// hbox.setSpacing(170);
// hbox.setMaxHeight(50);
// hbox.getChildren().addAll(backButton, slogan);
// hbox.setStyle(
// "-fx-background-color: #b0d4d6ff; -fx-border-width: 15;
// -fx-background-radius: 20; -fx-box-shadow: 0 8px 16px rgba(53, 41, 221,
// 0.5);");
// HBox imageContainer = new HBox(5);
// imageContainer.setAlignment(Pos.CENTER);

// for (int i = 1; i <= 13; i++) {
// try {
// Image image = new Image("assets/image/training" + i + ".jpg");
// // Image image = new Image(getClass().getResourceAsStream("image/training" +
// i +
// // ".jpg"));
// ImageView imageView = new ImageView(image);
// imageView.setFitWidth(300);
// imageView.setFitHeight(330);
// imageContainer.getChildren().add(imageView);
// } catch (Exception e) {
// System.out.println("image not found");
// }
// }

// ScrollPane scrollPane = new ScrollPane(imageContainer);
// scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
// scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
// scrollPane.setFitToHeight(true);
// scrollPane.setPrefHeight(300);
// scrollPane.setStyle("-fx-background-color: black;");
// HBox buttonBox = new HBox(70);
// buttonBox.setAlignment(Pos.CENTER);
// buttonBox.setPadding(new Insets(5));
// buttonBox.setStyle("-fx-background-color: #b0d4d6ff; ");
// Image image1 = new Image("assets/image/trainingicon.jpg");
// ImageView imageView1 = new ImageView(image1);
// imageView1.setFitWidth(200);
// imageView1.setFitHeight(200);
// Text tx1 = new Text("My Training");
// tx1.setFont(new Font(28));
// tx1.setStyle("-fx-font-weight: bold");
// VBox vb1 = new VBox(imageView1, tx1);
// vb1.setAlignment(Pos.BASELINE_CENTER);
// vb1.setSpacing(3);
// Button btn1 = new Button();
// btn1.setGraphic(vb1);
// btn1.setMaxWidth(200);
// btn1.setMaxHeight(150);
// btn1.setEffect(new DropShadow());
// btn1.setOnAction(e -> {
// // initializeTrainingInfoPage();
// // trainingStage.setScene(traiScene);
// });

// vb1.setStyle(
// "-fx-background-radius: 50; -fx-background-color: transparent;
// -fx-border-width: 20; -fx-box-shadow: 0 8px 16px rgba(53, 41, 221, 0.5);");
// Image image2 = new Image("assets/image/certificate.jpg");
// ImageView imageView2 = new ImageView(image2);
// imageView2.setFitWidth(200);
// imageView2.setFitHeight(200);
// Text tx2 = new Text("Certificate");
// tx2.setFont(new Font(28));
// tx2.setStyle("-fx-font-weight: bold");
// VBox vb2 = new VBox(imageView2, tx2);
// vb2.setAlignment(Pos.BASELINE_CENTER);
// vb2.setSpacing(3);
// Button btn2 = new Button();
// btn2.setGraphic(vb2);
// btn2.setMaxSize(150, 150);
// btn2.setPrefSize(150, 150);
// btn2.setEffect(new DropShadow());
// btn2.setOnAction(e -> {
// // initializeCertificatePage();
// // trainingStage.setScene(certifiScene);
// });
// vb2.setStyle(
// "-fx-background-radius: 50; -fx-background-color: transparent;
// -fx-border-width: 20; -fx-box-shadow: 0 8px 16px rgba(53, 41, 221, 0.5);");

// Image image3 = new Image("Assets/image/location.jpg");
// ImageView imageView3 = new ImageView(image3);
// imageView3.setFitWidth(200);
// imageView3.setFitHeight(200);
// Text tx3 = new Text("Location");
// tx3.setFont(new Font(28));
// tx3.setStyle("-fx-font-weight: bold");
// VBox vb3 = new VBox(imageView3, tx3);
// vb3.setAlignment(Pos.BASELINE_CENTER);
// vb3.setSpacing(3);
// Button btn3 = new Button();
// btn3.setGraphic(vb3);
// btn3.setMaxSize(150, 150);
// btn3.setPrefSize(150, 150);

// btn3.setEffect(new DropShadow());
// vb3.setStyle(
// "-fx-background-radius: 50; -fx-background-color: transparent;
// -fx-border-width: 20; -fx-box-shadow: 0 8px 16px rgba(53, 41, 221, 0.5);");
// buttonBox.getChildren().addAll(btn1, btn2, btn3);
// vBox.getChildren().addAll(hbox, scrollPane, buttonBox);
// vBox.setMaxHeight(650);
// vBox.setMaxWidth(1200);
// vBox.setAlignment(Pos.CENTER);
// StackPane sp1 = new StackPane(vBox);
// sp1.setStyle("-fx-background-color: #001f4d; ");

// // // Scene scene = new Scene(sp1, 1200, 550);
// // scene.setFill(Color.BLUEVIOLET);
// // trainingStage.setTitle("Training page");
// // trainingStage.getIcons().add(logo,sp1);

// // mainScene = scene;
// // trainingStage = primaryStage;
// // trainingStage.setScene(scene);
// // trainingStage.show();

// // trainingStage.setTitle("Training_Page");
// // trainingStage.getIcons().add(new
// // Image(getClass().getResourceAsStream("assets/image/police_logo.jpg")));
// return new Scene(sp1);
// }
// }