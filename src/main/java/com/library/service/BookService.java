
package com.library.service;

import com.library.model.Book;
import com.library.util.Logger;
import java.util.ArrayList;
import java.util.List;

public class BookService {
    private static BookService instance;
    private List<Book> books;

    private BookService() {
        books = new ArrayList<>();
        Logger.log("INFO", "BookService initialized");
    }

    public static BookService getInstance() {
        if (instance == null) {
            instance = new BookService();
        }
        return instance;
    }

    public void addBook(Book book) throws Exception {
        if (book == null) {
            throw new Exception("Book cannot be null");
        }
        if (book.getBookId() == null || book.getBookId().trim().isEmpty()) {
            throw new Exception("Book ID cannot be empty");
        }
        if (findBookById(book.getBookId()) != null) {
            throw new Exception("Book with ID " + book.getBookId() + " already exists");
        }
        books.add(book);
        Logger.log("INFO", "Book added: " + book.toString());
    }

    public void updateBook(String bookId, Book updatedBook) throws Exception {
        Book book = findBookById(bookId);
        if (book == null) {
            throw new Exception("Book with ID " + bookId + " not found");
        }
        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setIsbn(updatedBook.getIsbn());
        book.setPublicationYear(updatedBook.getPublicationYear());
        book.setGenre(updatedBook.getGenre());
        book.setAvailableCopies(updatedBook.getAvailableCopies());
        Logger.log("INFO", "Book updated: " + book.toString());
    }

    public void deleteBook(String bookId) throws Exception {
        Book book = findBookById(bookId);
        if (book == null) {
            throw new Exception("Book with ID " + bookId + " not found");
        }
        books.remove(book);
        Logger.log("INFO", "Book deleted: ID = " + bookId);
    }

    public Book findBookById(String bookId) {
        return books.stream()
                .filter(b -> b.getBookId().equals(bookId))
                .findFirst()
                .orElse(null);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
}