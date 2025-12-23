package com.library.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.library.model.Book;
import com.library.util.Logger;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class HttpClientService {

    private static final String BASE_URL = "http://localhost:8080/api/books";
    private static final Gson gson = new Gson();

    // POST - Add Book
    public static Book addBook(Book book) throws Exception {
        Logger.log("INFO", "Sending POST request to add book: " + book.getBookId());

        URL url = new URL(BASE_URL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        String jsonInputString = gson.toJson(book);

        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }

        int responseCode = conn.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_CREATED) {
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            Book addedBook = gson.fromJson(response.toString(), Book.class);
            Logger.log("INFO", "Book added successfully: " + addedBook.getBookId());
            return addedBook;
        } else {
            Logger.log("ERROR", "Failed to add book. Response code: " + responseCode);
            throw new Exception("Failed to add book. Response code: " + responseCode);
        }
    }

    // GET - Get Book by ID
    public static Book getBookById(String bookId) throws Exception {
        Logger.log("INFO", "Sending GET request for book ID: " + bookId);

        URL url = new URL(BASE_URL + "/" + bookId);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Accept", "application/json");

        int responseCode = conn.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            Book book = gson.fromJson(response.toString(), Book.class);
            Logger.log("INFO", "Book retrieved successfully: " + book.getBookId());
            return book;
        } else if (responseCode == HttpURLConnection.HTTP_NOT_FOUND) {
            Logger.log("WARNING", "Book not found with ID: " + bookId);
            throw new Exception("Book not found with ID: " + bookId);
        } else {
            Logger.log("ERROR", "Failed to retrieve book. Response code: " + responseCode);
            throw new Exception("Failed to retrieve book. Response code: " + responseCode);
        }
    }

    // GET - Get All Books
    public static List<Book> getAllBooks() throws Exception {
        Logger.log("INFO", "Sending GET request for all books");

        URL url = new URL(BASE_URL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Accept", "application/json");

        int responseCode = conn.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            List<Book> books = gson.fromJson(response.toString(),
                    new TypeToken<List<Book>>(){}.getType());
            Logger.log("INFO", "Retrieved " + books.size() + " books");
            return books;
        } else if (responseCode == HttpURLConnection.HTTP_NO_CONTENT) {
            Logger.log("INFO", "No books found in database");
            return new ArrayList<>();
        } else {
            Logger.log("ERROR", "Failed to retrieve books. Response code: " + responseCode);
            throw new Exception("Failed to retrieve books. Response code: " + responseCode);
        }
    }

    // PUT - Update Book
    public static Book updateBook(String bookId, Book book) throws Exception {
        Logger.log("INFO", "Sending PUT request to update book: " + bookId);

        URL url = new URL(BASE_URL + "/" + bookId);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("PUT");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        String jsonInputString = gson.toJson(book);

        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }

        int responseCode = conn.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            Book updatedBook = gson.fromJson(response.toString(), Book.class);
            Logger.log("INFO", "Book updated successfully: " + updatedBook.getBookId());
            return updatedBook;
        } else {
            Logger.log("ERROR", "Failed to update book. Response code: " + responseCode);
            throw new Exception("Failed to update book. Response code: " + responseCode);
        }
    }

    // DELETE - Delete Book
    public static void deleteBook(String bookId) throws Exception {
        Logger.log("INFO", "Sending DELETE request for book: " + bookId);

        URL url = new URL(BASE_URL + "/" + bookId);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("DELETE");

        int responseCode = conn.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_NO_CONTENT) {
            Logger.log("INFO", "Book deleted successfully: " + bookId);
        } else {
            Logger.log("ERROR", "Failed to delete book. Response code: " + responseCode);
            throw new Exception("Failed to delete book. Response code: " + responseCode);
        }
    }
}