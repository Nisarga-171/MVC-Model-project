package com.library.controller;

import java.util.List;

import com.library.dao.BookDAO;
import com.library.model.Book;

public class BookController {

    private BookDAO bookDAO;

    public BookController() {
        bookDAO = new BookDAO();
    }

    public boolean addBook(Book book) {
        return bookDAO.addBook(book);
    }

    public List<Book> getAllBooks() {
        return bookDAO.getAllBooks();
    }

    public boolean updateBook(Book book) {
        return bookDAO.updateBook(book);
    }

    public boolean deleteBook(int bookId) {
        return bookDAO.deleteBook(bookId);
    }

    public List<Book> searchBooks(String title) {
        return bookDAO.searchBooks(title);
    }
}