package com.library.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import com.library.model.Book;
import com.library.service.HttpClientService;
import com.library.util.Logger;

public class AddBookController {

    @FXML
    private TextField bookIdField;
    @FXML
    private TextField titleField;
    @FXML
    private TextField authorField;
    @FXML
    private TextField isbnField;
    @FXML
    private TextField publicationYearField;
    @FXML
    private TextField genreField;
    @FXML
    private TextField availableCopiesField;

    @FXML
    private void handleSave() {
        try {
            String bookId = bookIdField.getText();
            String title = titleField.getText();
            String author = authorField.getText();
            String isbn = isbnField.getText();
            int publicationYear = Integer.parseInt(publicationYearField.getText());
            String genre = genreField.getText();
            int availableCopies = Integer.parseInt(availableCopiesField.getText());

            if (bookId.trim().isEmpty() || title.trim().isEmpty()) {
                throw new Exception("Book ID and Title are required fields");
            }

            if (publicationYear < 1000 || publicationYear > 2100) {
                throw new Exception("Publication year must be between 1000 and 2100");
            }

            if (availableCopies < 0) {
                throw new Exception("Available copies cannot be negative");
            }

            Book book = new Book(bookId, title, author, isbn, publicationYear, genre, availableCopies);
            HttpClientService.addBook(book);

            showAlert(Alert.AlertType.INFORMATION, "Success", "Book added successfully to database!");
            handleCancel();

        } catch (NumberFormatException e) {
            Logger.log("WARNING", "Invalid number format: " + e.getMessage());
            showAlert(Alert.AlertType.ERROR, "Error", "Please enter valid numeric values for year and copies");
        } catch (Exception e) {
            Logger.log("ERROR", "Failed to add book: " + e.getMessage());
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void handleCancel() {
        Stage stage = (Stage) bookIdField.getScene().getWindow();
        stage.close();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}