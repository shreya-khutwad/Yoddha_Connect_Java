
// package navigation.View;

// import javafx.animation.FadeTransition;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.ContentDisplay;
// import javafx.scene.control.Label;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.StackPane;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.util.Duration;
// import navigation.Model.UserSession;

// public class HomePage {
//   private Scene homepagesScene;
//   private Scene notificationScene;
//   private Scene personalinfoScene;
//   private Scene firscScene;
//   Scene userprofileScene;
//   private Scene aboutusScene;
//   private Scene logoutScene;
//   private Scene trainingScene;
//   private Scene emergencyScene;
//   private Scene userDutyScene;
//   Scene chatsystem;
//   Scene userprofile;
//   Scene servicesScene;
//   private Stage homestStage;
//   private String currentOfficerName;

//   public HomePage(String officerName) {
//     this.currentOfficerName = officerName;
//   }

//   public HomePage() {
//     this.currentOfficerName = "User";
//   }

//   public void setHomepagesScene(Scene homepagesScene) {
//     this.homepagesScene = homepagesScene;
//   }

//   public void setPrimaryStage(Stage primaryStage) {
//     this.homestStage = primaryStage;
//   }

//   public StackPane createHomePage(Runnable backToLogin) {
//     // Top Bar
//     Label contact = new Label("YodhaConnect");
//     contact.setTextFill(Color.WHITE);
//     contact.setFont(Font.font(14));
//     contact.setAlignment(Pos.TOP_LEFT);

//     HBox topBar = new HBox(contact);
//     topBar.setStyle("-fx-background-color: #001f4d;");
//     topBar.setPadding(new Insets(10));
//     topBar.setAlignment(Pos.CENTER);

//     // Navigation Bar
//     HBox navBar = new HBox(15);
//     navBar.setPadding(new Insets(15));
//     navBar.setAlignment(Pos.CENTER);
//     navBar.setStyle("-fx-background-color: #ffffff;");

//     // Home Button
//     Text homepage = createNavText("Home 🏠", 25);
//     homepage.setOnMouseClicked(e -> homestStage.setScene(homepagesScene));

//     // About Us Button
//     Text aboutUs = createNavText("About us", 25);
//     aboutUs.setOnMouseClicked(e -> {
//       initializeaboutus();
//       homestStage.setScene(aboutusScene);
//     });
//     // Contact Button
//     Text contactText = createNavText("📞 Contact us", 25);
//     contactText.setOnMouseClicked(e -> showContactDialog());

//     // Logout Button
//     Text logout = createNavText("Logout", 25);
//     logout.setOnMouseClicked(e -> {
//       initializeLogoutpage();
//       homestStage.setScene(logoutScene);
//     });

//     // Notification Button
//     Text notification = createNavText("🔔", 25);
//     notification.setOnMouseClicked(event -> {
//       initializeNotificationPage();
//       homestStage.setScene(notificationScene);
//     });

//     Text chatsyetm = createNavText("💬", 25);
//     chatsyetm.setOnMouseClicked(event -> {
//       initializechatPage();
//       homestStage.setScene(chatsystem);

//     });

//     // Services Button
//     Text services = createNavText("Services", 25);
//     services.setOnMouseClicked(e -> {
//       initialservicepage();
//       homestStage.setScene(servicesScene);
//     });
//     // services.setOnMouseClicked(e -> showServicesDialog());

//     // Profile Icon
//     Image profileImage = new Image(("Assets/image/policeprofileimage.jpeg"));
//     ImageView profileIcon = new ImageView(profileImage);
//     profileIcon.setFitWidth(60);
//     profileIcon.setFitHeight(60);
//     profileIcon.setPreserveRatio(true);
//     profileIcon.setStyle("-fx-effect: dropshadow(gaussian, gray, 7, 0.5, 0, 0);");
//     profileIcon.setOnMouseClicked(e -> {
//       initializeuserprofile();
//       homestStage.setScene(userprofile);
//     });

//     navBar.setSpacing(120);
//     navBar.getChildren().addAll(profileIcon, homepage, aboutUs, contactText, services, chatsyetm, notification, logout);

//     // Hero Content
//     ImageView imageView = new ImageView(new Image(getClass().getResourceAsStream("/assets/image/policewallpaper.jpg")));
//     imageView.setFitHeight(900);
//     imageView.setFitWidth(1700);
//     imageView.setPreserveRatio(true);
//     imageView.setOpacity(0.5);

//     Label title = new Label("Welcome to YodhaConnect Portal");
//     title.setStyle("-fx-font-size: 35px; -fx-text-fill: #09326fff; -fx-font-weight: bold;");

//     // Label title = new Label("Welcome to YodhaConnect Portal");
//     // title.setStyle("-fx-font-size: 35px; -fx-text-fill: #09326fff;
//     // -fx-font-weight: bold;");

//     DropShadow textShadow = new DropShadow();
//     textShadow.setColor(Color.web("#000000"));
//     textShadow.setOffsetX(2);
//     textShadow.setOffsetY(2);
//     textShadow.setRadius(3);

//     DropShadow hoverGlow = new DropShadow();
//     hoverGlow.setColor(Color.web("#ffffffff"));
//     hoverGlow.setRadius(20);
//     hoverGlow.setSpread(0.3);

//     title.setOnMouseEntered(e -> title.setEffect(hoverGlow));
//     title.setOnMouseExited(e -> title.setEffect(textShadow));
//     title.setEffect(textShadow);

//     Label subtitle = new Label("Serving with Duty, Pride, and Integrity");
//     subtitle.setStyle("-fx-font-size: 22px; -fx-text-fill: #09326fff; -fx-font-weight: bold;");
//     subtitle.setOnMouseEntered(e -> subtitle.setEffect(hoverGlow));
//     subtitle.setOnMouseExited(e -> subtitle.setEffect(textShadow));

//     VBox heroContent = new VBox(10, imageView, title, subtitle);
//     heroContent.setAlignment(Pos.CENTER_LEFT);
//     heroContent.setPadding(new Insets(0, 0, 0, 40));
//     heroContent.setPrefHeight(400);

//     // Service Buttons
//     Button dutyButton = createServiceButton("Duty & Assets", "/assets/image/assignment (1).png",
//         () -> {
//           inintializeuserduty();
//           homestStage.setScene(userDutyScene);
//         });

//     Button firButton = createServiceButton("FIR", "/assets/image/assignment (2).png", () -> {
//       initializeFIRPage();
//       homestStage.setScene(firscScene);
//     });

//     Button trainingButton = createServiceButton("Training", "/assets/image/brain.png",
//         () -> {
//           initializeTRainingPage();
//           homestStage.setScene(trainingScene);
//         });

//     Button emergencyButton = createServiceButton("Emergency", "/assets/image/siren.png",
//         () -> {
//           initializeEmergencyPage();
//           homestStage.setScene(emergencyScene);
//         });

//     HBox serviceButtons = new HBox(100, dutyButton, firButton, trainingButton, emergencyButton);
//     serviceButtons.setAlignment(Pos.BOTTOM_CENTER);
//     serviceButtons.setPadding(new Insets(20));

//     // Main Layout
//     VBox root = new VBox(topBar, navBar, heroContent, serviceButtons);
//     StackPane stackPane = new StackPane(imageView, root);
//     // homepagesScene = new Scene(stackPane, 1650, 800);

//     return stackPane;
//   }

//   private void initializeuserprofile() {
//     user_profile userprofile = new user_profile();
//     userprofile.setUserStage(homestStage);
//     userprofileScene = new Scene(userprofile.createprofile this::handleBackToHomePageFromProfile), 1550, 790);
//     userprofile.setUserScene(userprofileScene);
//   }

//   private void initialservicepage() {
//     service servicepage = new service();
//     servicepage.setServiceStage(homestStage);
//     servicesScene = new Scene(servicepage.createService(this::handleBackButton), 1550, 790);
//     servicepage.setServicesScene(servicesScene);
//   }

//   private void initializechatPage() {
//     chatsystem chatsystemobj = new chatsystem();
//     chatsystemobj.setchatstage(homestStage);
//     chatsystem = new Scene(chatsystemobj.createchat(this::handleBackButton), 1550, 790);
//     chatsystemobj.setchatScene(chatsystem);
//   }

//   private void initializeLogoutpage() {
//     LogoutAdmin logout = new LogoutAdmin();
//     // logout.setStage(primaryStage);
//     // logoutScene = new Scene(logout.createlogout(this::handleBackButton), 1550,
//     // 800);
//     // logout.setScene(logoutScene);
//     homestStage.setScene(logout.getScene(homestStage));
//   }

//   private void initializeaboutus() {

//     about aboutus = new about();
//     aboutus.setAbouStage(homestStage);
//     aboutusScene = new Scene(aboutus.createaboutus(this::handleBackButton), 1550, 800);
//     aboutus.setAboutScene(personalinfoScene);

//   }

//   private Text createNavText(String text, int size) {
//     Text navText = new Text(text);
//     navText.setStyle("-fx-font-family:'serif'; -fx-font-size:" + size + ";");

//     navText.setOnMouseEntered(e -> {
//       navText.setStyle("-fx-fill: blue; -fx-font-size: " + size + "px; " +
//           "-fx-font-family:'serif'; -fx-underline: true;");
//     });

//     navText.setOnMouseExited(e -> {
//       navText.setStyle("-fx-fill: black; -fx-font-family:'serif'; " +
//           "-fx-font-size: " + size + "px;");
//     });

//     return navText;
//   }

//   private Button createServiceButton(String text, String imagePath, Runnable action) {
//     Image image = new Image(getClass().getResourceAsStream(imagePath));
//     ImageView imageView = new ImageView(image);
//     imageView.setFitHeight(100);
//     imageView.setFitWidth(100);
//     imageView.setPreserveRatio(true);

//     Text buttonText = new Text(text);
//     buttonText.setFill(Color.WHITE);

//     VBox buttonContent = new VBox(10, imageView, buttonText);
//     buttonContent.setAlignment(Pos.CENTER);

//     Button button = new Button();
//     button.setGraphic(buttonContent);
//     button.setContentDisplay(ContentDisplay.RIGHT);
//     button.setStyle("-fx-font-size: 24px; -fx-background-color: #001f4d; " +
//         "-fx-text-fill: white; -fx-background-radius: 10; -fx-border-radius: 10;");
//     button.setMaxSize(200, 200);
//     button.setPrefSize(200, 200);

//     button.setOnMouseEntered(e -> {
//       button.setScaleX(1.05);
//       button.setScaleY(1.05);
//       button.setStyle("-fx-font-size: 24px; -fx-background-color: #003d99; " +
//           "-fx-text-fill: white; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 5); " +
//           "-fx-background-radius: 10; -fx-border-radius: 10; -fx-cursor: hand;");
//     });

//     button.setOnMouseExited(e -> {
//       button.setScaleX(1.0);
//       button.setScaleY(1.0);
//       button.setStyle("-fx-font-size: 24px; -fx-background-color: #001f4d; " +
//           "-fx-text-fill: white; -fx-background-radius: 10; -fx-border-radius: 10; " +
//           "-fx-cursor: hand;");
//     });

//     button.setOnAction(e -> action.run());
//     return button;
//   }

//   private void showContactDialog() {
//     Stage contactStage = new Stage();
//     contactStage.setTitle("Contact Us");

//     Text contactInfo = new Text(
//         "📞 Contact Information\n\n" +
//             "Police Helpline: +27 86-00-10111\n" +
//             "Email: support@yodhaconnect.gov\n" +
//             "Address:pposite S.S.C-H.S.C Board, Revenue Colony (Police Ground), Fergusson College Road, Shivajinagar, Pune, Maharashtra 411005, India");
//     contactInfo.setStyle("-fx-font-size: 16px; -fx-fill: #082c62ff;");
//     contactInfo.setWrappingWidth(400);

//     VBox contactLayout = new VBox(contactInfo);
//     contactLayout.setPadding(new Insets(20));
//     contactLayout.setAlignment(Pos.CENTER);
//     contactLayout.setStyle("-fx-background-color: white; -fx-border-color: #08367aff; -fx-border-width: 2px;");

//     FadeTransition fade = new FadeTransition(Duration.millis(500), contactLayout);
//     fade.setFromValue(0);
//     fade.setToValue(1);

//     contactLayout.setScaleX(0.5);
//     contactLayout.setScaleY(0.5);
//     javafx.animation.ScaleTransition scale = new javafx.animation.ScaleTransition(Duration.millis(500), contactLayout);
//     scale.setFromX(0.5);
//     scale.setFromY(0.5);
//     scale.setToX(1);
//     scale.setToY(1);

//     contactStage.setScene(new Scene(contactLayout, 450, 250));
//     contactStage.show();
//     fade.play();
//     scale.play();
//   }

//   private void inintializeuserduty() {
//     userDuty userduty = new userDuty();
//     userduty.setSetUserdutyStage(homestStage);
//     userDutyScene = new Scene(userduty.createuserduty(this::handleBackButton), 1530, 800);
//     userduty.setSetUserdutyScene(userDutyScene);
//   }

//   private void initializeEmergencyPage() {
//     Emergency emergency = new Emergency();
//     emergency.setEmergencyStage(homestStage);
//     emergencyScene = new Scene(emergency.createemergencyPage(this::handleBackButton), 1530, 800);
//     emergency.setEmergencyScene(emergencyScene);
//   }

//   private void initializeTRainingPage() {
//     Training_user training = new Training_user();
//     training.setTrainingStage(homestStage);
//     trainingScene = new Scene(training.createtraining(this::handleBackButton), 1530, 800);
//     training.setMainScene(trainingScene);
//   }

//   private void initializeFIRPage() {
//     FIR fir = new FIR();
//     fir.setFirStage(homestStage);
//     firscScene = new Scene(fir.createfir(this::handleBackButton), 1530, 800);
//     fir.setFirsScene(firscScene);
//   }

//   // private void initializePersonalInfo() {
//   // PersonalInfo personalInfo = new PersonalInfo();
//   // personalInfo.setStaage(homestStage);
//   // personalinfoScene = new
//   // Scene(personalInfo.createPersonalInfo(this::handleBackButton), 1650, 800);
//   // personalInfo.setScene(personalinfoScene);
//   // }

//   private void initializeNotificationPage() {

//     // NotificationPage notify = new NotificationPage();
//     // notify.setNotificationStage(primaryStage);
//     // notificationScene = new Scene(notify.createScene(this::handleBackButton),
//     // 1530, 800);
//     // notify.setNotificatioScene(notificationScene);
//     NotificationPage notify = new NotificationPage(currentOfficerName);

//     // Use the new method to create the scene with the card layout
//     notificationScene = new Scene(notify.createNotificationPage(this::handleBackButton), 1530, 800);
//   }

//   private void handleBackButton() {
//     homestStage.setScene(homepagesScene);
//   }

//   private void handleBackToHomePageFromProfile() {
//     updateProfileImage(); // Call the method to refresh the image
//     homestStage.setScene(homepagesScene);
//   }

//   private void updateProfileImage() {
//     UserSession session = UserSession.getInstance();
//     Image currentProfileImage = session.getProfileImage();
//     if (currentProfileImage != null) {
//       profileIcon.setImage(currentProfileImage);
//     } else {
//       profileIcon.setImage(new Image("Assets/image/policeprofileimage.jpeg"));
//     }
//   }
// }

package navigation.View;

import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import navigation.Model.UserSession;

public class HomePage {
  private Scene homepagesScene;
  private Scene notificationScene;
  private Scene personalinfoScene;
  private Scene firscScene;
  Scene userprofileScene;
  private Scene aboutusScene;
  private Scene logoutScene;
  private Scene trainingScene;
  private Scene emergencyScene;
  private Scene userDutyScene;
  Scene chatsystem;
  private Scene servicesScene;
  private Stage homestStage;
  private String currentOfficerName;

  // The ImageView for the profile icon is now a class field.
  private ImageView profileIcon;

  public HomePage(String officerName) {
    this.currentOfficerName = officerName;
  }

  public HomePage() {
    this.currentOfficerName = "User";
  }

  public void setHomepagesScene(Scene homepagesScene) {
    this.homepagesScene = homepagesScene;
  }

  public void setPrimaryStage(Stage primaryStage) {
    this.homestStage = primaryStage;
  }

  // A new method to initialize the profile icon
  private void initializeProfileIcon() {
    profileIcon = new ImageView();
    profileIcon.setFitWidth(60);
    profileIcon.setFitHeight(60);
    profileIcon.setPreserveRatio(true);
    profileIcon.setStyle("-fx-effect: dropshadow(gaussian, gray, 7, 0.5, 0, 0);");

    // Set the event handler to be ready
    profileIcon.setOnMouseClicked(e -> {
      initializeuserprofile();
      homestStage.setScene(userprofileScene);
    });
    // And finally, load the initial image
    updateProfileImage();
  }

  // A new method to update the profile image from the session
  private void updateProfileImage() {
    UserSession session = UserSession.getInstance();
    Image currentProfileImage = session.getProfileImage();

    if (currentProfileImage != null) {
      profileIcon.setImage(currentProfileImage);
    } else {
      profileIcon.setImage(new Image("Assets/image/policeprofileimage.jpeg"));
    }
  }

  public StackPane createHomePage(Runnable backToLogin) {
    // Top Bar
    Label contact = new Label("YodhaConnect");
    contact.setTextFill(Color.WHITE);
    contact.setFont(Font.font(14));
    contact.setAlignment(Pos.TOP_LEFT);

    HBox topBar = new HBox(contact);
    topBar.setStyle("-fx-background-color: #001f4d;");
    topBar.setPadding(new Insets(10));
    topBar.setAlignment(Pos.CENTER);

    // Navigation Bar
    HBox navBar = new HBox(15);
    navBar.setPadding(new Insets(15));
    navBar.setAlignment(Pos.CENTER);
    navBar.setStyle("-fx-background-color: #ffffff;");

    // Initialize the profile icon here, before using it.
    // This ensures profileIcon is not null when the home page is created.
    initializeProfileIcon();

    // Home Button
    Text homepage = createNavText("Home 🏠", 25);
    homepage.setOnMouseClicked(e -> homestStage.setScene(homepagesScene));

    // About Us Button
    Text aboutUs = createNavText("About us", 25);
    aboutUs.setOnMouseClicked(e -> {
      initializeaboutus();
      homestStage.setScene(aboutusScene);
    });
    // Contact Button
    Text contactText = createNavText("📞 Contact us", 25);
    contactText.setOnMouseClicked(e -> showContactDialog());

    // Logout Button
    // Text logout = createNavText("Logout", 25);
    // logout.setOnMouseClicked(e -> {
    // initializeLogoutpage();
    // homestStage.setScene(logoutScene);
    // });

    Text logout = createNavText("Logout", 25);
    logout.setOnMouseClicked(e -> {
      // 1. Clear any user session data if needed
      currentOfficerName = null;

      // 2. Navigate back to login
      User_Login loginScreen = new User_Login();
      try {
        loginScreen.start(homestStage); // Restart the login screen
      } catch (Exception ex) {
        ex.printStackTrace();
      }
    });

    // Notification Button
    Text notification = createNavText("🔔", 25);
    notification.setOnMouseClicked(event -> {
      initializeNotificationPage();
      homestStage.setScene(notificationScene);
    });

    Text chatsyetm = createNavText("💬", 25);
    chatsyetm.setOnMouseClicked(event -> {
      initializechatPage();
      homestStage.setScene(chatsystem);
    });

    // Services Button
    Text services = createNavText("Services", 25);
    services.setOnMouseClicked(e -> {
      initialservicepage();
      homestStage.setScene(servicesScene);
    });

    // The profileIcon variable is now ready to be used here.
    navBar.setSpacing(120);
    navBar.getChildren().addAll(profileIcon, homepage, aboutUs, contactText, services, chatsyetm, notification, logout);

    // Hero Content
    ImageView imageView = new ImageView(new Image(getClass().getResourceAsStream("/assets/image/policewallpaper.jpg")));
    imageView.setFitHeight(900);
    imageView.setFitWidth(1700);
    imageView.setPreserveRatio(true);
    imageView.setOpacity(0.5);

    Label title = new Label("Welcome to YodhaConnect Portal");
    title.setStyle("-fx-font-size: 35px; -fx-text-fill: #09326fff; -fx-font-weight: bold;");

    DropShadow textShadow = new DropShadow();
    textShadow.setColor(Color.web("#000000"));
    textShadow.setOffsetX(2);
    textShadow.setOffsetY(2);
    textShadow.setRadius(3);

    DropShadow hoverGlow = new DropShadow();
    hoverGlow.setColor(Color.web("#ffffffff"));
    hoverGlow.setRadius(20);
    hoverGlow.setSpread(0.3);

    title.setOnMouseEntered(e -> title.setEffect(hoverGlow));
    title.setOnMouseExited(e -> title.setEffect(textShadow));
    title.setEffect(textShadow);

    Label subtitle = new Label("Serving with Duty, Pride, and Integrity");
    subtitle.setStyle("-fx-font-size: 22px; -fx-text-fill: #09326fff; -fx-font-weight: bold;");
    subtitle.setOnMouseEntered(e -> subtitle.setEffect(hoverGlow));
    subtitle.setOnMouseExited(e -> subtitle.setEffect(textShadow));

    VBox heroContent = new VBox(10, imageView, title, subtitle);
    heroContent.setAlignment(Pos.CENTER_LEFT);
    heroContent.setPadding(new Insets(0, 0, 0, 40));
    heroContent.setPrefHeight(400);

    // Service Buttons
    Button dutyButton = createServiceButton("Duty & Assets", "/assets/image/assignment (1).png",
        () -> {
          inintializeuserduty();
          homestStage.setScene(userDutyScene);
        });

    Button firButton = createServiceButton("FIR", "/assets/image/assignment (2).png", () -> {
      initializeFIRPage();
      homestStage.setScene(firscScene);
    });

    Button trainingButton = createServiceButton("Training", "/assets/image/brain.png",
        () -> {
          initializeTRainingPage();
          homestStage.setScene(trainingScene);
        });

    Button emergencyButton = createServiceButton("Emergency", "/assets/image/siren.png",
        () -> {
          initializeEmergencyPage();
          homestStage.setScene(emergencyScene);
        });

    HBox serviceButtons = new HBox(100, dutyButton, firButton, trainingButton, emergencyButton);
    serviceButtons.setAlignment(Pos.BOTTOM_CENTER);
    serviceButtons.setPadding(new Insets(20));

    // Main Layout
    VBox root = new VBox(topBar, navBar, heroContent, serviceButtons);
    StackPane stackPane = new StackPane(imageView, root);

    return stackPane;
  }

  private void initializeuserprofile() {
    user_profile userprofile = new user_profile();
    userprofile.setUserStage(homestStage);
    // The back button from the profile page will call this new method.
    userprofileScene = new Scene(userprofile.createprofile(this::handleBackToHomePageFromProfile), 1550, 790);
    userprofile.setUserScene(userprofileScene);
  }

  private void initialservicepage() {
    service servicepage = new service();
    servicepage.setServiceStage(homestStage);
    servicesScene = new Scene(servicepage.createService(this::handleBackButton), 1550, 790);
    servicepage.setServicesScene(servicesScene);
  }

  private void initializechatPage() {
    chatsystem chatsystemobj = new chatsystem();
    chatsystemobj.setchatstage(homestStage);
    chatsystem = new Scene(chatsystemobj.createchat(this::handleBackButton), 1550, 790);
    chatsystemobj.setchatScene(chatsystem);
  }

  private void initializeLogoutpage() {
    LogoutAdmin logout = new LogoutAdmin();
    homestStage.setScene(logout.getScene(homestStage));
  }

  private void initializeaboutus() {
    about aboutus = new about();
    aboutus.setAbouStage(homestStage);
    aboutusScene = new Scene(aboutus.createaboutus(this::handleBackButton), 1550, 800);
    aboutus.setAboutScene(personalinfoScene);
  }

  private Text createNavText(String text, int size) {
    Text navText = new Text(text);
    navText.setStyle("-fx-font-family:'serif'; -fx-font-size:" + size + ";");

    navText.setOnMouseEntered(e -> {
      navText.setStyle("-fx-fill: blue; -fx-font-size: " + size + "px; " +
          "-fx-font-family:'serif'; -fx-underline: true;");
    });

    navText.setOnMouseExited(e -> {
      navText.setStyle("-fx-fill: black; -fx-font-family:'serif'; " +
          "-fx-font-size: " + size + "px;");
    });

    return navText;
  }

  private Button createServiceButton(String text, String imagePath, Runnable action) {
    Image image = new Image(getClass().getResourceAsStream(imagePath));
    ImageView imageView = new ImageView(image);
    imageView.setFitHeight(100);
    imageView.setFitWidth(100);
    imageView.setPreserveRatio(true);

    Text buttonText = new Text(text);
    buttonText.setFill(Color.WHITE);

    VBox buttonContent = new VBox(10, imageView, buttonText);
    buttonContent.setAlignment(Pos.CENTER);

    Button button = new Button();
    button.setGraphic(buttonContent);
    button.setContentDisplay(ContentDisplay.RIGHT);
    button.setStyle("-fx-font-size: 24px; -fx-background-color: #001f4d; " +
        "-fx-text-fill: white; -fx-background-radius: 10; -fx-border-radius: 10;");
    button.setMaxSize(200, 200);
    button.setPrefSize(200, 200);

    button.setOnMouseEntered(e -> {
      button.setScaleX(1.05);
      button.setScaleY(1.05);
      button.setStyle("-fx-font-size: 24px; -fx-background-color: #003d99; " +
          "-fx-text-fill: white; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 5); " +
          "-fx-background-radius: 10; -fx-border-radius: 10; -fx-cursor: hand;");
    });

    button.setOnMouseExited(e -> {
      button.setScaleX(1.0);
      button.setScaleY(1.0);
      button.setStyle("-fx-font-size: 24px; -fx-background-color: #001f4d; " +
          "-fx-text-fill: white; -fx-background-radius: 10; -fx-border-radius: 10; " +
          "-fx-cursor: hand;");
    });

    button.setOnAction(e -> action.run());
    return button;
  }

  private void showContactDialog() {
    Stage contactStage = new Stage();
    contactStage.setTitle("Contact Us");

    Text contactInfo = new Text(
        "📞 Contact Information\n\n" +
            "Police Helpline: +27 86-00-10111\n" +
            "Email: support@yodhaconnect.gov\n" +
            "Address:pposite S.S.C-H.S.C Board, Revenue Colony (Police Ground), Fergusson College Road, Shivajinagar, Pune, Maharashtra 411005, India");
    contactInfo.setStyle("-fx-font-size: 16px; -fx-fill: #082c62ff;");
    contactInfo.setWrappingWidth(400);

    VBox contactLayout = new VBox(contactInfo);
    contactLayout.setPadding(new Insets(20));
    contactLayout.setAlignment(Pos.CENTER);
    contactLayout.setStyle("-fx-background-color: white; -fx-border-color: #08367aff; -fx-border-width: 2px;");

    FadeTransition fade = new FadeTransition(Duration.millis(500), contactLayout);
    fade.setFromValue(0);
    fade.setToValue(1);

    contactLayout.setScaleX(0.5);
    contactLayout.setScaleY(0.5);
    javafx.animation.ScaleTransition scale = new javafx.animation.ScaleTransition(Duration.millis(500), contactLayout);
    scale.setFromX(0.5);
    scale.setFromY(0.5);
    scale.setToX(1);
    scale.setToY(1);

    contactStage.setScene(new Scene(contactLayout, 450, 250));
    contactStage.show();
    fade.play();
    scale.play();
  }

  private void inintializeuserduty() {
    userDuty userduty = new userDuty();
    userduty.setSetUserdutyStage(homestStage);
    userDutyScene = new Scene(userduty.createuserduty(this::handleBackButton), 1530, 800);
    userduty.setSetUserdutyScene(userDutyScene);
  }

  private void initializeEmergencyPage() {
    Emergency emergency = new Emergency();
    emergency.setEmergencyStage(homestStage);
    emergencyScene = new Scene(emergency.createemergencyPage(this::handleBackButton), 1530, 800);
    emergency.setEmergencyScene(emergencyScene);
  }

  private void initializeTRainingPage() {
    Training_user training = new Training_user();
    training.setTrainingStage(homestStage);
    trainingScene = new Scene(training.createtraining(this::handleBackButton), 1530, 800);
    training.setMainScene(trainingScene);
  }

  private void initializeFIRPage() {
    FIR fir = new FIR();
    fir.setFirStage(homestStage);
    firscScene = new Scene(fir.createfir(this::handleBackButton), 1530, 800);
    fir.setFirsScene(firscScene);
  }

  private void initializeNotificationPage() {
    NotificationPage notify = new NotificationPage(currentOfficerName);
    notificationScene = new Scene(notify.createNotificationPage(this::handleBackButton), 1530, 800);
  }

  private void handleBackButton() {
    homestStage.setScene(homepagesScene);
  }

  // A new method to handle the back button from the profile page.
  // This method updates the profile icon before navigating back.
  private void handleBackToHomePageFromProfile() {
    updateProfileImage(); // Call the method to refresh the image
    homestStage.setScene(homepagesScene);
  }
}