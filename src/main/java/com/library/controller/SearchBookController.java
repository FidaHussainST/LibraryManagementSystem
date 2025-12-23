package com.library.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import com.library.model.Book;
import com.library.service.HttpClientService;
import com.library.util.Logger;

public class SearchBookController {

    @FXML
    private TextField searchIdField;
    @FXML
    private Label resultBookIdLabel;
    @FXML
    private Label resultTitleLabel;
    @FXML
    private Label resultAuthorLabel;
    @FXML
    private Label resultIsbnLabel;
    @FXML
    private Label resultYearLabel;
    @FXML
    private Label resultGenreLabel;
    @FXML
    private Label resultCopiesLabel;

    @FXML
    private void handleSearch() {
        try {
            String bookId = searchIdField.getText();

            if (bookId.trim().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Warning", "Please enter a book ID to search");
                return;
            }

            Book book = HttpClientService.getBookById(bookId);

            resultBookIdLabel.setText(book.getBookId());
            resultTitleLabel.setText(book.getTitle());
            resultAuthorLabel.setText(book.getAuthor());
            resultIsbnLabel.setText(book.getIsbn());
            resultYearLabel.setText(String.valueOf(book.getPublicationYear()));
            resultGenreLabel.setText(book.getGenre());
            resultCopiesLabel.setText(String.valueOf(book.getAvailableCopies()));

            Logger.log("INFO", "Book found: " + book.getBookId());

        } catch (Exception e) {
            Logger.log("WARNING", "Book not found: " + e.getMessage());
            clearResults();
            showAlert(Alert.AlertType.ERROR, "Not Found", e.getMessage());
        }
    }

    @FXML
    private void handleClear() {
        searchIdField.clear();
        clearResults();
    }

    private void clearResults() {
        resultBookIdLabel.setText("");
        resultTitleLabel.setText("");
        resultAuthorLabel.setText("");
        resultIsbnLabel.setText("");
        resultYearLabel.setText("");
        resultGenreLabel.setText("");
        resultCopiesLabel.setText("");
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}