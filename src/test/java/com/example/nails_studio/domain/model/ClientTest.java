package com.example.nails_studio.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    @Test
    void testClientCreation() {
        Client client = new Client(1L, "John Doe", "123-456-7890", "john.doe@example.com", "VIP client");

        assertNotNull(client);
        assertEquals(1L, client.getId());
        assertEquals("John Doe", client.getFullName());
        assertEquals("123-456-7890", client.getPhoneNumber());
        assertEquals("john.doe@example.com", client.getEmail());
        assertEquals("VIP client", client.getNote());
    }

    @Test
    void testClientSetters() {
        Client client = new Client(null, "Jane Doe", "098-765-4321", "jane.doe@example.com", "New client");

        client.setId(2L);
        client.setFullName("Jane Smith");
        client.setPhoneNumber("111-222-3333");
        client.setEmail("jane.smith@example.com");
        client.setNote("Regular client");

        assertEquals(2L, client.getId());
        assertEquals("Jane Smith", client.getFullName());
        assertEquals("111-222-3333", client.getPhoneNumber());
        assertEquals("jane.smith@example.com", client.getEmail());
        assertEquals("Regular client", client.getNote());
    }
}
