package com.library.system.service;

import com.library.system.model.Book;
import com.library.system.model.Loan;
import com.library.system.model.Patron;
import java.util.logging.Logger;

import java.time.LocalDate;

public class LendingService implements Lendable {
    private static final Logger logger = Logger.getLogger(LendingService.class.getName());
    private static final int LOAN_PERIOD_DAYS = 14;

    @Override
    public boolean checkoutBook(Book book, Patron patron) {
        if (book.getStatus() == Book.BookStatus.AVAILABLE) {
            book.setStatus(Book.BookStatus.BORROWED);
            Loan loan = new Loan(book, patron, LocalDate.now(), LocalDate.now().plusDays(LOAN_PERIOD_DAYS));
            patron.addLoan(loan);
            logger.info("Book '" + book.getTitle() + "' checked out by " + patron.getName());
            return true;
        }
        logger.warning("Book '" + book.getTitle() + "' is not available for checkout.");
        return false;
    }

    @Override
    public boolean returnBook(Book book, Patron patron) {
        for (Loan loan : patron.getBorrowingHistory()) {
            if (loan.getBook().equals(book) && loan.isActive()) {
                loan.completeReturn(LocalDate.now());
                book.setStatus(Book.BookStatus.AVAILABLE);
                logger.info("Book '" + book.getTitle() + "' returned by " + patron.getName());
                return true;
            }
        }
        logger.warning("No active loan found for book '" + book.getTitle() + "' and patron " + patron.getName());
        return false;
    }
}
