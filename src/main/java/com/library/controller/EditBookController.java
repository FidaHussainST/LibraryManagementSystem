package com.library.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import com.library.model.Book;
import com.library.service.HttpClientService;
import com.library.util.Logger;

public class EditBookController {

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

    private Book currentBook;

    public void setBook(Book book) {
        this.currentBook = book;
        bookIdField.setText(book.getBookId());
        bookIdField.setEditable(false);
        titleField.setText(book.getTitle());
        authorField.setText(book.getAuthor());
        isbnField.setText(book.getIsbn());
        publicationYearField.setText(String.valueOf(book.getPublicationYear()));
        genreField.setText(book.getGenre());
        availableCopiesField.setText(String.valueOf(book.getAvailableCopies()));
    }

    @FXML
    private void handleUpdate() {
        try {
            String title = titleField.getText();
            String author = authorField.getText();
            String isbn = isbnField.getText();
            int publicationYear = Integer.parseInt(publicationYearField.getText());
            String genre = genreField.getText();
            int availableCopies = Integer.parseInt(availableCopiesField.getText());

            if (title.trim().isEmpty()) {
                throw new Exception("Title is required");
            }

            if (publicationYear < 1000 || publicationYear > 2100) {
                throw new Exception("Publication year must be between 1000 and 2100");
            }

            if (availableCopies < 0) {
                throw new Exception("Available copies cannot be negative");
            }

            Book updatedBook = new Book(currentBook.getBookId(), title, author, isbn,
                    publicationYear, genre, availableCopies);
            HttpClientService.updateBook(currentBook.getBookId(), updatedBook);

            showAlert(Alert.AlertType.INFORMATION, "Success", "Book updated successfully in database!");
            handleCancel();

        } catch (NumberFormatException e) {
            Logger.log("WARNING", "Invalid number format: " + e.getMessage());
            showAlert(Alert.AlertType.ERROR, "Error", "Please enter valid numeric values for year and copies");
        } catch (Exception e) {
            Logger.log("ERROR", "Failed to update book: " + e.getMessage());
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