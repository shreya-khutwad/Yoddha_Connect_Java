// package navigation.View;

// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.layout.BorderPane;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.web.WebView;
// import javafx.stage.Stage;

// public class mapviewer {

//   Stage mapStage;
//   Scene mapScene;

//   public void setMapStage(Stage locatioScene) {
//     this.mapStage = locatioScene;
//   }

//   public void setMapScene(Scene mapScene) {
//     this.mapScene = mapScene;
//   }

//   public Parent createlocation(Runnable thread) {

//     mapStage.setTitle("JavaFX Map Integration");

//     Button backButton = new Button("← Back");
//     backButton.setMaxSize(150, 150);
//     backButton.setPrefSize(150, 150);
//     backButton.setEffect(new DropShadow());
//     backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
//     backButton.setStyle(
//         "-fx-background-color: #ffffff;" +
//             "-fx-border-radius: 6;" +
//             "-fx-background-radius: 6;" +
//             "-fx-padding: 4 10 4 10;" +
//             "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 4, 0, 0, 1);");
//     backButton.setOnAction(e -> {
//       thread.run();
//     });

//     BorderPane root = new BorderPane();
//     Scene scene = new Scene(root, 800, 600);

//     Button openMapBtn = new Button("Open Map");

//     // WebView to show the map
//     WebView webView = new WebView();
//     webView.setVisible(false); // hidden initially

//     openMapBtn.setOnAction(e -> {
//       webView.setVisible(true);
//       // Load the local HTML with map
//       webView.getEngine().loadContent(getMapHTML(), "text/html");
//     });

//     // Button backButton = new Button("← Back");
//     // backButton.setMaxSize(150, 150);
//     // backButton.setPrefSize(150, 150);
//     // backButton.setEffect(new DropShadow());
//     // backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
//     // backButton.setStyle(
//     // "-fx-background-color: #ffffff;" +
//     // "-fx-border-radius: 6;" +
//     // "-fx-background-radius: 6;" +
//     // "-fx-padding: 4 10 4 10;" +
//     // "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 4, 0, 0, 1);"
//     // );
//     // backButton.setOnAction(e ->{
//     // thread.run();
//     // });

//     root.setTop(openMapBtn);
//     root.setTop(backButton);
//     root.setCenter(webView);

//     mapStage.setScene(scene);
//     mapStage.show();
//     return webView;
//   }

//   // HTML content with OpenStreetMap and Leaflet.js
//   private String getMapHTML() {
//     return """
//             <!DOCTYPE html>
//             <html>
//             <head>
//               <meta charset="utf-8" />
//               <meta name="viewport" content="width=device-width, initial-scale=1.0">
//               <link rel="stylesheet" href="https://unpkg.com/leaflet/dist/leaflet.css" />
//               <style>
//                 #map { height: 100vh; width: 100%; }
//                 html, body { margin: 0; padding: 0; }
//               </style>
//             </head>
//             <body>
//               <div id="map"></div>
//               <script src="https://unpkg.com/leaflet/dist/leaflet.js"></script>
//               <script>
//                 var map = L.map('map').setView([19.0760, 72.8777], 10); // Mumbai coords
//                 L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
//                   attribution: '© OpenStreetMap contributors'
//                 }).addTo(map);
//                 L.marker([19.0760, 72.8777]).addTo(map)
//                   .bindPopup('You are here!')
//                   .openPopup();
//               </script>
//             </body>
//             </html>
//         """;
//   }
// }

package navigation.View;

//import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
//import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
//import javafx.stage.Stage;
import javafx.stage.Stage;

public class mapviewer {

  Stage mapStage;
  Scene mapScene;

  public void setMapStage(Stage mapStage) {
    this.mapStage = mapStage;
  }

  public void setMapScene(Scene mapScene) {
    this.mapScene = mapScene;
  }

  public VBox createLocationPage(Runnable thread) {
    TextField searchField = new TextField();
    searchField.setPromptText("Enter training place...");
    searchField.setStyle("-fx-font-size: 14px; -fx-padding: 6px;");

    Button searchButton = new Button("Show Location");
    searchButton.setStyle("-fx-background-color: #2E8B57; -fx-text-fill: white; -fx-font-size: 14px;");

    WebView webView = new WebView();
    WebEngine webEngine = webView.getEngine();

    searchButton.setOnAction(e -> {
      String place = searchField.getText().trim().replace(" ", "+");
      if (!place.isEmpty()) {
        String url = "https://www.google.com/maps/search/?api=1&query=" + place;
        webEngine.load(url);
      }
    });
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

    backButton.setStyle("-fx-background-color: #2E8B57; -fx-text-fill: white; -fx-font-size: 14px;");

    HBox searchBar = new HBox(35, backButton, searchField, searchButton);
    searchBar.setPadding(new Insets(10));
    searchBar.setAlignment(Pos.CENTER);
    VBox layout = new VBox(30, searchBar, webView);
    layout.setPadding(new Insets(20));
    layout.setStyle("-fx-background-color: #001f4d;");

    return layout;
  }
}
