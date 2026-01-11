package navigation.Model;

// UserSession.java
import javafx.scene.image.Image;
import java.io.File;

public class UserSession {

  private static UserSession instance;
  private Image profileImage;
  private File profileImageFile; // Store the File object to save the path

  private UserSession() {
    // Private constructor to prevent direct instantiation
  }

  public static UserSession getInstance() {
    if (instance == null) {
      instance = new UserSession();
    }
    return instance;
  }

  // Getters and Setters for the profile image
  public Image getProfileImage() {
    return profileImage;
  }

  public void setProfileImage(Image profileImage) {
    this.profileImage = profileImage;
  }

  public File getProfileImageFile() {
    return profileImageFile;
  }

  public void setProfileImageFile(File profileImageFile) {
    this.profileImageFile = profileImageFile;
  }

  // You can add other user data here (e.g., name, ID, etc.)
  // private String userName;
  // public String getUserName() { ... }
  // public void setUserName(String userName) { ... }
}