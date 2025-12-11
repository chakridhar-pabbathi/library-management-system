package com.library.system.patterns.strategy;

import com.library.system.model.Book;
import com.library.system.model.Patron;
import java.util.List;

public interface RecommendationStrategy {
    List<Book> recommend(Patron patron, List<Book> allBooks);
}
