package com.library.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import com.library.model.Book;
import com.library.service.HttpClientService;
import com.library.util.Logger;

import java.util.List;

public class ViewBooksController {

    @FXML
    private TableView<Book> bookTable;
    @FXML
    private TableColumn<Book, String> bookIdColumn;
    @FXML
    private TableColumn<Book, String> titleColumn;
    @FXML
    private TableColumn<Book, String> authorColumn;
    @FXML
    private TableColumn<Book, String> isbnColumn;
    @FXML
    private TableColumn<Book, Integer> publicationYearColumn;
    @FXML
    private TableColumn<Book, String> genreColumn;
    @FXML
    private TableColumn<Book, Integer> availableCopiesColumn;

    private ObservableList<Book> bookList;

    @FXML
    private void initialize() {
        bookIdColumn.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        isbnColumn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        publicationYearColumn.setCellValueFactory(new PropertyValueFactory<>("publicationYear"));
        genreColumn.setCellValueFactory(new PropertyValueFactory<>("genre"));
        availableCopiesColumn.setCellValueFactory(new PropertyValueFactory<>("availableCopies"));

        loadBooks();
    }

    private void loadBooks() {
        try {
            List<Book> books = HttpClientService.getAllBooks();
            bookList = FXCollections.observableArrayList(books);
            bookTable.setItems(bookList);
            Logger.log("INFO", "Books list loaded from server: " + bookList.size() + " books");
        } catch (Exception e) {
            Logger.log("ERROR", "Failed to load books: " + e.getMessage());
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to load books from server: " + e.getMessage());
        }
    }

    @FXML
    private void handleEdit() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a book to edit");
            return;
        }

        try {
            Logger.log("INFO", "Opening Edit Book window for ID: " + selected.getBookId());
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/library/edit-book.fxml"));
            Parent root = loader.load();

            EditBookController controller = loader.getController();
            controller.setBook(selected);

            Stage stage = new Stage();
            stage.setTitle("Edit Book");
            stage.setScene(new Scene(root));
            stage.showAndWait();

            loadBooks();
        } catch (Exception e) {
            Logger.log("ERROR", "Failed to open Edit Book window: " + e.getMessage());
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to open edit window");
        }
    }

    @FXML
    private void handleDelete() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a book to delete");
            return;
        }

        try {
            HttpClientService.deleteBook(selected.getBookId());
            showAlert(Alert.AlertType.INFORMATION, "Success", "Book deleted successfully from database!");
            loadBooks();
        } catch (Exception e) {
            Logger.log("ERROR", "Failed to delete book: " + e.getMessage());
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void handleRefresh() {
        loadBooks();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}