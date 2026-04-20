package com.Java;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    public void testValidContact() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Street");

        assertEquals("123", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Street", contact.getAddress());
    }

    @Test
    public void testInvalidContactIdNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "John", "Doe", "1234567890", "123 Street");
        });
    }

    @Test
    public void testInvalidContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "John", "Doe", "1234567890", "123 Street");
        });
    }

    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", "Doe", "12345", "123 Street");
        });
    }

    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", null, "Doe", "1234567890", "123 Street");
        });
    }

    @Test
    public void testSetFirstName() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Street");
        contact.setFirstName("Mike");

        assertEquals("Mike", contact.getFirstName());
    }

    @Test
    public void testSetInvalidFirstName() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Street");

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName(null);
        });
    }

    @Test
    public void testSetPhone() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Street");
        contact.setPhone("0987654321");

        assertEquals("0987654321", contact.getPhone());
    }

    @Test
    public void testSetInvalidPhone() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Street");

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("123");
        });
    }
}