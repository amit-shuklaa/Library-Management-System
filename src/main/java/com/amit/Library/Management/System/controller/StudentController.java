package com.amit.Library.Management.System.controller;


import com.amit.Library.Management.System.entity.Book;
import com.amit.Library.Management.System.entity.IssueRecord;
import com.amit.Library.Management.System.service.BookService;
import com.amit.Library.Management.System.service.IssueService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    @Autowired
    BookService bookService;
    @Autowired
    IssueService issueService;

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/books/search")
    public List<Book> searchBooks(@RequestParam String title) {
        return bookService.searchBooks(title);
    }
    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping("/issue/{bookId}")
    public IssueRecord issueBook(@PathVariable Long bookId,
                                 Authentication authentication) {

        return issueService.issueBook(
                bookId,
                authentication.getName()
        );
    }

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping("/return/{issueId}")
    public IssueRecord returnBook(@PathVariable Long issueId) {
        return issueService.returnBook(issueId);
    }
}