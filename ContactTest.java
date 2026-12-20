package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    void testContactCreationSuccess() {
        Contact contact = new Contact("1234567890", "Jane", "Doe", "1234567890", "123 Main St, Omaha NE");
        assertEquals("1234567890", contact.getContactId());
        assertEquals("Jane", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St, Omaha NE", contact.getAddress());
    }

    @Test
    void testContactIdNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "Jane", "Doe", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "Jane", "Doe", "1234567890", "123 Main St"));
    }

    @Test
    void testFirstNameNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", null, "Doe", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "VeryLongFirstName", "Doe", "1234567890", "123 Main St"));
    }

    @Test
    void testLastNameNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Jane", null, "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Jane", "VeryLongLastName", "1234567890", "123 Main St"));
    }

    @Test
    void testPhoneInvalid() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Jane", "Doe", null, "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Jane", "Doe", "12345", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Jane", "Doe", "12345678901", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Jane", "Doe", "12345abcde", "123 Main St"));
    }

    @Test
    void testAddressNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Jane", "Doe", "1234567890", null));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Jane", "Doe", "1234567890", "1234567890123456789012345678901"));
    }

    @Test
    void testSettersValidAndInvalid() {
        Contact contact = new Contact("1", "Jane", "Doe", "1234567890", "123 Main St");

        contact.setFirstName("John");
        assertEquals("John", contact.getFirstName());
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));

        contact.setLastName("Smith");
        assertEquals("Smith", contact.getLastName());
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("TooLongLastName"));

        contact.setPhone("0987654321");
        assertEquals("0987654321", contact.getPhone());
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123"));

        contact.setAddress("456 Elm St");
        assertEquals("456 Elm St", contact.getAddress());
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
    }
}
