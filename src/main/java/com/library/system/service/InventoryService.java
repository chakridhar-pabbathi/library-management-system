package com.library.system.service;

import com.library.system.model.Book;
import com.library.system.model.LibraryBranch;
import java.util.logging.Logger;

import java.util.ArrayList;
import java.util.List;

public class InventoryService {
    private static final Logger logger = Logger.getLogger(InventoryService.class.getName());
    private List<LibraryBranch> branches;

    public InventoryService() {
        this.branches = new ArrayList<>();
    }

    public void addBranch(LibraryBranch branch) {
        branches.add(branch);
    }

    public void transferBook(Book book, LibraryBranch from, LibraryBranch to) {
        if (from.removeBook(book)) {
            to.addBook(book);
            logger.info("Transferred book '" + book.getTitle() + "' from " + from.getName() + " to " + to.getName());
        } else {
            logger.warning("Failed to transfer book '" + book.getTitle() + "': not found in branch " + from.getName());
        }
    }

    public List<LibraryBranch> getBranches() {
        return new ArrayList<>(branches);
    }
}
