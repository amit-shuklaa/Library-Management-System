package com.amit.Library.Management.System.dto;

import lombok.Builder;

import java.util.List;

@Builder
public class AdminDashboardDTO {

    private Long totalBooks;
    private Long availableBooks;
    private Long issuedBooks;
    private Long totalStudents;
    private List<StudentIssueSummary> studentIssueSummary;

    public Long getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(Long totalBooks) {
        this.totalBooks = totalBooks;
    }

    public Long getAvailableBooks() {
        return availableBooks;
    }

    public void setAvailableBooks(Long availableBooks) {
        this.availableBooks = availableBooks;
    }

    public Long getIssuedBooks() {
        return issuedBooks;
    }

    public void setIssuedBooks(Long issuedBooks) {
        this.issuedBooks = issuedBooks;
    }

    public Long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(Long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public List<StudentIssueSummary> getStudentIssueSummary() {
        return studentIssueSummary;
    }

    public void setStudentIssueSummary(List<StudentIssueSummary> studentIssueSummary) {
        this.studentIssueSummary = studentIssueSummary;
    }
}