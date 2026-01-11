package navigation.View;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

public class CitizenDashboard extends Application {

    private int newsIndex = 0;
    private final String[] newsData = {
            "🚨 Theft reported near City Mall",
            "🔥 Fire accident in Market Road",
            "👮 Police caught cyber fraud group",
            "⚖️ Court gives judgement on robbery case",
            "🚓 New traffic rules implemented"
    };

    @Override
    public void start(Stage stage) {
        // Sidebar container
        VBox sideBar = new VBox(30);
        sideBar.setPadding(new Insets(20));
        sideBar.setStyle("-fx-background-color: #1E3A8A;");
        sideBar.setPrefWidth(180);
        sideBar.setPrefHeight(100);
        sideBar.setAlignment(Pos.TOP_CENTER);

        // Profile Image (Circle)
        ImageView profilePic = new ImageView("https://www.w3schools.com/w3images/avatar2.png"); // replace with local
        profilePic.setFitWidth(80);
        profilePic.setFitHeight(80);

        Circle clip = new Circle(40, 40, 40);
        profilePic.setClip(clip);

        StackPane profileContainer = new StackPane(profilePic);
        profileContainer.setStyle("-fx-background-color: white; -fx-background-radius: 50%; -fx-padding: 5;");
        profileContainer.setMaxSize(100, 100);

        sideBar.getChildren().add(profileContainer);

        // Buttons
        String[] buttonNames = { "FIR", "Emergency", "Appointment", "Complaints", "Verification",
                "Notification", "Evidence Submission", "Community" };
        for (String name : buttonNames) {
            Button btn = new Button(name);
            btn.setPrefWidth(180);
            btn.setStyle(
                    "-fx-background-color: #2563EB; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 8;");
            btn.setOnMouseEntered(e -> btn.setStyle(
                    "-fx-background-color: #3B82F6; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 8;"));
            btn.setOnMouseExited(e -> btn.setStyle(
                    "-fx-background-color: #2563EB; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 8;"));
            sideBar.getChildren().add(btn);
        }

        // Live News Card (Auto Scroll)
        Label newsLabel = new Label(newsData[0]);
        newsLabel.setFont(Font.font("Arial", 18));
        newsLabel.setTextFill(Color.WHITE);

        StackPane newsCard = new StackPane(newsLabel);
        newsCard.setPrefHeight(200);
        newsCard.setStyle(
                "-fx-background-color: #2563EB; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10,0,0,5);");
        newsCard.setPadding(new Insets(15));

        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(3), e -> {
            newsIndex = (newsIndex + 1) % newsData.length;
            newsLabel.setText(newsData[newsIndex]);
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        // Line Chart (Crime Trends)
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Month");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Cases Reported");

        LineChart<String, Number> crimeChart = new LineChart<>(xAxis, yAxis);
        crimeChart.setTitle("Crime Trends 2025");
        crimeChart.setLegendVisible(true);
        crimeChart.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        // Theft Cases Data
        XYChart.Series<String, Number> theftSeries = new XYChart.Series<>();
        theftSeries.setName("Theft Cases");
        theftSeries.getData().add(new XYChart.Data<>("Jan", 30));
        theftSeries.getData().add(new XYChart.Data<>("Feb", 25));
        theftSeries.getData().add(new XYChart.Data<>("Mar", 40));
        theftSeries.getData().add(new XYChart.Data<>("Apr", 35));
        theftSeries.getData().add(new XYChart.Data<>("May", 50));

        // Fraud Cases Data
        XYChart.Series<String, Number> fraudSeries = new XYChart.Series<>();
        fraudSeries.setName("Fraud Cases");
        fraudSeries.getData().add(new XYChart.Data<>("Jan", 15));
        fraudSeries.getData().add(new XYChart.Data<>("Feb", 20));
        fraudSeries.getData().add(new XYChart.Data<>("Mar", 18));
        fraudSeries.getData().add(new XYChart.Data<>("Apr", 25));
        fraudSeries.getData().add(new XYChart.Data<>("May", 22));

        crimeChart.getData().addAll(theftSeries, fraudSeries);

        // Middle Layout
        VBox middleContent = new VBox(20, newsCard, crimeChart);
        middleContent.setPadding(new Insets(20));

        // Main Layout
        BorderPane root = new BorderPane();
        root.setLeft(sideBar);
        root.setCenter(middleContent);
        root.setStyle("-fx-background-color: #F3F4F6;");

        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("User Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}
