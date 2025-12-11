package com.library.system.service;

import com.library.system.model.Book;
import com.library.system.model.Patron;

public interface Lendable {
    boolean checkoutBook(Book book, Patron patron);

    boolean returnBook(Book book, Patron patron);
}
