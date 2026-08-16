package com.library.model;

import java.sql.Date;

public class ReturnDetails {

    private int issueId;
    private Date returnDate;
    private long lateDays;
    private double fine;

    public ReturnDetails(int issueId, Date returnDate,
                         long lateDays, double fine) {

        this.issueId = issueId;
        this.returnDate = returnDate;
        this.lateDays = lateDays;
        this.fine = fine;
    }

    public int getIssueId() {
        return issueId;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public long getLateDays() {
        return lateDays;
    }

    public double getFine() {
        return fine;
    }
}