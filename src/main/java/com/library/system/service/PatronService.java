package com.library.system.service;

import com.library.system.model.Patron;
import java.util.HashMap;
import java.util.Map;

public class PatronService {
    private Map<String, Patron> patrons;

    public PatronService() {
        this.patrons = new HashMap<>();
    }

    public void addPatron(Patron patron) {
        patrons.put(patron.getId(), patron);
    }

    public void updatePatron(String id, String newName, String newContact) {
        Patron patron = patrons.get(id);
        if (patron != null) {
            patron.setName(newName);
            patron.setContactInfo(newContact);
        }
    }

    public Patron getPatron(String id) {
        return patrons.get(id);
    }

    public boolean exists(String id) {
        return patrons.containsKey(id);
    }
}
