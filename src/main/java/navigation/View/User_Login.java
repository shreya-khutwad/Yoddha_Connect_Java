
package navigation.View;

import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.ParallelTransition;
import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.beans.binding.When;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.effect.BoxBlur;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import navigation.Controller.authentication;

public class User_Login extends Application {
  Scene loginScene, adminfrontScene, homepageScene;
  authentication login = new authentication();
  Stage primaryStage; // Keep this for the initial start method
  Scene personalInfoScene;
  private String currentOfficerName;

  @Override
  public void start(Stage primaryStage) throws Exception {
    this.primaryStage = primaryStage;
    StackPane root = new StackPane();
    root.setStyle("-fx-background-color: #0d0e57ff;");

    // 1. BACKGROUND WITH ANIMATED BLUR
    Image backgroundImage = new Image("Assets/image/ydloginbg.jpg");

    ImageView backgroundView = new ImageView(backgroundImage);
    // backgroundView.setPreserveRatio(true);
    backgroundView.setFitHeight(790);
    // backgroundView.setFitWidth(1550);
    // backgroundImage.setPreserveRatio(true);

    backgroundView.fitWidthProperty().bind(root.widthProperty());
    backgroundView.fitHeightProperty().bind(root.heightProperty());

    // 2. GLOWING PARTICLES EFFECT
    Pane particleContainer = new Pane();
    for (int i = 0; i < 40; i++) {
      Circle particle = new Circle(2, Color.WHITE.deriveColor(3, 3, 3, 0.7));
      particle.setLayoutX(Math.random() * 1550);
      particle.setLayoutY(Math.random() * 790);

      // Make particles pulse gently
      Timeline pulse = new Timeline(
          new KeyFrame(Duration.ZERO,
              new KeyValue(particle.radiusProperty(), 2),
              new KeyValue(particle.opacityProperty(), 0.3)),
          new KeyFrame(Duration.seconds(2),
              new KeyValue(particle.radiusProperty(), 4),
              new KeyValue(particle.opacityProperty(), 0.7)),
          new KeyFrame(Duration.seconds(4),
              new KeyValue(particle.radiusProperty(), 2),
              new KeyValue(particle.opacityProperty(), 0.3)));
      pulse.setCycleCount(Animation.INDEFINITE);
      pulse.setAutoReverse(true);
      pulse.play();

      // Add a gentle, slow drifting motion to each particle
      TranslateTransition translate = new TranslateTransition(Duration.seconds(30 + Math.random() * 20), particle);
      translate.setFromX(0);
      translate.setToX(Math.random() * 400 - 200); // Drifts left or right
      translate.setFromY(0);
      translate.setToY(Math.random() * 400 - 200); // Drifts up or down
      translate.setCycleCount(Animation.INDEFINITE);
      translate.setAutoReverse(true);
      translate.play();

      particleContainer.getChildren().add(particle);
    }

    // 3. MODERN GLASS CARD WITH ANIMATIONS
    Rectangle glassCard = new Rectangle(500, 450);
    glassCard.setArcWidth(50);
    glassCard.setArcHeight(50);
    glassCard.setFill(Color.rgb(0, 0, 0, 0.0)); // Start transparent
    glassCard.setStroke(Color.rgb(255, 255, 255, 0.0));
    glassCard.setStrokeWidth(1);

    // Advanced shadow with animation
    DropShadow glow = new DropShadow();
    glow.setColor(Color.rgb(23, 42, 151, 0.0)); // Starts invisible
    glow.setRadius(0);
    glassCard.setEffect(glow);

    // 4. CONTENT WITH STAGGERED ANIMATIONS
    VBox content = new VBox(25);
    content.setAlignment(Pos.CENTER);
    content.setOpacity(0);

    root.getChildren().addAll(backgroundView, particleContainer, glassCard, content);

    Scene scene = new Scene(root, 1550, 790);
    primaryStage.setTitle("YoddhaConnect");
    primaryStage.setScene(scene);
    primaryStage.show();

    // Continuous subtle pulse for the glass card
    Timeline cardPulse = new Timeline(
        new KeyFrame(Duration.ZERO,
            new KeyValue(glow.radiusProperty(), 50)),
        new KeyFrame(Duration.seconds(2),
            new KeyValue(glow.radiusProperty(), 60)),
        new KeyFrame(Duration.seconds(4),
            new KeyValue(glow.radiusProperty(), 50)));
    cardPulse.setCycleCount(Animation.INDEFINITE);
    cardPulse.setAutoReverse(true);

    // Transition to login screen after delay with fade out
    PauseTransition delay = new PauseTransition(Duration.seconds(3));
    delay.setOnFinished(event -> {
      FadeTransition fadeOut = new FadeTransition(Duration.millis(800), root);
      fadeOut.setFromValue(1);
      fadeOut.setToValue(0);
      fadeOut.setOnFinished(e -> {
        // Pass primaryStage to showLoginScreen when called from start()
        showLoginScreen(primaryStage);
      });
      fadeOut.play();
    });
    delay.play();
  }

  // IMPORTANT CHANGE: Added Stage parameter
  public void showLoginScreen(Stage currentStage) {
    // Assign the passed stage to the instance variable for use in other methods
    this.primaryStage = currentStage;

    // --- ANIMATED LOGIN SCREEN SETUP ---
    StackPane loginRoot = new StackPane();
    loginRoot.setOpacity(0); // Start with login screen transparent for fade-in

    // 1. Background Image
    Image backimg = new Image("Assets/image/loginbg8.jpg");
    BackgroundImage backgroundImage = new BackgroundImage(backimg, null, null,
        BackgroundPosition.CENTER,
        new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true));
    loginRoot.setBackground(new Background(backgroundImage));

    // 2. UI Components
    ImageView logo = new ImageView(new Image("Assets/image/yclogo-removebg-preview.png"));
    logo.setFitWidth(160);
    logo.setPreserveRatio(true);
    logo.setOpacity(0);

    // Use a different font for a professional look
    Font labelFont = Font.font("Arial", FontWeight.BOLD, 20);
    Text tx = new Text("Enter UserEmail");
    tx.setFont(labelFont);
    tx.setFill(Color.WHITE);
    tx.setStyle("-fx-letter-spacing: 1px; ");
    tx.setOpacity(0);

    TextField userField = new TextField();
    userField.setPromptText("Enter user email");
    userField.setMaxWidth(200);
    userField.setMaxHeight(37);
    userField.setOpacity(0);
    userField.setStyle("-fx-background-color: rgba(255, 255, 255, 0.7); -fx-border-color: #360ceeff; " +
        "-fx-border-width: 2px; -fx-text-fill: #06101aff; -fx-font-size: 13px; " +
        "-fx-background-radius: 5px; -fx-border-radius: 5px;");

    Text tx1 = new Text("Enter Password");
    tx1.setFill(Color.WHITE);
    tx1.setFont(labelFont);
    tx1.setStyle("-fx-letter-spacing: 1px; ");
    tx1.setOpacity(0);

    PasswordField passf = new PasswordField();
    passf.setMaxWidth(200);
    passf.setMaxHeight(37);
    passf.setOpacity(0);
    passf.setStyle("-fx-background-color: rgba(255, 255, 255, 0.7); -fx-border-color: #360ceeff; " +
        "-fx-border-width: 2px; -fx-text-fill: #06101aff; -fx-background-radius: 5px; " +
        "-fx-border-radius: 5px; -fx-font-size: 13px;");

    TextField passtf = new TextField();
    passtf.setMaxWidth(200);
    passtf.setMaxHeight(35);
    passtf.setManaged(false);
    passtf.setVisible(false);
    passtf.setStyle("-fx-background-color: rgba(255, 255, 255, 0.7); -fx-border-color: #360ceeff; " +
        "-fx-border-width: 2px; -fx-text-fill: #06101aff; -fx-background-radius: 5px; " +
        "-fx-border-radius: 5px; -fx-font-size: 13px;");
    passtf.textProperty().bindBidirectional(passf.textProperty());

    CheckBox cb = new CheckBox("Show Password");
    cb.setOpacity(0);
    cb.setStyle("-fx-text-fill: #ffffffff; -fx-font-size: 15px;");

    Button loginButton = new Button("LOGIN");
    loginButton.setMaxWidth(100);
    loginButton.setOpacity(0);
    loginButton.setStyle(
        "-fx-background-color: #34495e; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5px;");
    loginButton.setOnMouseEntered(
        e -> loginButton.setStyle(
            "-fx-background-color: #1abc9c; -fx-text-fill: white; -fx-font-size: 14px;  -fx-background-radius: 5px;"));
    loginButton.setOnMouseExited(
        e -> loginButton.setStyle(
            "-fx-background-color: #34495e; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5px;"));

    Label resultLabel = new Label();
    resultLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));
    resultLabel.setStyle("-fx-text-fill: #ffffffff;");
    // resultLabel.setOpacity(0);

    Text messg = new Text();
    messg.setFont(Font.font("Arial", FontWeight.BOLD, 14));
    messg.setStyle("-fx-text-fill: #ff6347;");
    // messg.setOpacity(0);

    Text tx2 = new Text("New User? SignUp..");
    tx2.setFont(Font.font("Arial", FontWeight.BOLD, 18));
    tx2.setFill(Color.rgb(255, 255, 255, 1));
    tx2.setOpacity(0);

    tx2.setOnMouseEntered(e -> {
      tx2.setStyle(" -fx-font-size: 18px; -fx-underline: true;");
    });

    tx2.setOnMouseExited(e -> {
      tx2.setStyle("-fx-fill: white;  -fx-font-size: 18px; ");
    });

    HBox hb = new HBox(tx2);
    hb.setAlignment(Pos.CENTER);

    cb.setOnAction(e -> {
      boolean show = cb.isSelected();
      passf.setVisible(!show);
      passf.setManaged(!show);
      passtf.setVisible(show);
      passtf.setManaged(show);
    });

    loginButton.setOnAction(e -> {
      String email = userField.getText();
      String password = passf.getText();

      // boolean Success = login.signInwithEmailAndPassword(email, password);
      // resultLabel.setText(Success ? "Login Successful!" : "Login Failed");
      if (email.contains("admin@gmail.com") && password.contains("123456")) {
        boolean Success = login.signInwithEmailAndPassword(email, password);
        resultLabel.setText(Success ? "Login Successful!" : "Login Failed");
        initializeAdminFront();
        currentStage.setScene(adminfrontScene);
      } else {
        boolean Success1 = login.signInwithEmailAndPassword(email, password);
        if (Success1) {
          initializeHomepage();
          currentStage.setScene(homepageScene);
        } else {
          resultLabel.setText("Login Failed");
        }
      }
    });

    tx2.setOnMouseClicked(e -> {
      String email = userField.getText();
      String password = passf.getText();
      boolean success = false;
      try {
        success = login.signUp(email, password);
      } catch (Exception e1) {
        e1.printStackTrace();
      }
      if (success == true) {
        // resultLabel.setText("Sign Up successfull..");
        initializePersonalInfo();
        currentStage.setScene(personalInfoScene);
      } else {
        // resultLabel.setText("Sign Up Failed");
      }
    });

    // } else if (login.signUp(email, password)) {
    // initializePersonalInfo();
    // currentStage.setScene(homepageScene);
    // }
    // }
    // });
    // 3. Animated Login Box
    VBox alllogin = new VBox(20, logo, tx, userField, tx1, passf, passtf, cb, loginButton, resultLabel,
        hb);
    alllogin.setAlignment(Pos.CENTER);

    VBox loginBox = new VBox(20, alllogin, hb);

    loginBox.setAlignment(Pos.CENTER);
    loginBox.setPadding(new javafx.geometry.Insets(25));
    loginBox.setMaxWidth(550);
    loginBox.setMaxHeight(700); // Adjusted height to fit logo
    loginBox
        .setStyle("-fx-background-color: rgba(255, 255, 255, 0.1); -fx-background-radius: 15; -fx-border-radius: 15;" +
            "-fx-border-color: rgba(255, 255, 255, 0.3);" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 20, 0.4, 0, 0);");
    loginBox.setOpacity(0); // Start invisible

    loginRoot.getChildren().add(loginBox);

    // // ANIMATION TIMELINE FOR THE LOGIN SCREEN
    // Timeline loginTimeline = new Timeline();

    // 1. Fade in the entire scene
    FadeTransition sceneFadeIn = new FadeTransition(Duration.millis(500), loginRoot);
    sceneFadeIn.setFromValue(0);
    sceneFadeIn.setToValue(1);

    // 2. Login Box slides in
    TranslateTransition boxSlideIn = new TranslateTransition(Duration.millis(500), loginBox);
    boxSlideIn.setFromY(-50);
    boxSlideIn.setToY(0);
    FadeTransition boxFadeIn = new FadeTransition(Duration.millis(500), loginBox);
    boxFadeIn.setFromValue(0);
    boxFadeIn.setToValue(1);

    ParallelTransition boxEntrance = new ParallelTransition(boxSlideIn, boxFadeIn);

    // 3. Staggered animations for content inside the box
    SequentialTransition contentAnimations = new SequentialTransition(
        createFadeInTransition(logo, Duration.millis(200)),
        createFadeInTransition(tx, Duration.millis(150)),
        createFadeInTransition(userField, Duration.millis(150)),
        createFadeInTransition(tx1, Duration.millis(150)),
        createFadeInTransition(passf, Duration.millis(150)),
        createFadeInTransition(cb, Duration.millis(150)),
        createFadeInTransition(loginButton, Duration.millis(150)),
        createFadeInTransition(tx2, Duration.millis(150)));

    // Combine all animations in a sequence
    SequentialTransition fullLoginScreenAnimation = new SequentialTransition(
        sceneFadeIn,
        boxEntrance,
        contentAnimations);
    fullLoginScreenAnimation.play();

    // Scene creation and display
    loginScene = new Scene(loginRoot, 1530, 790);
    currentStage.setScene(loginScene); // Use currentStage here
    currentStage.getIcons().add(new Image("Assets/image/yclogo-removebg-preview.png"));
    currentStage.setTitle("Login Page");
  }

  // Helper method for creating a simple fade-in transition
  private FadeTransition createFadeInTransition(javafx.scene.Node node, Duration duration) {
    FadeTransition ft = new FadeTransition(duration, node);
    ft.setFromValue(0.0);
    ft.setToValue(1.0);
    return ft;
  }

  // These methods now implicitly use the 'primaryStage' instance variable,
  // which is set by showLoginScreen(Stage currentStage)
  private void initializeAdminFront() {
    AdminFront admin = new AdminFront();
    admin.setPrimaryStage(primaryStage);
    adminfrontScene = admin.createadminfront(this::handleBack); // Get the scene from AdminFront
    primaryStage.setScene(adminfrontScene);
  }

  private void initializePersonalInfo() {
    PersonalInfo person = new PersonalInfo();
    person.setStaage(primaryStage); // Uses the instance variable
    personalInfoScene = new Scene(person.createPersonalInfo(this::handleBack), 1530, 790);
    person.setScene(personalInfoScene);
  }

  private void initializeHomepage() {
    HomePage home = new HomePage(currentOfficerName);
    homepageScene = new Scene(home.createHomePage(this::handleBack), 1530, 790);
    home.setPrimaryStage(primaryStage); // Uses the instance variable
    home.setHomepagesScene(homepageScene);
  }

  private void handleBack() {
    primaryStage.setScene(loginScene);
  }
}