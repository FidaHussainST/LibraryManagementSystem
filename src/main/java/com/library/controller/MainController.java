package com.library.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.library.util.Logger;

public class MainController {

    @FXML
    private void handleAddBook() {
        try {
            Logger.log("INFO", "Opening Add Book window");
            openWindow("add-book.fxml", "Add Book");
        } catch (Exception e) {
            Logger.log("ERROR", "Failed to open Add Book window: " + e.getMessage());
        }
    }

    @FXML
    private void handleViewBooks() {
        try {
            Logger.log("INFO", "Opening View Books window");
            openWindow("view-books.fxml", "View Books");
        } catch (Exception e) {
            Logger.log("ERROR", "Failed to open View Books window: " + e.getMessage());
        }
    }

    @FXML
    private void handleSearchBook() {
        try {
            Logger.log("INFO", "Opening Search Book window");
            openWindow("search-book.fxml", "Search Book");
        } catch (Exception e) {
            Logger.log("ERROR", "Failed to open Search Book window: " + e.getMessage());
        }
    }

    @FXML
    private void handleAbout() {
        try {
            Logger.log("INFO", "Opening About window");
            openWindow("about.fxml", "About");
        } catch (Exception e) {
            Logger.log("ERROR", "Failed to open About window: " + e.getMessage());
        }
    }

    @FXML
    private void handleExit() {
        Logger.log("INFO", "Exit requested by user");
        System.exit(0);
    }

    private void openWindow(String fxmlFile, String title) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/library/" + fxmlFile));
        Parent root = loader.load();
        Stage stage = new Stage();
        stage.setTitle(title);
        stage.setScene(new Scene(root));
        stage.show();
    }
}