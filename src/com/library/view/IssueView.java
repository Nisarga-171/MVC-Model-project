package com.library.view;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import com.library.model.Issue;

public class IssueView {

    private Scanner scanner;

    public IssueView(Scanner scanner) {
        this.scanner = scanner;
    }

    // ==========================================
    // ISSUE BOOK INPUT
    // ==========================================
    public Issue getIssueDetails() {

        System.out.println();
        System.out.println("======================================");
        System.out.println("             ISSUE BOOK");
        System.out.println("======================================");

        System.out.print("Enter Book ID: ");
        int bookId = scanner.nextInt();

        System.out.print("Enter Member ID: ");
        int memberId = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Enter Issue Date (yyyy-mm-dd): ");
        Date issueDate = Date.valueOf(scanner.nextLine());

        System.out.print("Enter Due Date (yyyy-mm-dd): ");
        Date dueDate = Date.valueOf(scanner.nextLine());

        return new Issue(
                0,
                bookId,
                memberId,
                issueDate,
                dueDate,
                null,
                0.0
        );
    }

    // ==========================================
    // RETURN DETAILS
    // ==========================================
    public int getIssueId() {

        System.out.println();
        System.out.println("======================================");
        System.out.println("            RETURN BOOK");
        System.out.println("======================================");

        System.out.print("Enter Issue ID: ");

        return scanner.nextInt();
    }

    public Date getReturnDate() {

        scanner.nextLine();

        System.out.print("Enter Return Date (yyyy-mm-dd): ");

        return Date.valueOf(scanner.nextLine());
    }

    // ==========================================
    // SHOW ALL ISSUES
    // ==========================================
    public void showIssues(List<Issue> issues) {

        System.out.println();
        System.out.println("======================================");
        System.out.println("            ISSUE RECORDS");
        System.out.println("======================================");

        if (issues == null || issues.isEmpty()) {

            System.out.println("No issue records found.");
            return;
        }

        for (Issue issue : issues) {

            System.out.println("Issue ID      : " + issue.getIssueId());
            System.out.println("Book ID       : " + issue.getBookId());
            System.out.println("Member ID     : " + issue.getMemberId());
            System.out.println("Issue Date    : " + issue.getIssueDate());
            System.out.println("Due Date      : " + issue.getDueDate());
            System.out.println("Return Date   : " + issue.getReturnDate());
            System.out.println("Fine          : ₹" + issue.getFine());

            System.out.println("--------------------------------------");
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}