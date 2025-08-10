package view;
import model.Contact;
import java.util.List;

public class ContactView {
    public void displayContacts(List<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            for (Contact contact : contacts) {
                System.out.println(contact);
            }
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
