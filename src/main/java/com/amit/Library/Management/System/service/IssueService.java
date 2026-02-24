package com.amit.Library.Management.System.service;



import com.amit.Library.Management.System.entity.*;
import com.amit.Library.Management.System.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class IssueService {

    @Autowired
    IssueRepository issueRepository;
    @Autowired
    BookRepository bookRepository;
    @Autowired
    UserRepository userRepository;

    public IssueRecord issueBook(Long bookId, String email) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("Book not available");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow();

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        IssueRecord issue = IssueRecord.builder()
                .book(book)
                .user(user)
                .issueDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(7))
                .status(IssueStatus.ISSUED)
                .build();

        bookRepository.save(book);
        return issueRepository.save(issue);
    }

    public IssueRecord returnBook(Long issueId) {

        IssueRecord record = issueRepository.findById(issueId)
                .orElseThrow();

        record.setReturnDate(LocalDate.now());
        record.setStatus(IssueStatus.RETURNED);

        long daysLate = 0;

        if (record.getReturnDate()
                .isAfter(record.getDueDate())) {

            daysLate = ChronoUnit.DAYS.between(
                    record.getDueDate(),
                    record.getReturnDate()
            );

            double fine = daysLate * 5;
            record.setFineAmount(fine);

            User user = record.getUser();
            user.setFinePaid(user.getFinePaid() + fine);
            userRepository.save(user);
        }

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return issueRepository.save(record);
    }
}
