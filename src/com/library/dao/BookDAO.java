package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.library.model.Book;
import com.library.util.DBConnection;

public class BookDAO {

    // ==========================================
    // 1. ADD BOOK
    // ==========================================
    public boolean addBook(Book book) {

        String sql = "INSERT INTO book "
                   + "(title, author, category, isbn, quantity, available_quantity) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());
            statement.setString(3, book.getCategory());
            statement.setString(4, book.getIsbn());
            statement.setInt(5, book.getQuantity());
            statement.setInt(6, book.getAvailableQuantity());

            int rows = statement.executeUpdate();

            statement.close();
            connection.close();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // ==========================================
    // 2. VIEW ALL BOOKS
    // ==========================================
    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM book";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                Book book = new Book(
                        resultSet.getInt("book_id"),
                        resultSet.getString("title"),
                        resultSet.getString("author"),
                        resultSet.getString("category"),
                        resultSet.getString("isbn"),
                        resultSet.getInt("quantity"),
                        resultSet.getInt("available_quantity")
                );

                books.add(book);
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }


    // ==========================================
    // 3. UPDATE BOOK
    // ==========================================
    public boolean updateBook(Book book) {

        String sql = "UPDATE book SET "
                   + "title = ?, "
                   + "author = ?, "
                   + "category = ?, "
                   + "isbn = ?, "
                   + "quantity = ?, "
                   + "available_quantity = ? "
                   + "WHERE book_id = ?";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());
            statement.setString(3, book.getCategory());
            statement.setString(4, book.getIsbn());
            statement.setInt(5, book.getQuantity());
            statement.setInt(6, book.getAvailableQuantity());
            statement.setInt(7, book.getBookId());

            int rows = statement.executeUpdate();

            statement.close();
            connection.close();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // ==========================================
    // 4. DELETE BOOK
    // ==========================================
    public boolean deleteBook(int bookId) {

        String sql = "DELETE FROM book WHERE book_id = ?";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, bookId);

            int rows = statement.executeUpdate();

            statement.close();
            connection.close();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
 // ==========================================
 // 5. SEARCH BOOK BY TITLE
 // ==========================================
 public List<Book> searchBooks(String title) {

     List<Book> books = new ArrayList<>();

     String sql = "SELECT * FROM book WHERE title LIKE ?";

     try {
         Connection connection = DBConnection.getConnection();

         PreparedStatement statement = connection.prepareStatement(sql);

         statement.setString(1, "%" + title + "%");

         ResultSet resultSet = statement.executeQuery();

         while (resultSet.next()) {

             Book book = new Book(
                     resultSet.getInt("book_id"),
                     resultSet.getString("title"),
                     resultSet.getString("author"),
                     resultSet.getString("category"),
                     resultSet.getString("isbn"),
                     resultSet.getInt("quantity"),
                     resultSet.getInt("available_quantity")
             );

             books.add(book);
         }

         resultSet.close();
         statement.close();
         connection.close();

     } catch (SQLException e) {
         e.printStackTrace();
     }

     return books;
 }
}