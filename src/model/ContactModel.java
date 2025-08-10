package model;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ContactModel {
    private List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public void editContact(int index, Contact updatedContact) {
        if (index >= 0 && index < contacts.size()) {
            contacts.set(index, updatedContact);
        }
    }

    public void deleteContact(int index) {
        if (index >= 0 && index < contacts.size()) {
            contacts.remove(index);
        }
    }

    public List<Contact> searchByName(String name) {
        return contacts.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    public List<Contact> searchByPhone(String phone) {
        return contacts.stream()
                .filter(c -> c.getPhoneNumber().equalsIgnoreCase(phone))
                .collect(Collectors.toList());
    }

    public List<Contact> searchByEmail(String email) {
        return contacts.stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .collect(Collectors.toList());
    }

    public List<Contact> getAllContacts() {
        return contacts;
    }
}
