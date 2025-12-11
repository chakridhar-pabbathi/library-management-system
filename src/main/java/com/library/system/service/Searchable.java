package com.library.system.service;

import java.util.List;

public interface Searchable<T> {
    List<T> searchByTitle(String title);

    List<T> searchByAuthor(String author);

    T searchByIsbn(String isbn);
}
