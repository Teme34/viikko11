package com.example.viikko11;

import java.util.ArrayList;

public class ContactStorage {
    private ArrayList<Contact> contacts = new ArrayList<>();

    private static ContactStorage storage = null;

    public static ContactStorage getInstance() {
        if(storage == null) {
            storage = new ContactStorage();
        }
        return storage;
    }

    public ArrayList<Contact> getContacts() {
        return contacts;
    }

    public void addContact(Contact id) {
        contacts.add(id);
    }

    public void removeContact(int id) {
        if (id >= 0 && id < contacts.size()) {
            contacts.remove(id);
        }
    }

}
