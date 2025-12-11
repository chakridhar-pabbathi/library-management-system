package com.library.system.model;

import com.library.system.patterns.observer.Observer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Patron implements Observer {
    private String name;
    private String id;
    private String contactInfo;
    private List<Loan> borrowingHistory;

    public Patron(String name, String id, String contactInfo) {
        this.name = name;
        this.id = id;
        this.contactInfo = contactInfo;
        this.borrowingHistory = new ArrayList<>();
    }

    public void addLoan(Loan loan) {
        borrowingHistory.add(loan);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public List<Loan> getBorrowingHistory() {
        return new ArrayList<>(borrowingHistory);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Patron patron = (Patron) o;
        return Objects.equals(id, patron.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Patron{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                '}';
    }

    @Override
    public void update(String message) {
        System.out.println("Notification for Patron " + name + ": " + message);
    }
}
