package com.isl;

import com.isl.ui.LoginScreen;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        LoginScreen loginScreen = new LoginScreen();
        loginScreen.show(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}