package com.library;

import java.sql.Date;
import java.util.Scanner;

import com.library.controller.AdminController;
import com.library.controller.BookController;
import com.library.controller.IssueController;
import com.library.controller.MemberController;
import com.library.controller.ReportController;

import com.library.model.Admin;
import com.library.model.Book;
import com.library.model.Issue;
import com.library.model.Member;

import com.library.view.Bookview;
import com.library.view.DashboardView;
import com.library.view.IssueView;
import com.library.view.LoginView;
import com.library.view.MemberView;
import com.library.view.ReportView;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ==========================================
        // LOGIN
        // ==========================================

        System.out.println("======================================");
        System.out.println("      LIBRARY MANAGEMENT SYSTEM");
        System.out.println("======================================");

        LoginView loginView = new LoginView();

        String username = loginView.getUsername();
        String password = loginView.getPassword();

        AdminController adminController = new AdminController();

        Admin admin = adminController.login(username, password);

        if (admin == null) {

            loginView.showLoginFailed();

            scanner.close();
            return;
        }

        loginView.showLoginSuccess(admin.getUsername());

        // ==========================================
        // MAIN DASHBOARD
        // ==========================================

        DashboardView dashboardView =
                new DashboardView(scanner);

        boolean running = true;

        while (running) {

            dashboardView.showDashboard(admin.getUsername());

            int choice = dashboardView.getChoice();

            switch (choice) {

                // ==================================
                // 1. BOOK MANAGEMENT
                // ==================================

                case 1:

                    BookController bookController =
                            new BookController();

                    Bookview bookView =
                            new Bookview(scanner);

                    boolean bookRunning = true;

                    while (bookRunning) {

                        bookView.showBookMenu();

                        int bookChoice =
                                bookView.getMenuChoice();

                        switch (bookChoice) {

                            case 1:

                                Book newBook =
                                        bookView.getBookDetails();

                                if (bookController.addBook(newBook)) {

                                    bookView.showMessage(
                                            "Book added successfully!");

                                } else {

                                    bookView.showMessage(
                                            "Failed to add book.");
                                }

                                break;

                            case 2:

                                bookView.showBooks(
                                        bookController.getAllBooks());

                                break;

                            case 3:

                                int updateId =
                                        bookView.getBookId();

                                Book updatedBook =
                                        bookView.getUpdatedBook(updateId);

                                if (bookController.updateBook(updatedBook)) {

                                    bookView.showMessage(
                                            "Book updated successfully!");

                                } else {

                                    bookView.showMessage(
                                            "Book not found.");
                                }

                                break;

                            case 4:

                                int deleteId =
                                        bookView.getBookId();

                                if (bookController.deleteBook(deleteId)) {

                                    bookView.showMessage(
                                            "Book deleted successfully!");

                                } else {

                                    bookView.showMessage(
                                            "Book not found.");
                                }

                                break;

                            case 5:

                                String title =
                                        bookView.getSearchTitle();

                                bookView.showBooks(
                                        bookController.searchBooks(title));

                                break;

                            case 6:

                                bookRunning = false;

                                break;

                            default:

                                bookView.showMessage(
                                        "Invalid choice.");
                        }
                    }

                    break;

                // ==================================
                // 2. MEMBER MANAGEMENT
                // ==================================

                case 2:

                    MemberController memberController =
                            new MemberController();

                    MemberView memberView =
                            new MemberView(scanner);

                    boolean memberRunning = true;

                    while (memberRunning) {

                        memberView.showMemberMenu();

                        int memberChoice =
                                memberView.getMenuChoice();

                        switch (memberChoice) {

                            case 1:

                                Member newMember =
                                        memberView.getMemberDetails();

                                if (memberController.addMember(newMember)) {

                                    memberView.showMessage(
                                            "Member added successfully!");

                                } else {

                                    memberView.showMessage(
                                            "Failed to add member.");
                                }

                                break;

                            case 2:

                                memberView.showMembers(
                                        memberController.getAllMembers());

                                break;

                            case 3:

                                int updateMemberId =
                                        memberView.getMemberId();

                                Member updatedMember =
                                        memberView.getUpdatedMember(
                                                updateMemberId);

                                if (memberController
                                        .updateMember(updatedMember)) {

                                    memberView.showMessage(
                                            "Member updated successfully!");

                                } else {

                                    memberView.showMessage(
                                            "Member not found.");
                                }

                                break;

                            case 4:

                                int deleteMemberId =
                                        memberView.getMemberId();

                                if (memberController
                                        .deleteMember(deleteMemberId)) {

                                    memberView.showMessage(
                                            "Member deleted successfully!");

                                } else {

                                    memberView.showMessage(
                                            "Member not found.");
                                }

                                break;

                            case 5:

                                String name =
                                        memberView.getSearchName();

                                memberView.showMembers(
                                        memberController
                                                .searchMembers(name));

                                break;

                            case 6:

                                memberRunning = false;

                                break;

                            default:

                                memberView.showMessage(
                                        "Invalid choice.");
                        }
                    }

                    break;

                // ==================================
                // 3. ISSUE BOOK
                // ==================================

                case 3:

                    IssueController issueController =
                            new IssueController();

                    IssueView issueView =
                            new IssueView(scanner);

                    Issue issue =
                            issueView.getIssueDetails();

                    if (issueController.issueBook(issue)) {

                        issueView.showMessage(
                                "Book issued successfully!");

                    } else {

                        issueView.showMessage(
                                "Failed to issue book.");
                    }

                    break;

                // ==================================
                // 4. RETURN BOOK
                // ==================================

                case 4:

                    IssueController returnController =
                            new IssueController();

                    IssueView returnView =
                            new IssueView(scanner);

                    int issueId =
                            returnView.getIssueId();

                    Date returnDate =
                            returnView.getReturnDate();

                    if (returnController
                            .returnBook(issueId, returnDate)) {

                        returnView.showMessage(
                                "Book returned successfully!");

                    } else {

                        returnView.showMessage(
                                "Failed to return book.");
                    }

                    break;

                // ==================================
                // 5. REPORTS
                // ==================================

                case 5:

                    ReportController reportController =
                            new ReportController();

                    ReportView reportView =
                            new ReportView();

                    reportView.showReport(
                            reportController.getTotalBooks(),
                            reportController.getAvailableBooks(),
                            reportController.getTotalMembers(),
                            reportController.getTotalIssues(),
                            reportController.getCurrentlyIssuedBooks(),
                            reportController.getReturnedBooks(),
                            reportController.getTotalFine()
                    );

                    break;

                // ==================================
                // 6. LOGOUT
                // ==================================

                case 6:

                    System.out.println();
                    System.out.println("======================================");
                    System.out.println("       LOGGED OUT SUCCESSFULLY");
                    System.out.println("======================================");
                    System.out.println("Thank you for using Library Management System.");

                    running = false;

                    break;

                default:

                    System.out.println();
                    System.out.println(
                            "Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}