package com.library.system.patterns.strategy;

import com.library.system.model.Book;
import com.library.system.model.Loan;
import com.library.system.model.Patron;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AuthorRecommendationStrategy implements RecommendationStrategy {

    @Override
    public List<Book> recommend(Patron patron, List<Book> allBooks) {
        // Find authors the patron has borrowed from
        Set<String> favoriteAuthors = patron.getBorrowingHistory().stream()
                .map(Loan::getBook)
                .map(Book::getAuthor)
                .collect(Collectors.toSet());

        // Recommend books by those authors that the patron hasn't borrowed yet
        Set<Book> borrowedBooks = patron.getBorrowingHistory().stream()
                .map(Loan::getBook)
                .collect(Collectors.toSet());

        return allBooks.stream()
                .filter(book -> favoriteAuthors.contains(book.getAuthor()))
                .filter(book -> !borrowedBooks.contains(book))
                .limit(5)
                .collect(Collectors.toList());
    }
}
