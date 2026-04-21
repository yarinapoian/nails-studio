package com.example.nails_studio.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudioTest {

    @Test
    void testStudioCreation() {
        Studio studio = new Studio(1L, "123 Main St", "9 AM - 6 PM", "555-123-4567");

        assertNotNull(studio);
        assertEquals(1L, studio.getId());
        assertEquals("123 Main St", studio.getAddress());
        assertEquals("9 AM - 6 PM", studio.getWorkingHours());
        assertEquals("555-123-4567", studio.getPhoneNumber());
    }

    @Test
    void testStudioSetters() {
        Studio studio = new Studio(null, "456 Oak Ave", "10 AM - 7 PM", "555-987-6543");

        studio.setId(2L);
        studio.setAddress("789 Pine Ln");
        studio.setWorkingHours("8 AM - 5 PM");
        studio.setPhoneNumber("555-111-2222");

        assertEquals(2L, studio.getId());
        assertEquals("789 Pine Ln", studio.getAddress());
        assertEquals("8 AM - 5 PM", studio.getWorkingHours());
        assertEquals("555-111-2222", studio.getPhoneNumber());
    }
}
