import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactTest {

    @Test
    void testContactCreation() {
        Contact contact = new Contact("1234567890", "John", "Doe", "1234567890", "123 Main St");
        assertTrue("1234567890".equals(contact.getContactID()));
        assertTrue("John".equals(contact.getFirstName()));
        assertTrue("Doe".equals(contact.getLastName()));
        assertTrue("1234567890".equals(contact.getPhoneNumber()));
        assertTrue("123 Main St".equals(contact.getAddress()));
    }

    @Test // -- Missing ID
    void testContactMissingID() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "John", "Doe", "1234567890", "123 Main St");
        });
    }

    @Test // -- ID too long
    void testContactIDTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "John", "Doe", "1234567890", "123 Main St");
        });
    }

    @Test // -- Missing first name
    void testContactMissingFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", null, "Doe", "1234567890", "123 Main St");
        });
    }

    @Test // -- First name too long
    void testContactFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "JohnathanJingleHeimer", "Doe", "1234567890", "123 Main St");
        });
    }

    @Test // -- Missing last name
    void testContactMissingLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "John", null, "1234567890", "123 Main St");
        });
    }

    @Test // -- Last name too long
    void testContactLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "John", "DoeHeimerSchmidt", "1234567890", "123 Main St");
        });
    }

    @Test // -- Missing phone number
    void testContactMissingPhoneNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "John", "Doe", null, "123 Main St");
        });
    }

    @Test // -- Phone number not 10 digits
    void testContactPhoneNumberNot10Digits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "John", "Doe", "123456789", "123 Main St");
        });
    }

    @Test // -- Phone number contains non-digit characters
    void testContactPhoneNumberNonDigits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "John", "Doe", "12345abcde", "123 Main St");
        });
    }

    @Test // -- Missing address
    void testContactMissingAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "John", "Doe", "1234567890", null);
        });
    }

    @Test // -- Address too long
    void testContactAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "John", "Doe", "1234567890",
                    "123 Main Street Unit 300 Apartment 2 BLD 3, Anytown, USA");
        });
    }
}