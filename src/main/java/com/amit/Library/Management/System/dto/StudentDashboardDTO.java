package com.amit.Library.Management.System.dto;

import lombok.Builder;

import java.util.List;

@Builder
public class StudentDashboardDTO {

    private String studentName;
    private List<IssuedBookDetails> issuedBooks;
    private Double totalFinePaid;

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public List<IssuedBookDetails> getIssuedBooks() {
        return issuedBooks;
    }

    public void setIssuedBooks(List<IssuedBookDetails> issuedBooks) {
        this.issuedBooks = issuedBooks;
    }

    public Double getTotalFinePaid() {
        return totalFinePaid;
    }

    public void setTotalFinePaid(Double totalFinePaid) {
        this.totalFinePaid = totalFinePaid;
    }
}