package com.library.view;

public class ReportView {

    public void showReport(
            int totalBooks,
            int availableBooks,
            int totalMembers,
            int totalIssues,
            int currentlyIssued,
            int returnedBooks,
            double totalFine) {

        System.out.println();
        System.out.println("======================================");
        System.out.println("           LIBRARY REPORT");
        System.out.println("======================================");

        System.out.println("Total Books          : " + totalBooks);
        System.out.println("Available Copies     : " + availableBooks);
        System.out.println("Total Members        : " + totalMembers);
        System.out.println("Total Issue Records  : " + totalIssues);
        System.out.println("Currently Issued     : " + currentlyIssued);
        System.out.println("Returned Books       : " + returnedBooks);
        System.out.println("Total Fine           : ₹" + totalFine);

        System.out.println("======================================");
    }
}