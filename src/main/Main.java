package main;
import controller.ContactController;
import model.ContactModel;
import view.ContactView;

public class Main {
    public static void main(String[] args) {
        ContactModel model = new ContactModel();
        ContactView view = new ContactView();
        ContactController controller = new ContactController(model, view);

        controller.addContact("Alice", "12345", "alice@example.com", "Wonderland");
        controller.addContact("Bob", "67890", "bob@example.com", "Builder Street");

        controller.displayAllContacts();
        controller.searchByName("Alice");

        controller.editContact(0, "Alice Wonderland", "54321", "alicew@example.com", "Dreamland");
        controller.displayAllContacts();

        controller.deleteContact(1);
        controller.displayAllContacts();
    }
}
