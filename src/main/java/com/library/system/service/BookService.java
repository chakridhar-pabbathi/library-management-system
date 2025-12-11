package com.library.system.service;

import com.library.system.model.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookService implements Searchable<Book> {
    private List<Book> allBooks;

    public BookService() {
        this.allBooks = new ArrayList<>();
    }

    public void addBook(Book book) {
        allBooks.add(book);
    }

    public void removeBook(Book book) {
        allBooks.remove(book);
        if (book.getBranch() != null) {
            book.getBranch().removeBook(book);
        }
    }

    public void updateBook(Book book, String newTitle, String newAuthor) {
        book.setTitle(newTitle);
        book.setAuthor(newAuthor);
    }

    @Override
    public List<Book> searchByTitle(String title) {
        return allBooks.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> searchByAuthor(String author) {
        return allBooks.stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public Book searchByIsbn(String isbn) {
        return allBooks.stream()
                .filter(b -> b.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(allBooks);
    }
}
