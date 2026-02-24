package com.amit.Library.Management.System.dto;

import lombok.Builder;

@Builder
public class StudentIssueSummary {
    private String studentName;
    private Long booksIssued;

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Long getBooksIssued() {
        return booksIssued;
    }

    public void setBooksIssued(Long booksIssued) {
        this.booksIssued = booksIssued;
    }
}