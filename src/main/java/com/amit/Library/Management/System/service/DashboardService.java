package com.amit.Library.Management.System.service;

import com.amit.Library.Management.System.dto.*;
import com.amit.Library.Management.System.entity.*;
import com.amit.Library.Management.System.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    @Autowired
    BookRepository bookRepository;
    @Autowired
    IssueRepository issueRepository;
    @Autowired
    UserRepository userRepository;

    // ================= ADMIN DASHBOARD =================

    public AdminDashboardDTO getAdminDashboard() {

        Long totalBooks = bookRepository.count();

        Long availableBooks = bookRepository.findAll()
                .stream()
                .mapToLong(Book::getAvailableCopies)
                .sum();

        Long issuedBooks = issueRepository.findByStatus(IssueStatus.ISSUED)
                .stream()
                .count();

        Long totalStudents = userRepository.findAll()
                .stream()
                .filter(user -> user.getRole() == Role.STUDENT)
                .count();

        List<StudentIssueSummary> studentSummary =
                userRepository.findAll().stream()
                        .filter(user -> user.getRole() == Role.STUDENT)
                        .map(user -> StudentIssueSummary.builder()
                                .studentName(user.getName())
                                .booksIssued(
                                        issueRepository.findByUser(user)
                                                .stream()
                                                .filter(issue ->
                                                        issue.getStatus() == IssueStatus.ISSUED)
                                                .count()
                                )
                                .build())
                        .collect(Collectors.toList());

        return AdminDashboardDTO.builder()
                .totalBooks(totalBooks)
                .availableBooks(availableBooks)
                .issuedBooks(issuedBooks)
                .totalStudents(totalStudents)
                .studentIssueSummary(studentSummary)
                .build();
    }

    // ================= STUDENT DASHBOARD =================

    public StudentDashboardDTO getStudentDashboard(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow();

        List<IssueRecord> issues = issueRepository.findByUser(user);

        List<IssuedBookDetails> issuedBooks =
                issues.stream()
                        .filter(issue ->
                                issue.getStatus() == IssueStatus.ISSUED)
                        .map(issue -> {

                            long daysIssued = ChronoUnit.DAYS.between(
                                    issue.getIssueDate(),
                                    LocalDate.now()
                            );

                            return IssuedBookDetails.builder()
                                    .bookTitle(issue.getBook().getTitle())
                                    .daysIssued(daysIssued)
                                    .fine(issue.getFineAmount())
                                    .build();
                        })
                        .collect(Collectors.toList());

        return StudentDashboardDTO.builder()
                .studentName(user.getName())
                .issuedBooks(issuedBooks)
                .totalFinePaid(user.getFinePaid())
                .build();
    }
}