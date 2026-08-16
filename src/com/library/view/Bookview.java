package com.library.view;

import java.util.List;
import java.util.Scanner;

import com.library.model.Book;

public class Bookview {

    private Scanner scanner;

    public Bookview(Scanner scanner) {
        this.scanner = scanner;
    }

    public void showBookMenu() {

        System.out.println();
        System.out.println("======================================");
        System.out.println("          BOOK MANAGEMENT");
        System.out.println("======================================");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Update Book");
        System.out.println("4. Delete Book");
        System.out.println("5. Search Book");
        System.out.println("6. Back");
        System.out.println("======================================");
        System.out.print("Enter your choice: ");
    }

    public int getMenuChoice() {
        return scanner.nextInt();
    }

    public Book getBookDetails() {

        scanner.nextLine();

        System.out.print("Enter Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Author: ");
        String author = scanner.nextLine();

        System.out.print("Enter Category: ");
        String category = scanner.nextLine();

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();

        return new Book(
                0,
                title,
                author,
                category,
                isbn,
                quantity,
                quantity
        );
    }

    public int getBookId() {

        System.out.print("Enter Book ID: ");
        return scanner.nextInt();
    }

    public Book getUpdatedBook(int bookId) {

        scanner.nextLine();

        System.out.print("Enter New Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter New Author: ");
        String author = scanner.nextLine();

        System.out.print("Enter New Category: ");
        String category = scanner.nextLine();

        System.out.print("Enter New ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Enter New Quantity: ");
        int quantity = scanner.nextInt();

        System.out.print("Enter New Available Quantity: ");
        int availableQuantity = scanner.nextInt();

        return new Book(
                bookId,
                title,
                author,
                category,
                isbn,
                quantity,
                availableQuantity
        );
    }

    public String getSearchTitle() {

        scanner.nextLine();

        System.out.print("Enter title to search: ");
        return scanner.nextLine();
    }

    public void showBooks(List<Book> books) {

        System.out.println();
        System.out.println("======================================");
        System.out.println("              BOOK LIST");
        System.out.println("======================================");

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books) {

            System.out.println("Book ID       : " + book.getBookId());
            System.out.println("Title         : " + book.getTitle());
            System.out.println("Author        : " + book.getAuthor());
            System.out.println("Category      : " + book.getCategory());
            System.out.println("ISBN          : " + book.getIsbn());
            System.out.println("Quantity      : " + book.getQuantity());
            System.out.println("Available     : " + book.getAvailableQuantity());

            System.out.println("--------------------------------------");
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}