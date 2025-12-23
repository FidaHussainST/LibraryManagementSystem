package com.library;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.library.util.Logger;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            Logger.log("INFO", "Application started");

            FXMLLoader loader = new FXMLLoader(getClass().getResource("main.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root, 800, 600);
            primaryStage.setTitle("Library Management System - Client");
            primaryStage.setScene(scene);
            primaryStage.show();

            Logger.log("INFO", "Main window displayed successfully");
        } catch (Exception e) {
            Logger.log("ERROR", "Failed to start application: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void stop() {
        Logger.log("INFO", "Application closed");
    }

    public static void main(String[] args) {
        launch(args);
    }
}