package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    @Test
    public void testAddContact() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "001",
                "John",
                "Smith",
                "1234567890",
                "123 Main Street");

        service.addContact(contact);

        assertEquals(contact,
                service.getContact("001"));
    }

    @Test
    public void testDuplicateContactId() {

        ContactService service = new ContactService();

        Contact contact1 = new Contact(
                "001",
                "John",
                "Smith",
                "1234567890",
                "Address");

        Contact contact2 = new Contact(
                "001",
                "James",
                "Brown",
                "0987654321",
                "Address");

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }

    @Test
    public void testDeleteContact() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "001",
                "John",
                "Smith",
                "1234567890",
                "Address");

        service.addContact(contact);
        service.deleteContact("001");

        assertNull(service.getContact("001"));
    }

    @Test
    public void testUpdateFirstName() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "001",
                "John",
                "Smith",
                "1234567890",
                "Address");

        service.addContact(contact);

        service.updateFirstName("001", "James");

        assertEquals("James",
                service.getContact("001").getFirstName());
    }

    @Test
    public void testUpdateLastName() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "001",
                "John",
                "Smith",
                "1234567890",
                "Address");

        service.addContact(contact);

        service.updateLastName("001", "Jones");

        assertEquals("Jones",
                service.getContact("001").getLastName());
    }

    @Test
    public void testUpdatePhone() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "001",
                "John",
                "Smith",
                "1234567890",
                "Address");

        service.addContact(contact);

        service.updatePhone("001", "0987654321");

        assertEquals("0987654321",
                service.getContact("001").getPhone());
    }

    @Test
    public void testUpdateAddress() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "001",
                "John",
                "Smith",
                "1234567890",
                "Address");

        service.addContact(contact);

        service.updateAddress("001", "456 Oak Street");

        assertEquals("456 Oak Street",
                service.getContact("001").getAddress());
    }
}