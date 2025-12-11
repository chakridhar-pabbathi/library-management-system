package com.library.system.model;

import com.library.system.patterns.observer.Subject;
import java.util.Objects;

public class Book implements Subject {
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private BookStatus status;
    private LibraryBranch branch;

    public enum BookStatus {
        AVAILABLE,
        BORROWED,
        RESERVED,
        LOST
    }

    public Book(String title, String author, String isbn, int publicationYear) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.status = BookStatus.AVAILABLE;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void setStatus(BookStatus status) {
        this.status = status;
    }

    public LibraryBranch getBranch() {
        return branch;
    }

    public void setBranch(LibraryBranch branch) {
        this.branch = branch;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Book book = (Book) o;
        return Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", status=" + status +
                '}';
    }

    // Observer Pattern Implementation
    private final java.util.List<com.library.system.patterns.observer.Observer> observers = new java.util.ArrayList<>();

    @Override
    public void registerObserver(com.library.system.patterns.observer.Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(com.library.system.patterns.observer.Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (com.library.system.patterns.observer.Observer o : observers) {
            o.update("Book available: " + this.title);
        }
    }
}
