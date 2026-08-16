package com.library.dao;

import com.library.model.Book;

public class TestBookDAO {

    public static void main(String[] args) {

        BookDAO bookDAO = new BookDAO();

        // Update the book whose book_id is 1
        Book book = new Book(
                1,
                "Java Programming 8th Edition",
                "Herbert Schildt",
                "Programming",
                "9781234567890",
                10,
                10
        );

        boolean result = bookDAO.updateBook(book);

        if (result) {
            System.out.println("Book updated successfully!");
        } else {
            System.out.println("Failed to update book.");
        }
    }
}