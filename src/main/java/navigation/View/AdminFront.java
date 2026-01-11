package navigation.View;

import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AdminFront {
  public static Stage primaryStage;
  Scene adminScene;

  public static void setPrimaryStage(Stage primaryStage) {
    AdminFront.primaryStage = primaryStage;
  }

  public Scene createadminfront(Runnable thread) {
    if (primaryStage != null) {
      AdminDashboard adminDashboard = new AdminDashboard();
      // AdminDashboard1 adminDashboard1 = new AdminDashboard1();
      primaryStage.setTitle("YoddhaConnect Admin");
      // adminScene = adminDashboard.getScene(); // Store the scene
      adminScene = adminDashboard.getScene(); // Store the scene
      primaryStage.setScene(adminScene);
      primaryStage.setWidth(1550);
      primaryStage.setHeight(800);
      primaryStage.getIcons().add(new Image("Assets/image/yclogo-removebg-preview.png"));
      primaryStage.show();
    } else {
      System.out.println("Primary Stage is null");
    }
    return adminScene; // Return the scene
  }
}