package navigation.Controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class authentication {
  public boolean signInwithEmailAndPassword(String email, String password) {

    try {
      URL url = new URL(
          "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=AIzaSyCmH23aR74sjQ8bIIKqYtnVjE8jK481wVE");
      HttpURLConnection com = (HttpURLConnection) url.openConnection();
      com.setRequestMethod("POST");
      com.setRequestProperty("Content-Type", "application/json");
      com.setDoOutput(true);
      String payload = String.format(
          "{\"email\" : \"%s\",\"password\":\"%s\",\"returnSecureToken\":true}",
          email, password);
      OutputStream os = null;
      os = com.getOutputStream();
      os.write(payload.getBytes());
      int responseCode = com.getResponseCode();
      if (responseCode == 200) {
        // Logic Successful
        return true;
      } else {
        // Logic failed
        try (BufferedReader br = new BufferedReader(new InputStreamReader(com.getErrorStream()))) {
          String line;
          while ((line = br.readLine()) != null) {
            System.out.println(line);
          }
        }
        return false;
      }

    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  public boolean signUp(String userfield, String passfield) {

    try {
      URL url = new URL(
          "https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=AIzaSyCmH23aR74sjQ8bIIKqYtnVjE8jK481wVE");
      HttpURLConnection com = (HttpURLConnection) url.openConnection();
      com.setRequestMethod("POST");
      com.setRequestProperty("Content-Type", "application/json");
      com.setDoOutput(true);
      String payload = String.format(
          "{\"email\" : \"%s\",\"password\":\"%s\",\"returnSecureToken\":true}",
          userfield, passfield);
      OutputStream os = null;
      os = com.getOutputStream();
      os.write(payload.getBytes());
      int responseCode = com.getResponseCode();
      if (responseCode == 200) {
        // Logic Successful
        return true;
      } else {
        // Logic failed
        try (BufferedReader br = new BufferedReader(new InputStreamReader(com.getErrorStream()))) {
          String line;
          while ((line = br.readLine()) != null) {
            System.out.println(line);
          }
        }
        return false;
      }

    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }
}
