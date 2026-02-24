package com.amit.Library.Management.System.dto;

import lombok.Builder;

@Builder
public class IssuedBookDetails {

    private String bookTitle;
    private Long daysIssued;
    private Double fine;

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public Long getDaysIssued() {
        return daysIssued;
    }

    public void setDaysIssued(Long daysIssued) {
        this.daysIssued = daysIssued;
    }

    public Double getFine() {
        return fine;
    }

    public void setFine(Double fine) {
        this.fine = fine;
    }
}