import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class ContactServiceTest {
    private ContactService contactService;
    private Contact testContact;

    @BeforeEach // Set up a new ContactService and a test Contact before each test
    void setUp() {
        contactService = new ContactService();
        testContact = new Contact("001", "John", "Doe", "1234567890", "123 Main St");
    }

    // --- ADD CONTACT TESTS ---
    
    @Test // -- Add contact successfully
    void testAddContact() {
        contactService.addContact(testContact);
        assertEquals(testContact, contactService.getContactByID("001"));
    }

    @Test // -- Cannot Add Duplicate Contact
    void testAddDuplicateContact() {
        contactService.addContact(testContact);
        assertThrows(IllegalArgumentException.class, () -> {
            contactService.addContact(testContact);
        });
    }

    @Test // -- Cannot Add Null Contact
    void testAddNullContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            contactService.addContact(null);
        });
    }

    // --- DELETE CONTACT TESTS ---
    
    @Test // -- Delete contact successfully
    void testDeleteContact() {
        contactService.addContact(testContact);
        contactService.deleteContact("001");
        assertNull(contactService.getContactByID("001"));
    }

    @Test // -- Cannot Delete Nonexistent Contact
    void testDeleteNonexistentContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            contactService.deleteContact("999");
        });
    }

    @Test // -- Cannot Delete with Null ID
    void testDeleteContactNullID() {
        assertThrows(IllegalArgumentException.class, () -> {
            contactService.deleteContact(null);
        });
    }

    // --- UPDATE CONTACT TESTS ---

    @Test // -- Update contact successfully
    void testUpdateContact() {
        contactService.addContact(testContact);
        contactService.updateContact("001", "Jane", "Smith", "0987654321", "456 Elm St");
        Contact updatedContact = contactService.getContactByID("001");
        assertEquals("Jane", updatedContact.getFirstName());
        assertEquals("Smith", updatedContact.getLastName());
        assertEquals("0987654321", updatedContact.getPhoneNumber());
        assertEquals("456 Elm St", updatedContact.getAddress());
    }

    @Test // -- Cannot Update Nonexistent Contact
    void testUpdateNonexistentContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            contactService.updateContact("999", "Jane", "Smith", "0987654321", "456 Elm St");
        });
    }

    @Test // -- Cannot Update with Null ID
    void testUpdateContactNullID() {
        assertThrows(IllegalArgumentException.class, () -> {
            contactService.updateContact(null, "Jane", "Smith", "0987654321", "456 Elm St");
        });
    }

}
