package com.Java;

import static org.junit.jupiter.api.Assertions.*;
import static org.testng.Assert.assertTrue;

import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    // Test adding a contact
    @Test
    void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "John", "Doe", "1234567890", "123 St");

        service.addContact(contact);

        // If no exception, test passes
        assertTrue(true);
    }

    // Test adding duplicate contact ID
    @Test
    void testDuplicateContactId() {
        ContactService service = new ContactService();

        Contact c1 = new Contact("1", "John", "Doe", "1234567890", "123 St");
        Contact c2 = new Contact("1", "Jane", "Smith", "0987654321", "456 St");

        service.addContact(c1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(c2);
        });
    }

    // Test deleting a contact
    @Test
    void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "John", "Doe", "1234567890", "123 St");

        service.addContact(contact);
        service.deleteContact("1");

        // Deleting again should fail
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("1");
        });
    }

    // Test updating first name
    @Test
    void testUpdateFirstName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "John", "Doe", "1234567890", "123 St");

        service.addContact(contact);
        service.updateFirstName("1", "Mike");

        assertEquals("Mike", contact.getFirstName());
    }

    // Test updating last name
    @Test
    void testUpdateLastName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "John", "Doe", "1234567890", "123 St");

        service.addContact(contact);
        service.updateLastName("1", "Smith");

        assertEquals("Smith", contact.getLastName());
    }

    // Test updating phone
    @Test
    void testUpdatePhone() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "John", "Doe", "1234567890", "123 St");

        service.addContact(contact);
        service.updatePhone("1", "0987654321");

        assertEquals("0987654321", contact.getPhone());
    }

    // Test updating address
    @Test
    void testUpdateAddress() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "John", "Doe", "1234567890", "123 St");

        service.addContact(contact);
        service.updateAddress("1", "456 New St");

        assertEquals("456 New St", contact.getAddress());
    }

    // Test updating non-existent contact
    @Test
    void testUpdateNonExistentContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("999", "Ghost");
        });
    }
}