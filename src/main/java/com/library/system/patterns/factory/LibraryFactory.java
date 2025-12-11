package com.library.system.patterns.factory;

import com.library.system.model.Book;
import com.library.system.model.LibraryBranch;
import com.library.system.model.Patron;

public class LibraryFactory {

    public static Book createBook(String title, String author, String isbn, int year) {
        return new Book(title, author, isbn, year);
    }

    public static Patron createPatron(String name, String id, String contactInfo) {
        return new Patron(name, id, contactInfo);
    }

    public static LibraryBranch createBranch(String name, String address) {
        return new LibraryBranch(name, address);
    }
}
