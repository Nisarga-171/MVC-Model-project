package com.library.controller;

import java.util.List;

import com.library.model.Issue;

public class TestIssueController {

    public static void main(String[] args) {

        IssueController controller = new IssueController();

        List<Issue> issues = controller.getAllIssues();

        if (issues.isEmpty()) {

            System.out.println("No issue records found.");

        } else {

            System.out.println("================================");
            System.out.println("        ALL ISSUE RECORDS");
            System.out.println("================================");

            for (Issue issue : issues) {

                System.out.println("Issue ID: " + issue.getIssueId());
                System.out.println("Book ID: " + issue.getBookId());
                System.out.println("Member ID: " + issue.getMemberId());
                System.out.println("Issue Date: " + issue.getIssueDate());
                System.out.println("Due Date: " + issue.getDueDate());
                System.out.println("Return Date: " + issue.getReturnDate());
                System.out.println("Fine: ₹" + issue.getFine());

                System.out.println("--------------------------------");
            }
        }
    }
}