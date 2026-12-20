package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact("101", "Jane", "Doe", "1234567890", "123 Main St");
    }

    @Test
    void testAddContactSuccess() {
        service.addContact(contact);
        assertNotNull(service.getContact("101"));
        assertEquals("Jane", service.getContact("101").getFirstName());
    }

    @Test
    void testAddDuplicateContactIdThrowsException() {
        service.addContact(contact);
        Contact duplicate = new Contact("101", "John", "Smith", "0987654321", "456 Oak Ave");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
    }

    @Test
    void testDeleteContactSuccess() {
        service.addContact(contact);
        service.deleteContact("101");
        assertNull(service.getContact("101"));
    }

    @Test
    void testDeleteNonExistentContactThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("999"));
    }

    @Test
    void testUpdateContactFieldsSuccess() {
        service.addContact(contact);

        service.updateFirstName("101", "John");
        service.updateLastName("101", "Smith");
        service.updatePhone("101", "0987654321");
        service.updateAddress("101", "456 Oak Ave");

        Contact updated = service.getContact("101");
        assertEquals("John", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("456 Oak Ave", updated.getAddress());
    }

    @Test
    void testUpdateNonExistentContactThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("999", "John"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("999", "Smith"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("999", "0987654321"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("999", "456 Oak Ave"));
    }
}
