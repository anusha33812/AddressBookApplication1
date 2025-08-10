package controller;
import model.Contact;
import model.ContactModel;
import view.ContactView;
import java.util.List;

public class ContactController {
    private ContactModel model;
    private ContactView view;

    public ContactController(ContactModel model, ContactView view) {
        this.model = model;
        this.view = view;
    }

    public void addContact(String name, String phone, String email, String address) {
        model.addContact(new Contact(name, phone, email, address));
        view.showMessage("Contact added successfully.");
    }

    public void editContact(int index, String name, String phone, String email, String address) {
        model.editContact(index, new Contact(name, phone, email, address));
        view.showMessage("Contact updated successfully.");
    }

    public void deleteContact(int index) {
        model.deleteContact(index);
        view.showMessage("Contact deleted successfully.");
    }

    public void searchByName(String name) {
        List<Contact> results = model.searchByName(name);
        view.displayContacts(results);
    }

    public void searchByPhone(String phone) {
        List<Contact> results = model.searchByPhone(phone);
        view.displayContacts(results);
    }

    public void searchByEmail(String email) {
        List<Contact> results = model.searchByEmail(email);
        view.displayContacts(results);
    }

    public void displayAllContacts() {
        view.displayContacts(model.getAllContacts());
    }
}
