package com.library.system.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class LibraryBranch {
    private String branchId;
    private String name;
    private String address;
    private List<Book> inventory;

    public LibraryBranch(String name, String address) {
        this.branchId = UUID.randomUUID().toString();
        this.name = name;
        this.address = address;
        this.inventory = new ArrayList<>();
    }

    public void addBook(Book book) {
        inventory.add(book);
        book.setBranch(this);
    }

    public boolean removeBook(Book book) {
        if (inventory.remove(book)) {
            book.setBranch(null);
            return true;
        }
        return false;
    }

    public List<Book> getBooks() {
        return new ArrayList<>(inventory);
    }

    // Getters and Setters
    public String getBranchId() {
        return branchId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        LibraryBranch that = (LibraryBranch) o;
        return Objects.equals(branchId, that.branchId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(branchId);
    }

    @Override
    public String toString() {
        return "LibraryBranch{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
