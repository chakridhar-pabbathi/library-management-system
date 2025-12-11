package com.library.system.manager;

import com.library.system.service.BookService;
import com.library.system.service.InventoryService;
import com.library.system.service.LendingService;
import com.library.system.service.PatronService;

public class LibrarySystem {
    private static LibrarySystem instance;

    private BookService bookService;
    private PatronService patronService;
    private LendingService lendingService;
    private InventoryService inventoryService;

    private LibrarySystem() {
        this.bookService = new BookService();
        this.patronService = new PatronService();
        this.lendingService = new LendingService();
        this.inventoryService = new InventoryService();
    }

    public static synchronized LibrarySystem getInstance() {
        if (instance == null) {
            instance = new LibrarySystem();
        }
        return instance;
    }

    public BookService getBookService() {
        return bookService;
    }

    public PatronService getPatronService() {
        return patronService;
    }

    public LendingService getLendingService() {
        return lendingService;
    }

    public InventoryService getInventoryService() {
        return inventoryService;
    }
}
