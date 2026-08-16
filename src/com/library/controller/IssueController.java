package com.library.controller;

import java.sql.Date;
import java.util.List;

import com.library.dao.IssueDAO;
import com.library.model.Issue;

public class IssueController {

    private IssueDAO issueDAO;

    public IssueController() {
        issueDAO = new IssueDAO();
    }

    public boolean issueBook(Issue issue) {
        return issueDAO.issueBook(issue);
    }

    public List<Issue> getAllIssues() {
        return issueDAO.getAllIssues();
    }

    public boolean returnBook(int issueId, Date returnDate) {
        return issueDAO.returnBook(issueId, returnDate);
    }
}