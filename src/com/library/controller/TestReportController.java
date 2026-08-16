package com.library.controller;

public class TestReportController {

    public static void main(String[] args) {

        ReportController controller = new ReportController();

        System.out.println("======================================");
        System.out.println("       LIBRARY MANAGEMENT REPORT");
        System.out.println("======================================");

        System.out.println("Total Books           : "
                + controller.getTotalBooks());

        System.out.println("Available Books       : "
                + controller.getAvailableBooks());

        System.out.println("Total Members         : "
                + controller.getTotalMembers());

        System.out.println("Total Issue Records   : "
                + controller.getTotalIssues());

        System.out.println("Currently Issued      : "
                + controller.getCurrentlyIssuedBooks());

        System.out.println("Returned Books        : "
                + controller.getReturnedBooks());

        System.out.println("Total Fine            : ₹"
                + controller.getTotalFine());

        System.out.println("======================================");
    }
}