package com.library.controller;

import com.library.dao.ReportDAO;

public class ReportController {

    private ReportDAO reportDAO;

    // Constructor
    public ReportController() {
        reportDAO = new ReportDAO();
    }

    // ==========================================
    // TOTAL BOOKS
    // ==========================================
    public int getTotalBooks() {
        return reportDAO.getTotalBooks();
    }

    // ==========================================
    // AVAILABLE BOOKS
    // ==========================================
    public int getAvailableBooks() {
        return reportDAO.getAvailableBooks();
    }

    // ==========================================
    // TOTAL MEMBERS
    // ==========================================
    public int getTotalMembers() {
        return reportDAO.getTotalMembers();
    }

    // ==========================================
    // TOTAL ISSUES
    // ==========================================
    public int getTotalIssues() {
        return reportDAO.getTotalIssues();
    }

    // ==========================================
    // CURRENTLY ISSUED BOOKS
    // ==========================================
    public int getCurrentlyIssuedBooks() {
        return reportDAO.getCurrentlyIssuedBooks();
    }

    // ==========================================
    // RETURNED BOOKS
    // ==========================================
    public int getReturnedBooks() {
        return reportDAO.getReturnedBooks();
    }

    // ==========================================
    // TOTAL FINE
    // ==========================================
    public double getTotalFine() {
        return reportDAO.getTotalFine();
    }
}