package com.library.dao;

import java.sql.Date;

public class TestIssueDAO {

    public static void main(String[] args) {

        IssueDAO issueDAO = new IssueDAO();

        int issueId = 1;

        Date returnDate = Date.valueOf("2026-08-22");

        boolean result = issueDAO.returnBook(issueId, returnDate);

        if (result) {
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("Failed to return book.");
        }
    }
}