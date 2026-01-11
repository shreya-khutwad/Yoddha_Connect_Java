// // package navigation.View;

// // import javafx.application.Application;
// // import javafx.geometry.Insets;
// // import javafx.geometry.Pos;
// // import javafx.scene.Parent;
// // import javafx.scene.Scene;
// // import javafx.scene.control.Button;
// // import javafx.scene.control.Label;
// // import javafx.scene.control.ScrollPane;
// // import javafx.scene.image.Image;
// // import javafx.scene.image.ImageView;
// // import javafx.scene.layout.*;
// // import javafx.scene.paint.Color;
// // import javafx.scene.text.Font;
// // import javafx.scene.text.FontWeight;
// // import javafx.scene.text.TextAlignment;
// // import javafx.stage.Stage;

// // public class about {

// //   Stage aboutusStage;

// //   public void setAboutusStage(Stage aboutusStage) {
// //     this.aboutusStage = aboutusStage;
// //   }

// //   public void setAboutuScene(Scene aboutuScene) {
// //     this.aboutuScene = aboutuScene;
// //   }

// //   Scene aboutuScene;

// //   public VBox createaboutus(Runnable thread) {
// //     // Main container
// //     VBox mainContainer = new VBox();
// //     mainContainer.setAlignment(Pos.TOP_CENTER);
// //     mainContainer.setSpacing(20);
// //     mainContainer.setPadding(new Insets(20));
// //     mainContainer.setStyle("-fx-background-color: #f0f8ff;");

// //     Button backButton = new Button("← Back");
// //     backButton.setAlignment(Pos.TOP_LEFT);
// //     backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
// //     backButton.setStyle(
// //         "-fx-background-color: #ffffff;" +
// //             "-fx-border-radius: 6;" +
// //             "-fx-background-radius: 6;" +
// //             "-fx-padding: 4 10 4 10;" +
// //             "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 4, 0, 0, 1);");
// //     backButton.setOnAction(e -> {
// //       thread.run();
// //     });
// //     HBox hb1 = new HBox(backButton);
// //     VBox header = createHeader();
// //     // Header section

// //     // About Project sectio
// //     VBox aboutProject = createCard("About the Project",
// //         "Yodha Connect is a modern Police Service Management System aimed at transforming how police services operate and interact with the community.\n\n"
// //             +
// //             "The platform integrates:\n" +
// //             "• Emergency alerts system\n" +
// //             "• Real-time location tracking\n" +
// //             "• FIR management portal\n" +
// //             "• Duty scheduling tools\n" +
// //             "• Centralized digital dashboard\n\n" +
// //             "Built with a vision to accelerate response time and boost transparency, Yodha Connect makes policing smarter, faster, and more reliable.");

// //     // About Core2Web section
// //     VBox aboutCore2Web = createCard("About Core2Web",
// //         "Core2Web has provided us with a phenomenal foundation to master real-world project development.\n\n" +
// //             "Key benefits we gained:\n" +
// //             "• Hands-on experience with industry-standard practices\n" +
// //             "• Expert guidance from Shashi Sir\n" +
// //             "• Mentorship from Dhanashri Ma'am\n" +
// //             "• Practical solutions to technical challenges\n" +
// //             "• Professional growth as developers\n\n" +
// //             "The institute's approach helped us transform theoretical knowledge into practical implementation.");

// //     // Team members section
// //     VBox teamSection = createTeamSection();

// //     // Add all sections to main container
// //     mainContainer.getChildren().addAll(hb1, header, aboutProject, aboutCore2Web, teamSection);

// //     // Create scroll pane
// //     ScrollPane scrollPane = new ScrollPane(mainContainer);
// //     scrollPane.setFitToWidth(true);
// //     scrollPane.setStyle("-fx-background: #f0f8ff; -fx-border-color: #f0f8ff;");
// //     scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

// //     VBox vb = new VBox(scrollPane);
// //     return vb;
// //   }

// //   private VBox createHeader() {
// //     VBox header = new VBox();
// //     header.setAlignment(Pos.CENTER);
// //     header.setSpacing(10);
// //     header.setPadding(new Insets(20));
// //     header.setStyle("-fx-background-color: linear-gradient(to right, #4c85eeff, #a3bae2ff); " +
// //         "-fx-background-radius: 0 0 15 15; " +
// //         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 4);");

// //     // Logo and institute name
// //     HBox logoContainer = new HBox();
// //     logoContainer.setAlignment(Pos.CENTER);
// //     logoContainer.setSpacing(15);

// //     // Replace with your actual logo path
// //     ImageView logo = new ImageView(new Image("Assets/image/c2w.jpg"));
// //     // ImageView logo1 = new ImageView(new Image("shashisir.jpg"));

// //     logo.setFitHeight(70);
// //     logo.setFitWidth(70);

// //     logo.setPreserveRatio(true);

// //     Label instituteName = new Label("Core2Web Institute");
// //     instituteName.setFont(Font.font("Arial", FontWeight.BOLD, 24));
// //     instituteName.setTextFill(Color.WHITE);

// //     logoContainer.getChildren().addAll(logo, instituteName);

// //     // Project name
// //     Label projectName = new Label("Yodha Connect");
// //     projectName.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 36));
// //     projectName.setTextFill(Color.WHITE);
// //     projectName.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 5, 0, 1, 1);");

// //     // Project motto
// //     Label motto = new Label("\"Digitalizing Duty, Enhancing Trust with Transparent Policing\"");
// //     motto.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
// //     motto.setTextFill(Color.WHITE);
// //     motto.setStyle("-fx-font-style: italic;");

// //     // Slogan
// //     Label slogan = new Label("\"Strength in unity, precision in action, justice in every step.\"");
// //     slogan.setFont(Font.font("Arial", FontWeight.MEDIUM, 14));
// //     slogan.setTextFill(Color.WHITE);
// //     slogan.setStyle("-fx-background-color: rgba(255,255,255,0.2); " +
// //         "-fx-background-radius: 15; " +
// //         "-fx-padding: 8 20;");

// //     header.getChildren().addAll(logoContainer, projectName, motto, slogan);
// //     return header;
// //   }

// //   private VBox createCard(String title, String content) {
// //     VBox card = new VBox();
// //     card.setSpacing(10);
// //     card.setPadding(new Insets(20));
// //     card.setStyle("-fx-background-color: white; " +
// //         "-fx-background-radius: 10; " +
// //         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2); " +
// //         "-fx-border-width: 0 0 0 5; " +
// //         "-fx-border-color: #1e3c72; " +
// //         "-fx-border-radius: 5;");

// //     Label titleLabel = new Label(title);
// //     titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
// //     titleLabel.setTextFill(Color.web("#1e3c72"));
// //     titleLabel.setStyle("-fx-border-width: 0 0 2 0; " +
// //         "-fx-border-color: #e8f0fe; " +
// //         "-fx-padding: 0 0 10 0;");

// //     Label contentLabel = new Label(content);
// //     contentLabel.setWrapText(true);
// //     contentLabel.setFont(Font.font("Arial", 14));
// //     contentLabel.setLineSpacing(5);
// //     contentLabel.setTextAlignment(TextAlignment.JUSTIFY);

// //     // Make content label take available width
// //     contentLabel.setMaxWidth(Double.MAX_VALUE);
// //     HBox.setHgrow(contentLabel, Priority.ALWAYS);

// //     card.getChildren().addAll(titleLabel, contentLabel);
// //     return card;
// //   }

// //   private VBox createTeamSection() {
// //     VBox teamSection = createCard("Our Team", "Individuals behind Yodha Connect:");

// //     FlowPane teamGrid = new FlowPane();
// //     teamGrid.setHgap(20);
// //     teamGrid.setVgap(20);
// //     teamGrid.setPadding(new Insets(10));
// //     teamGrid.setAlignment(Pos.CENTER);

// //     // Team members
// //     String[] teamMembers = {
// //         "Shreya Khutwad",
// //         "Dhanashri Mali",
// //         "Sayali Shilimkar",
// //         "Komal Ghadge"
// //     };

// //     for (String member : teamMembers) {
// //       VBox memberCard = new VBox();
// //       memberCard.setAlignment(Pos.CENTER);
// //       memberCard.setSpacing(5);
// //       memberCard.setPadding(new Insets(15));
// //       memberCard.setStyle("-fx-background-color: #e8f0fe; " +
// //           "-fx-background-radius: 8; " +
// //           "-fx-pref-width: 180; " +
// //           "-fx-pref-height: 80;");
// //       memberCard.setOnMouseEntered(e -> memberCard.setStyle("-fx-background-color: #d0e0f8; " +
// //           "-fx-background-radius: 8; " +
// //           "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 3);"));
// //       memberCard.setOnMouseExited(e -> memberCard.setStyle("-fx-background-color: #e8f0fe; " +
// //           "-fx-background-radius: 8; " +
// //           "-fx-effect: none;"));

// //       Label nameLabel = new Label(member);
// //       nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
// //       nameLabel.setTextFill(Color.web("#1e3c72"));

// //       Label roleLabel = new Label("Team Member");
// //       roleLabel.setFont(Font.font("Arial", 12));

// //       memberCard.getChildren().addAll(nameLabel, roleLabel);
// //       teamGrid.getChildren().add(memberCard);
// //     }

// //     teamSection.getChildren().add(teamGrid);
// //     return teamSection;
// //   }
// // }

// package navigation.View;

// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.TextAlignment;
// import javafx.stage.Stage;

// public class about {

//         Stage abouStage;
//         Scene aboutScene;

//         public void setAbouStage(Stage abouStage) {
//                 this.abouStage = abouStage;
//         }

//         public void setAboutScene(Scene aboutScene) {
//                 this.aboutScene = aboutScene;
//         }

//         public Parent createaboutus(Runnable thread) {
//                 // Main container
//                 VBox mainContainer = new VBox();
//                 mainContainer.setAlignment(Pos.TOP_CENTER);
//                 mainContainer.setSpacing(20);
//                 mainContainer.setPadding(new Insets(20));
//                 mainContainer.setStyle("-fx-background-color: #f0f8ff;");

//                 // Header section
//                 VBox header = createHeader();

//                 // About Project section
//                 VBox aboutProject = createCard("About the Project",
//                                 "Yodha Connect is a modern Police Service Management System aimed at transforming how police services operate and interact with the community.\n\n"
//                                                 +
//                                                 "The platform integrates:\n" +
//                                                 "• Emergency alerts system\n" +
//                                                 "• Real-time location tracking\n" +
//                                                 "• FIR management portal\n" +
//                                                 "• Duty scheduling tools\n" +
//                                                 "• Centralized digital dashboard\n\n" +
//                                                 "Built with a vision to accelerate response time and boost transparency, Yodha Connect makes policing smarter, faster, and more reliable.");

//                 // About Core2Web section
//                 VBox aboutCore2Web = createCard("About Core2Web",
//                                 "Core2Web has provided us with a phenomenal foundation to master real-world project development.\n\n"
//                                                 +
//                                                 "Key benefits we gained:\n" +
//                                                 "• Hands-on experience with industry-standard practices\n" +
//                                                 "• Expert guidance from Shashi Sir,Sachin Sir,Pramod Sir\n" +
//                                                 "• Mentorship from Dhanashri Di \n" +
//                                                 "• Practical solutions to technical challenges\n" +
//                                                 "• Professional growth as developers\n\n" +
//                                                 "The Super-X platform helped us transform theoretical knowledge into practical implementation o solve real world problems.");

//                 // Team members section
//                 VBox teamSection = createTeamSection();

//                 // Add all sections to main container
//                 mainContainer.getChildren().addAll(header, aboutProject, aboutCore2Web, teamSection);

//                 // Create scroll pane
//                 ScrollPane scrollPane = new ScrollPane(mainContainer);
//                 scrollPane.setFitToWidth(true);
//                 scrollPane.setStyle("-fx-background: #f0f8ff; -fx-border-color: #f0f8ff;");
//                 scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

//                 VBox vb = new VBox(scrollPane);
//                 return vb;
//         }

//         private VBox createHeader() {
//                 VBox header = new VBox();
//                 header.setAlignment(Pos.CENTER); // This VBox acts as the outer container for styling
//                 header.setPadding(new Insets(10));
//                 header.setStyle("-fx-background-color: linear-gradient(to right, #5988e0ff, #cad9f3ff); " +
//                                 "-fx-background-radius: 0 0 15 15; " +
//                                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 4);");

//                 // HBox to hold the left-aligned content and the right-aligned logo1
//                 HBox contentLayout = new HBox();
//                 contentLayout.setAlignment(Pos.CENTER); // Align content to the left
//                 contentLayout.setSpacing(10); // Space between left content and logo1

//                 // VBox for all the left-aligned text content
//                 VBox leftContent = new VBox();
//                 leftContent.setAlignment(Pos.CENTER);
//                 leftContent.setSpacing(27);
//                 HBox.setHgrow(leftContent, Priority.ALWAYS); // Allow leftContent to grow and push logo1 to the right

//                 // Logo and institute name
//                 HBox logoContainer = new HBox();
//                 logoContainer.setAlignment(Pos.CENTER);
//                 logoContainer.setSpacing(20);

//                 // Replace with your actual logo path
//                 ImageView logo = new ImageView(new Image("Assets/image/logo_c2w-removebg-preview.png"));
//                 logo.setFitHeight(70);
//                 logo.setFitWidth(70);
//                 logo.setPreserveRatio(true);

//                 Label instituteName = new Label("Core2Web Institute");
//                 instituteName.setFont(Font.font("Arial", FontWeight.BOLD, 24));
//                 instituteName.setTextFill(Color.WHITE);

//                 logoContainer.getChildren().addAll(logo, instituteName);

//                 // Project name
//                 Label projectName = new Label("Yodha Connect");
//                 projectName.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 36));
//                 projectName.setTextFill(Color.WHITE);
//                 projectName.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 5, 0, 1, 1);");

//                 // Project motto
//                 Label motto = new Label("\"Digitalizing Duty, Enhancing Trust with Transparent Policing!!\"");
//                 motto.setFont(Font.font("Arial", FontWeight.NORMAL, 20));
//                 motto.setTextFill(Color.WHITE);
//                 motto.setStyle("-fx-font-style: italic;");

//                 // Slogan
//                 Label slogan = new Label("\"Strength in unity, precision in action, justice in every step.\"");
//                 slogan.setFont(Font.font("Arial", FontWeight.MEDIUM, 17));
//                 slogan.setTextFill(Color.WHITE);
//                 slogan.setStyle("-fx-background-color: rgba(255,255,255,0.2); " +
//                                 "-fx-background-radius: 15; " +
//                                 "-fx-padding: 8 20;");

//                 // Add all left-aligned elements to leftContent VBox
//                 leftContent.getChildren().addAll(logoContainer, projectName, motto, slogan);

//                 // logo1 image (to be placed on the right)
//                 ImageView logo1 = new ImageView(new Image("Assets/image/shashisir-removebg-preview.png"));
//                 logo1.setFitHeight(360);
//                 logo1.setFitWidth(360);
//                 logo1.setPreserveRatio(true);
//                 // logo1.setAlignment();

//                 // Add leftContent and logo1 to the main contentLayout HBox
//                 contentLayout.getChildren().addAll(leftContent, logo1);

//                 // Add the contentLayout HBox to the outer header VBox
//                 header.getChildren().add(contentLayout);
//                 return header;
//         }

//         private VBox createCard(String title, String content) {
//                 VBox card = new VBox();
//                 card.setSpacing(10);
//                 card.setPadding(new Insets(20));
//                 card.setStyle("-fx-background-color: white; " +
//                                 "-fx-background-radius: 10; " +
//                                 "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2); " +
//                                 "-fx-border-width: 0 0 0 5; " +
//                                 "-fx-border-color: #1e3c72; " +
//                                 "-fx-border-radius: 5;");

//                 Label titleLabel = new Label(title);
//                 titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
//                 titleLabel.setTextFill(Color.web("#1e3c72"));
//                 titleLabel.setStyle("-fx-border-width: 0 0 2 0; " +
//                                 "-fx-border-color: #e8f0fe; " +
//                                 "-fx-padding: 0 0 10 0;");

//                 Label contentLabel = new Label(content);
//                 contentLabel.setWrapText(true);
//                 contentLabel.setFont(Font.font("Arial", 14));
//                 contentLabel.setLineSpacing(5);
//                 contentLabel.setTextAlignment(TextAlignment.JUSTIFY);

//                 // Make content label take available width
//                 contentLabel.setMaxWidth(Double.MAX_VALUE);
//                 HBox.setHgrow(contentLabel, Priority.ALWAYS);

//                 card.getChildren().addAll(titleLabel, contentLabel);
//                 return card;
//         }

//         private VBox createTeamSection() {
//                 VBox teamSection = createCard("Our Team", "Individuals behind Yodha Connect:");

//                 FlowPane teamGrid = new FlowPane();
//                 teamGrid.setHgap(20);
//                 teamGrid.setVgap(20);
//                 teamGrid.setPadding(new Insets(10));
//                 teamGrid.setAlignment(Pos.CENTER);

//                 // Team members
//                 String[] teamMembers = {
//                                 "Shreya Khutwad",
//                                 "Dhanashri Mali",
//                                 "Sayali Shilimkar",
//                                 "Komal Ghadge"
//                 };

//                 for (String member : teamMembers) {
//                         VBox memberCard = new VBox();
//                         memberCard.setAlignment(Pos.CENTER);
//                         memberCard.setSpacing(5);
//                         memberCard.setPadding(new Insets(15));
//                         memberCard.setStyle("-fx-background-color: #e8f0fe; " +
//                                         "-fx-background-radius: 8; " +
//                                         "-fx-pref-width: 180; " +
//                                         "-fx-pref-height: 80;");
//                         memberCard.setOnMouseEntered(e -> memberCard.setStyle("-fx-background-color: #d0e0f8; " +
//                                         "-fx-background-radius: 8; " +
//                                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 3);"));
//                         memberCard.setOnMouseExited(e -> memberCard.setStyle("-fx-background-color: #e8f0fe; " +
//                                         "-fx-background-radius: 8; " +
//                                         "-fx-effect: none;"));

//                         Label nameLabel = new Label(member);
//                         nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
//                         nameLabel.setTextFill(Color.web("#1e3c72"));

//                         Label roleLabel = new Label("Team Member");
//                         roleLabel.setFont(Font.font("Arial", 12));

//                         memberCard.getChildren().addAll(nameLabel, roleLabel);
//                         teamGrid.getChildren().add(memberCard);
//                 }

//                 teamSection.getChildren().add(teamGrid);
//                 return teamSection;
//         }

// }

package navigation.View;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class about {

        Stage abouStage;
        Scene aboutScene;

        public void setAbouStage(Stage abouStage) {
                this.abouStage = abouStage;
        }

        public void setAboutScene(Scene aboutScene) {
                this.aboutScene = aboutScene;
        }

        public Parent createaboutus(Runnable thread) {
                // Main container
                VBox mainContainer = new VBox();
                mainContainer.setAlignment(Pos.TOP_CENTER);
                mainContainer.setSpacing(20);
                mainContainer.setPadding(new Insets(20));
                mainContainer.setStyle("-fx-background-color: #f0f8ff;");

                // Animate the main container to fade in
                FadeTransition fadeIn = new FadeTransition(Duration.millis(1000), mainContainer);
                fadeIn.setFromValue(0.0);
                fadeIn.setToValue(1.0);
                fadeIn.play();

                // Header section
                VBox header = createHeader();

                Button backButton = new Button("← Back");
                // backButton.setAlignment(Pos.TOP_LEFT); // Alignment should be set on the
                // parent container if in HBox/VBox
                backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
                backButton.setStyle(
                                "-fx-background-color: transparent;" + // Make background transparent
                                                "-fx-border-color: #1a3e72" + // Optional: Add a subtle white border for
                                                                              // visibility
                                                "-fx-border-width: 1px;" + // Border width
                                                "-fx-border-radius: 6;" +
                                                "-fx-background-radius: 6;" +
                                                "-fx-padding: 4 10 4 10;" +
                                                "-fx-text-fill: black;" + // Crucial: Make text white for visibility on
                                                                          // dark backgrounds
                                                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);" // Slightly
                                                                                                                       // adjusted
                                                                                                                       // shadow
                                                                                                                       // for
                                                                                                                       // transparency
                );

                // Optional: Add hover effects for a better user experience
                backButton.setOnMouseEntered(e -> {
                        backButton.setStyle(
                                        "-fx-background-color: rgba(255, 255, 255, 0.1);" + // Slight white background
                                                                                            // on hover
                                                        "-fx-border-color: white;" + // Solid white border on hover
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 6;" +
                                                        "-fx-background-radius: 6;" +
                                                        "-fx-padding: 4 10 4 10;" +
                                                        "-fx-text-fill: black;" +
                                                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 6, 0, 0, 2);" // More
                                                                                                                               // pronounced
                                                                                                                               // shadow
                        );
                });

                backButton.setOnMouseExited(e -> {
                        backButton.setStyle(
                                        "-fx-background-color: transparent;" + // Revert to transparent
                                                        "-fx-border-color: rgba(0, 0, 0, 0.5);" + // Revert border
                                                        "-fx-border-width: 1px;" +
                                                        "-fx-border-radius: 6;" +
                                                        "-fx-background-radius: 6;" +
                                                        "-fx-padding: 4 10 4 10;" +
                                                        "-fx-text-fill: black;" +
                                                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 4, 0, 0, 1);" // Revert
                                                                                                                               // shadow
                        );
                });

                backButton.setOnAction(e -> {
                        thread.run();
                });

                // About Project section
                VBox aboutProject = createCard("About the Project",
                                "Yodha Connect is a modern Police Service Management System aimed at transforming how police services operate and interact with the community.\n\n"
                                                + "The platform integrates:\n"
                                                + "• Emergency alerts system\n"
                                                + "• Real-time location tracking\n"
                                                + "• FIR management portal\n"
                                                + "• Duty scheduling tools\n"
                                                + "• Centralized digital dashboard\n\n"
                                                + "Built with a vision to accelerate response time and boost transparency, Yodha Connect makes policing smarter, faster, and more reliable.");

                // About Core2Web section
                VBox aboutCore2Web = createCard("About Core2Web",
                                "Core2Web has provided us with a phenomenal foundation to master real-world project development.\n\n"
                                                + "Key benefits we gained:\n"
                                                + "• Hands-on experience with industry-standard practices\n"
                                                + "• Expert guidance from Shashi Sir, Sachin Sir, Pramod Sir\n"
                                                + "• Mentorship from Dhanashri Di \n"
                                                + "• Practical solutions to technical challenges\n"
                                                + "• Professional growth as developers\n\n"
                                                + "The Super-X platform helped us transform theoretical knowledge into practical implementation o solve real world problems.");

                // Team members section
                VBox teamSection = createTeamSection();

                VBox vb = new VBox(backButton);
                // Add all sections to main container
                mainContainer.getChildren().addAll(vb, header, aboutProject, aboutCore2Web, teamSection);

                // Create scroll pane
                ScrollPane scrollPane = new ScrollPane(mainContainer);
                scrollPane.setFitToWidth(true);
                scrollPane.setStyle("-fx-background-color: #f0f8ff; -fx-border-color: #f0f8ff;");
                scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

                VBox vb1 = new VBox(scrollPane);
                return vb1;
        }

        private VBox createHeader() {
                VBox header = new VBox();
                header.setAlignment(Pos.CENTER);
                header.setPadding(new Insets(10));
                header.setStyle("-fx-background-color: linear-gradient(to right, #5988e0ff, #cad9f3ff); " +
                                "-fx-background-radius: 0 0 15 15; " +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 4);");

                HBox contentLayout = new HBox();
                contentLayout.setAlignment(Pos.CENTER);
                contentLayout.setSpacing(10);

                VBox leftContent = new VBox();
                leftContent.setAlignment(Pos.CENTER);
                leftContent.setSpacing(15);
                leftContent.setPadding(new Insets(20));
                HBox.setHgrow(leftContent, Priority.ALWAYS);

                HBox logoContainer = new HBox();
                logoContainer.setAlignment(Pos.CENTER);
                logoContainer.setSpacing(20);

                ImageView logo = new ImageView(new Image("Assets/image/logo_c2w-removebg-preview.png"));
                logo.setFitHeight(70);
                logo.setFitWidth(70);
                logo.setPreserveRatio(true);
                logo.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 5, 0, 1, 1);");

                Label instituteName = new Label("Core2Web Institute");
                instituteName.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                instituteName.setTextFill(Color.WHITE);

                logoContainer.getChildren().addAll(logo, instituteName);

                Label projectName = new Label("Yodha Connect");
                projectName.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 36));
                projectName.setTextFill(Color.WHITE);
                projectName.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 5, 0, 1, 1);");

                Label motto = new Label("\"Digitalizing Duty, Enhancing Trust with Transparent Policing!!\"");
                motto.setFont(Font.font("Arial", FontWeight.NORMAL, 20));
                motto.setTextFill(Color.WHITE);
                motto.setStyle("-fx-font-style: italic;");

                Label slogan = new Label("\"Know the Code , till the Core\"");
                slogan.setFont(Font.font("Arial", FontWeight.MEDIUM, 17));
                slogan.setTextFill(Color.WHITE);
                slogan.setStyle("-fx-background-color: rgba(255,255,255,0.2); " +
                                "-fx-background-radius: 15; " +
                                "-fx-padding: 8 20;");

                leftContent.getChildren().addAll(logoContainer, projectName, motto, slogan);

                ImageView logo1 = new ImageView(new Image("Assets/image/shashisir-removebg-preview.png"));
                logo1.setFitHeight(360);
                logo1.setFitWidth(360);
                logo1.setPreserveRatio(true);
                logo1.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 10, 0, 0, 2);");

                contentLayout.getChildren().addAll(leftContent, logo1);
                header.getChildren().add(contentLayout);
                return header;
        }

        private VBox createCard(String title, String content) {
                VBox card = new VBox();
                card.setSpacing(10);
                card.setPadding(new Insets(20));
                card.setStyle("-fx-background-color: white; " +
                                "-fx-background-radius: 10; " +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2); " +
                                "-fx-border-width: 0 0 0 5; " +
                                "-fx-border-color: #1e3c72; " +
                                "-fx-border-radius: 5;");

                Label titleLabel = new Label(title);
                titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
                titleLabel.setTextFill(Color.web("#1e3c72"));
                titleLabel.setStyle("-fx-border-width: 0 0 2 0; " +
                                "-fx-border-color: #e8f0fe; " +
                                "-fx-padding: 0 0 10 0;");

                Label contentLabel = new Label(content);
                contentLabel.setWrapText(true);
                contentLabel.setFont(Font.font("Arial", 14));
                contentLabel.setLineSpacing(5);
                contentLabel.setTextAlignment(TextAlignment.JUSTIFY);
                contentLabel.setMaxWidth(Double.MAX_VALUE);
                HBox.setHgrow(contentLabel, Priority.ALWAYS);

                card.getChildren().addAll(titleLabel, contentLabel);

                // Add a scale transition for a hover effect
                ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(200), card);
                scaleTransition.setFromX(1.0);
                scaleTransition.setFromY(1.0);
                scaleTransition.setToX(1.01);
                scaleTransition.setToY(1.01);

                card.setOnMouseEntered(e -> scaleTransition.playFromStart());
                card.setOnMouseExited(e -> {
                        scaleTransition.setRate(-1); // Reverse the animation
                        scaleTransition.play();
                });

                return card;
        }

        private VBox createTeamSection() {
                VBox teamSection = new VBox();
                teamSection.setSpacing(10);
                teamSection.setPadding(new Insets(20));
                teamSection.setStyle("-fx-background-color: white; " +
                                "-fx-background-radius: 10; " +
                                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2); " +
                                "-fx-border-width: 0 0 0 5; " +
                                "-fx-border-color: #1e3c72; " +
                                "-fx-border-radius: 5;");

                Label sectionTitle = new Label("Our Team");
                sectionTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
                sectionTitle.setTextFill(Color.web("#1e3c72"));
                sectionTitle.setStyle("-fx-border-width: 0 0 2 0; " +
                                "-fx-border-color: #e8f0fe; " +
                                "-fx-padding: 0 0 10 0;");

                Label sectionContent = new Label("Individuals behind Yodha Connect:");
                sectionContent.setFont(Font.font("Arial", 14));
                sectionContent.setWrapText(true);
                sectionContent.setTextAlignment(TextAlignment.JUSTIFY);

                FlowPane teamGrid = new FlowPane();
                teamGrid.setHgap(20);
                teamGrid.setVgap(20);
                teamGrid.setPadding(new Insets(10));
                teamGrid.setAlignment(Pos.CENTER);

                String[] teamMembers = {
                                "Shreya Khutwad",
                                "Dhanashri Mali",
                                "Sayali Shilimkar",
                                "Komal Ghadge"
                };

                for (String member : teamMembers) {
                        VBox memberCard = new VBox();
                        memberCard.setAlignment(Pos.CENTER);
                        memberCard.setSpacing(5);
                        memberCard.setPadding(new Insets(15));
                        memberCard.setStyle("-fx-background-color: #e8f0fe; " +
                                        "-fx-background-radius: 8; " +
                                        "-fx-pref-width: 180; " +
                                        "-fx-pref-height: 80;");

                        // Mouse event handlers for hover effect
                        memberCard.setOnMouseEntered(e -> memberCard.setStyle("-fx-background-color: #d0e0f8; " +
                                        "-fx-background-radius: 8; " +
                                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 3);"));
                        memberCard.setOnMouseExited(e -> memberCard.setStyle("-fx-background-color: #e8f0fe; " +
                                        "-fx-background-radius: 8; " +
                                        "-fx-effect: none;"));

                        Label nameLabel = new Label(member);
                        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                        nameLabel.setTextFill(Color.web("#1e3c72"));

                        Label roleLabel = new Label("Team Member");
                        roleLabel.setFont(Font.font("Arial", 12));

                        memberCard.getChildren().addAll(nameLabel, roleLabel);
                        teamGrid.getChildren().add(memberCard);
                }

                teamSection.getChildren().addAll(sectionTitle, sectionContent, teamGrid);
                return teamSection;
        }
}