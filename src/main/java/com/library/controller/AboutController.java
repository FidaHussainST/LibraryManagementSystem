package com.library.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import com.library.util.Logger;

public class AboutController {

    @FXML
    private Button closeButton;

    @FXML
    private void initialize() {
        Logger.log("INFO", "About window opened");
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}