import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ContactService {
    // In memory list to store contacts
    private List<Contact> contacts = new ArrayList<>();

    // --- ADD CONTACT ---
    public void addContact(Contact newContact) {
        // Cannot be null
        if (newContact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        // Iterator Pattern to check for dupes
        Iterator<Contact> iterator = contacts.iterator();
        while (iterator.hasNext()) {
            Contact existingContact = iterator.next();
            if (existingContact.getContactID().equals(newContact.getContactID())) {
                throw new IllegalArgumentException("Contact already exists");
            }
        }
        contacts.add(newContact);
    }

    // --- DELETE CONTACT ---
    // Deletes contact by id
    public void deleteContact(String id) {
        // Cannot be null
        if (id == null) {
            throw new IllegalArgumentException("Contact ID cannot be null");
        }
        // Iterator Pattern to find and delete contact
        Iterator<Contact> iterator = contacts.iterator();
        while (iterator.hasNext()) {
            Contact existingContact = iterator.next();
            if (existingContact.getContactID().equals(id)) {
                iterator.remove();
                return;
            }
        }
        throw new IllegalArgumentException("Contact not found");
    }

    // --- UPDATE CONTACT ---
    // Updates contact by id
    public void updateContact(String id, String firstName, String lastName, String phoneNumber, String address) {
        // Cannot be null
        if (id == null) {
            throw new IllegalArgumentException("Contact ID cannot be null");
        }
        // Iterator Pattern to find and update contact
        Iterator<Contact> iterator = contacts.iterator();
        while (iterator.hasNext()) {
            Contact existingContact = iterator.next();
            if (existingContact.getContactID().equals(id)) {
                // Update fields
                if (firstName != null) {
                    System.out.println("Updating first name to: " + firstName);
                    existingContact.setFirstName(firstName);
                }
                if (lastName != null) {
                    System.out.println("Updating last name to: " + lastName);
                    existingContact.setLastName(lastName);
                }
                if (phoneNumber != null) {
                    System.out.println("Updating phone number to: " + phoneNumber);
                    existingContact.setPhoneNumber(phoneNumber);
                }
                if (address != null) {
                    System.out.println("Updating address to: " + address);
                    existingContact.setAddress(address);
                }

                return;
            }
        }
        throw new IllegalArgumentException("Contact not found");
    }

    // --- GET CONTACTS ---
    // Commenting out the GET CONTACTS method since the requirements don't specify that it is needed.
    // This also keeps test coverage accurate since we are only testing what the requirements ask for.
    // public List<Contact> getContacts() {
    //     return contacts;
    // }

    // --- GET CONTACT BY ID ---
    public Contact getContactByID(String contactID) {
        // Cannot be null
        if (contactID == null) {
            throw new IllegalArgumentException("Contact ID cannot be null");
        }
        // Iterator Pattern to find contact
        Iterator<Contact> iterator = contacts.iterator();
        while (iterator.hasNext()) {
            Contact existingContact = iterator.next();
            if (existingContact.getContactID().equals(contactID)) {
                return existingContact;
            }
        }
        return null; // Not found
    }
}
