package navigation;

import javafx.application.Application;
import navigation.Controller.FirebaseInitializer;
import navigation.View.User_Login;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello world!");
        FirebaseInitializer.initializeFirebase();
        Application.launch(User_Login.class, args);
    }
}