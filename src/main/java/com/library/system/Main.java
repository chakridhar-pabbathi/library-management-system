package com.library.system;

import com.library.system.manager.LibrarySystem;
import com.library.system.model.Book;
import com.library.system.model.LibraryBranch;
import com.library.system.model.Patron;
import com.library.system.patterns.factory.LibraryFactory;
import com.library.system.patterns.strategy.AuthorRecommendationStrategy;
import com.library.system.patterns.strategy.RecommendationStrategy;
import java.util.logging.Logger;

import java.util.List;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        logger.info("Starting Library Management System...");

        LibrarySystem system = LibrarySystem.getInstance();

        // 1. Setup Branches
        LibraryBranch downtownBranch = LibraryFactory.createBranch("Downtown Branch", "123 Main St");
        LibraryBranch uptownBranch = LibraryFactory.createBranch("Uptown Branch", "456 High St");
        system.getInventoryService().addBranch(downtownBranch);
        system.getInventoryService().addBranch(uptownBranch);
        logger.info("Branches created: " + downtownBranch.getName() + ", " + uptownBranch.getName());

        // 2. Add Books
        Book book1 = LibraryFactory.createBook("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565", 1925);
        Book book2 = LibraryFactory.createBook("1984", "George Orwell", "9780451524935", 1949);
        Book book3 = LibraryFactory.createBook("Animal Farm", "George Orwell", "9780451526342", 1945);

        downtownBranch.addBook(book1);
        downtownBranch.addBook(book2);
        uptownBranch.addBook(book3);

        system.getBookService().addBook(book1);
        system.getBookService().addBook(book2);
        system.getBookService().addBook(book3);
        logger.info("Books added to inventory.");

        // 3. Register Patrons
        Patron patron1 = LibraryFactory.createPatron("Alice Smith", "P001", "alice@example.com");
        Patron patron2 = LibraryFactory.createPatron("Bob Jones", "P002", "bob@example.com");
        system.getPatronService().addPatron(patron1);
        system.getPatronService().addPatron(patron2);
        logger.info("Patrons registered: " + patron1.getName() + ", " + patron2.getName());

        // 4. Lending Operations
        logger.info("--- Lending Operations ---");
        system.getLendingService().checkoutBook(book1, patron1); // Alice borrows Gatsby
        system.getLendingService().checkoutBook(book2, patron1); // Alice borrows 1984

        // 5. Reservation / Observer Pattern
        logger.info("--- Reservation System ---");
        // Bob wants 1984, but it's borrowed. He registers as observer.
        if (book2.getStatus() == Book.BookStatus.BORROWED) {
            logger.info("Book '" + book2.getTitle() + "' is borrowed. " + patron2.getName() + " is reserving it.");
            book2.registerObserver(patron2);
        }

        // Alice returns 1984
        system.getLendingService().returnBook(book2, patron1);
        // Bob should be notified automatically via Observer pattern

        // 6. Recommendation System / Strategy Pattern
        logger.info("--- Recommendation System ---");
        RecommendationStrategy recStrategy = new AuthorRecommendationStrategy();
        List<Book> recommendations = recStrategy.recommend(patron1, system.getBookService().getAllBooks());

        logger.info("Recommendations for " + patron1.getName() + ":");
        for (Book b : recommendations) {
            logger.info("- " + b.getTitle() + " by " + b.getAuthor());
        }
        // Should recommend "Animal Farm" because Alice read "1984" (Orwell) and hasn't
        // read "Animal Farm" yet.

        // 7. Multi-branch Transfer
        logger.info("--- Branch Transfer ---");
        system.getInventoryService().transferBook(book3, uptownBranch, downtownBranch);

        logger.info("Library System Demo Completed.");
    }
}
